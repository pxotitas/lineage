package lineage.px.origins;

import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.Attributes;
import lineage.px.origin.ClassInfo;
import lineage.px.origin.Homeland;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import lineage.px.world.PlacedOres;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Biome;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockDropItemEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

import java.util.Set;
import java.util.UUID;

import static lineage.px.origin.ClassInfo.skill;

public final class Gunslinger extends OriginClass {
    private static final Set<Biome> DUSTY = Set.of(Biome.BADLANDS, Biome.ERODED_BADLANDS, Biome.WOODED_BADLANDS, Biome.DESERT);
    private final NamespacedKey dynamite = new NamespacedKey("lineage", "dynamite");

    public Gunslinger() {
        super(ClassInfo.of("gunslinger", "Gunslinger", Material.TNT)
                .describe("An outlaw from the badlands, fast on the draw.")
                .homeland(Homeland.surface("Badlands", Biome.BADLANDS, Biome.ERODED_BADLANDS, Biome.WOODED_BADLANDS))
                .affinity("ricochet", "boomerang", "phase_step")
                .passive("Your crossbow bolts deal 15% more damage. Gold ore drops extra gold.")
                .weakness("2 fewer hearts.")
                .ability("Dynamite", 15, "Throw a stick of dynamite that blasts mobs but never breaks blocks.")
                .branch("Aim",
                        skill("deadeye", "Deadeye", 3, "+5% bolt damage per rank."),
                        skill("headshot", "Headshot", 1, "Bolts that hit the head deal +50%."))
                .branch("Dynamite",
                        skill("bigger_bang", "Bigger Bang", 3, "Dynamite blast is stronger per rank."),
                        skill("bundle", "Bundle", 1, "Throw three sticks at once."))
                .branch("Outlaw",
                        skill("drifter", "Drifter", 1, "Speed I in badlands and deserts."),
                        skill("getaway", "Getaway", 1, "Kills give you Speed II for 3s.")));
    }

    @Override
    protected ItemStack createKit() {
        return Kits.create(Material.CROSSBOW, "Six-Shooter", id());
    }

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        Kits.set(kit, Enchantment.QUICK_CHARGE, Kits.scale(profile.level(), 1, 3));
        Kits.set(kit, Enchantment.PIERCING, Kits.scale(profile.level(), 1, 4));
        return kit;
    }

    @Override
    protected void attributes(Player player, Profile profile) {
        Attributes.add(player, Attribute.MAX_HEALTH, "gunslinger_health", -4);
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        int sticks = profile.rank("bundle") > 0 ? 3 : 1;
        float power = 2f + 0.5f * profile.rank("bigger_bang");
        Location from = player.getEyeLocation();
        for (int i = 0; i < sticks; i++) {
            Vector direction = from.getDirection().rotateAroundY(Math.toRadians((i - (sticks - 1) / 2.0) * 12));
            from.getWorld().spawn(from, TNTPrimed.class, tnt -> {
                tnt.setFuseTicks(30);
                tnt.setYield(power);
                tnt.setSource(player);
                tnt.setVelocity(direction.multiply(1.1).add(new Vector(0, 0.2, 0)));
                tnt.getPersistentDataContainer().set(dynamite, PersistentDataType.STRING, player.getUniqueId().toString());
            });
        }
        Fx.sound(from, Sound.ENTITY_TNT_PRIMED, 1f, 1.3f);
        return true;
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (profile.rank("drifter") > 0 && inBiome(player, DUSTY)) {
            effect(player, PotionEffectType.SPEED, 0);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onExplode(EntityExplodeEvent event) {
        if (event.getEntity().getPersistentDataContainer().has(dynamite)) {
            event.blockList().clear();
            Fx.burst(event.getLocation(), Particle.LARGE_SMOKE, 20, 0.8, 0.05);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        String owner = event.getDamager().getPersistentDataContainer().get(dynamite, PersistentDataType.STRING);
        if (owner != null) {
            if (event.getEntity().getUniqueId().equals(UUID.fromString(owner))) {
                event.setCancelled(true);
            }
            return;
        }
        if (!(event.getDamager() instanceof AbstractArrow arrow) || !(arrow.getShooter() instanceof Player player)
                || !is(player) || !(event.getEntity() instanceof LivingEntity target)) {
            return;
        }
        double bonus = 0.15 + 0.05 * rank(player, "deadeye");
        if (rank(player, "headshot") > 0 && arrow.getLocation().getY() >= target.getEyeLocation().getY() - 0.35) {
            bonus += 0.5;
            Fx.burst(target.getEyeLocation(), Particle.CRIT, 12, 0.2, 0.2);
            Fx.sound(target.getEyeLocation(), Sound.BLOCK_ANVIL_LAND, 0.4f, 2f);
        }
        event.setDamage(event.getDamage() * (1 + bonus));
        xp(player, 2);
    }

    @EventHandler(ignoreCancelled = true)
    public void onGold(BlockDropItemEvent event) {
        Material type = event.getBlockState().getType();
        if ((type == Material.GOLD_ORE || type == Material.DEEPSLATE_GOLD_ORE) && is(event.getPlayer())
                && !event.getItems().isEmpty() && !PlacedOres.placed(event.getBlock())) {
            ItemStack stack = event.getItems().getFirst().getItemStack();
            stack.setAmount(Math.min(stack.getMaxStackSize(), stack.getAmount() + 1));
            event.getItems().getFirst().setItemStack(stack);
            xp(event.getPlayer(), 3);
        }
    }

    @EventHandler
    public void onKill(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        if (killer == null || !is(killer) || !(event.getEntity() instanceof Monster)) {
            return;
        }
        xp(killer, 6);
        if (rank(killer, "getaway") > 0) {
            killer.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 60, 1));
        }
    }
}
