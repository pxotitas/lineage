package lineage.px.origins;

import arcana.px.util.Damage;
import arcana.px.util.Fx;
import arcana.px.util.Smelting;
import lineage.px.data.Profile;
import lineage.px.origin.Attributes;
import lineage.px.origin.ClassInfo;
import lineage.px.origin.Homeland;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Biome;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Item;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockDropItemEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

import static lineage.px.origin.ClassInfo.skill;

public final class InfernalSmith extends OriginClass {
    private static final Set<EntityType> NEUTRAL = Set.of(EntityType.PIGLIN, EntityType.PIGLIN_BRUTE);

    public InfernalSmith() {
        super(ClassInfo.of("infernal_smith", "Infernal Smith", Material.GOLDEN_AXE)
                .describe("A smith from the crimson forests, raised among piglins and lava.")
                .homeland(Homeland.nether("Crimson Forest", Biome.CRIMSON_FOREST))
                .affinity("soul_siphon", "ember_trail", "smelting_touch")
                .passive("Permanent Fire Resistance. Piglins leave you alone.")
                .weakness("Water and rain hurt you.")
                .ability("Forge Burst", 16, "Erupt in flames, burning and launching every mob around you.")
                .branch("Ember",
                        skill("searing", "Searing", 3, "Forge Burst deals 2 more damage per rank."),
                        skill("magma_heart", "Magma Heart", 1, "Forge Burst also heals you 1 heart per mob hit."))
                .branch("Forge",
                        skill("hot_hands", "Hot Hands", 3, "15% chance per rank for mined blocks to smelt."),
                        skill("masterwork", "Masterwork", 1, "Your axe gets +1 Sharpness."))
                .branch("Bastion",
                        skill("bulwark", "Bulwark", 3, "+2 armor per rank in the Nether."),
                        skill("unyielding", "Unyielding", 1, "+50% knockback resistance.")));
    }

    @Override
    protected ItemStack createKit() {
        return Kits.create(Material.GOLDEN_AXE, "Bastion Axe", id());
    }

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        ItemStack tuned = profile.level() >= 20 && kit.getType() == Material.GOLDEN_AXE ? kit.withType(Material.NETHERITE_AXE) : kit;
        Kits.set(tuned, Enchantment.SHARPNESS, Kits.scale(profile.level(), 1, 5) + profile.rank("masterwork"));
        Kits.set(tuned, Enchantment.FIRE_ASPECT, profile.level() >= 15 ? 2 : 1);
        return tuned;
    }

    @Override
    protected void attributes(Player player, Profile profile) {
        Attributes.add(player, Attribute.KNOCKBACK_RESISTANCE, "smith_unyielding", profile.rank("unyielding") > 0 ? 0.5 : 0);
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        Location center = player.getLocation();
        double damage = 5 + 2 * profile.rank("searing");
        boolean heal = profile.rank("magma_heart") > 0;
        for (int i = 0; i < 40; i++) {
            double angle = Math.PI * 2 * i / 40;
            Location point = center.clone().add(Math.cos(angle) * 2, 0.2, Math.sin(angle) * 2);
            Fx.burst(point, Particle.FLAME, 3, 0.1, 0.12);
        }
        Fx.burst(center.clone().add(0, 1, 0), Particle.LAVA, 20, 1.2, 0);
        Fx.burst(center.clone().add(0, 1, 0), Particle.LARGE_SMOKE, 15, 1, 0.05);
        Fx.sound(center, Sound.ENTITY_BLAZE_SHOOT, 1.2f, 0.6f);
        Fx.sound(center, Sound.BLOCK_LAVA_POP, 1.5f, 0.8f);
        for (LivingEntity target : center.getNearbyLivingEntities(4)) {
            if (target == player) {
                continue;
            }
            Vector push = target.getLocation().toVector().subtract(center.toVector()).setY(0);
            target.setVelocity((push.lengthSquared() > 0 ? push.normalize().multiply(0.6) : new Vector()).setY(0.8));
            target.setFireTicks(100);
            Damage.deal(target, damage, player);
            if (heal) {
                player.heal(2);
            }
        }
        return true;
    }

    @Override
    public void tick(Player player, Profile profile) {
        player.addPotionEffect(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 300, 0, true, false, true));
        boolean nether = player.getWorld().getEnvironment() == World.Environment.NETHER;
        Attributes.add(player, Attribute.ARMOR, "smith_bulwark", nether ? 2 * profile.rank("bulwark") : 0);
        boolean rain = player.getWorld().hasStorm() && player.getLocation().getBlock().getLightFromSky() >= 15
                && player.getLocation().getBlock().getTemperature() < 0.95;
        if (player.isInWater() || rain) {
            Damage.deal(player, 1, null);
            Fx.burst(player.getLocation().add(0, 1, 0), Particle.WHITE_SMOKE, 6, 0.3, 0.02);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onTarget(EntityTargetLivingEntityEvent event) {
        if (NEUTRAL.contains(event.getEntityType()) && event.getTarget() instanceof Player player && is(player)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onDrop(BlockDropItemEvent event) {
        Player player = event.getPlayer();
        int hot = rank(player, "hot_hands");
        if (hot == 0 || !is(player) || ThreadLocalRandom.current().nextDouble() >= 0.15 * hot) {
            return;
        }
        for (Item item : event.getItems()) {
            item.setItemStack(Smelting.smelt(item.getItemStack()));
        }
        Fx.burst(event.getBlock().getLocation().add(0.5, 0.5, 0.5), Particle.FLAME, 5, 0.2, 0.01);
    }

    @EventHandler
    public void onKill(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        if (killer != null && is(killer) && event.getEntity() instanceof Monster) {
            xp(killer, killer.getWorld().getEnvironment() == World.Environment.NETHER ? 8 : 4);
        }
    }
}
