package lineage.px.origins;

import arcana.px.util.Fx;
import arcana.px.util.Text;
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
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Biome;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import static lineage.px.origin.ClassInfo.skill;

public final class Dinosaur extends OriginClass {
    private static final int FORM_TICKS = 240;
    private static final Set<Material> RAW_MEAT = Set.of(Material.BEEF, Material.PORKCHOP, Material.CHICKEN,
            Material.MUTTON, Material.RABBIT, Material.COD, Material.SALMON);

    private final Set<UUID> transformed = new HashSet<>();

    public Dinosaur() {
        super(ClassInfo.of("dinosaur", "Dinosaur", Material.SNIFFER_EGG)
                .describe("Carrier of an ancient virus. The beast inside comes out whenever you let it.")
                .homeland(Homeland.cave("Lush Caves", 20, Biome.LUSH_CAVES))
                .affinity("hemorrhage", "momentum", "featherstep")
                .passive("Raw meat fills you like cooked meat. Jump Boost I.")
                .weakness("Cold-blooded: Slowness I in cold biomes.")
                .ability("Scary Monsters", 40, "Turn into a raptor for 12s: bigger, faster and stronger, "
                        + "and everything that moves around you glows.")
                .branch("Predator",
                        skill("ferocity", "Ferocity", 3, "Raptor hits deal 1 more damage per rank."),
                        skill("contagion", "Contagion", 1, "Raptor hits leave Slowness and Weakness for 5s."))
                .branch("Hunter",
                        skill("keen_eyes", "Keen Eyes", 3, "You spot moving things 6 blocks further per rank."),
                        skill("stillness", "Stillness", 1, "Standing still in raptor form turns you invisible."))
                .branch("Primal",
                        skill("thick_hide", "Thick Hide", 3, "+1 armor per rank."),
                        skill("ancient_blood", "Ancient Blood", 1, "Transforming heals 6 hearts.")));
    }

    @Override
    protected ItemStack createKit() {
        return Kits.create(Material.IRON_SWORD, "Raptor Claw", id());
    }

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        ItemStack tuned = profile.level() >= 20 && kit.getType() == Material.IRON_SWORD ? kit.withType(Material.DIAMOND_SWORD) : kit;
        Kits.set(tuned, Enchantment.SHARPNESS, Kits.scale(profile.level(), 1, 4));
        return tuned;
    }

    @Override
    protected void attributes(Player player, Profile profile) {
        Attributes.add(player, Attribute.ARMOR, "dinosaur_hide", profile.rank("thick_hide"));
        Attributes.add(player, Attribute.SCALE, "dinosaur_form", transformed.contains(player.getUniqueId()) ? 0.35 : 0);
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        UUID id = player.getUniqueId();
        if (transformed.contains(id)) {
            return false;
        }
        double grow = player.getWidth() * 0.35 / 2;
        if (player.getWorld().hasCollisionsIn(player.getBoundingBox().expand(grow, 0, grow, grow, player.getHeight() * 0.35, grow))) {
            player.sendActionBar(Text.info("Not enough room to transform."));
            return false;
        }
        transformed.add(id);
        Attributes.add(player, Attribute.SCALE, "dinosaur_form", 0.35);
        player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, FORM_TICKS, 1, false, false, true));
        player.addPotionEffect(new PotionEffect(PotionEffectType.JUMP_BOOST, FORM_TICKS, 1, false, false, true));
        player.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, FORM_TICKS, 0, false, false, true));
        if (profile.rank("ancient_blood") > 0) {
            player.heal(12);
        }
        Fx.sound(player.getLocation(), Sound.ENTITY_RAVAGER_ROAR, 1.4f, 1.3f);
        Fx.burst(player.getLocation().add(0, 1, 0), Particle.POOF, 30, 0.6, 0.05);
        double radius = 12 + 6 * profile.rank("keen_eyes");
        boolean stillness = profile.rank("stillness") > 0;
        new BukkitRunnable() {
            final Map<UUID, Location> last = new HashMap<>();
            Location self;
            int left = FORM_TICKS / 5;

            @Override
            public void run() {
                if (left-- <= 0 || !player.isOnline() || player.isDead() || !transformed.contains(id)) {
                    cancel();
                    revert(player);
                    return;
                }
                for (LivingEntity target : player.getLocation().getNearbyLivingEntities(radius)) {
                    if (target == player) {
                        continue;
                    }
                    Location now = target.getLocation();
                    Location before = last.put(target.getUniqueId(), now);
                    if (before != null && before.getWorld() == now.getWorld() && before.distanceSquared(now) > 0.01) {
                        target.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, 8, 0, false, false, false));
                    }
                }
                Location now = player.getLocation();
                if (stillness && self != null && self.distanceSquared(now) < 0.0025) {
                    player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 10, 0, false, false, false));
                }
                self = now;
            }
        }.runTaskTimer(plugin, 5L, 5L);
        return true;
    }

    private void revert(Player player) {
        if (!transformed.remove(player.getUniqueId())) {
            return;
        }
        Attributes.add(player, Attribute.SCALE, "dinosaur_form", 0);
        if (player.isOnline()) {
            Fx.sound(player.getLocation(), Sound.ENTITY_SNIFFER_SCENTING, 1f, 0.8f);
            Fx.burst(player.getLocation().add(0, 1, 0), Particle.POOF, 15, 0.4, 0.02);
        }
    }

    @Override
    public void release(Player player) {
        if (transformed.contains(player.getUniqueId())) {
            player.removePotionEffect(PotionEffectType.SPEED);
            player.removePotionEffect(PotionEffectType.JUMP_BOOST);
            player.removePotionEffect(PotionEffectType.STRENGTH);
        }
        revert(player);
    }

    @Override
    public void disable() {
        for (UUID id : Set.copyOf(transformed)) {
            Player player = plugin.getServer().getPlayer(id);
            if (player != null) {
                release(player);
            }
        }
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (!transformed.contains(player.getUniqueId())) {
            effect(player, PotionEffectType.JUMP_BOOST, 0);
        }
        if (player.getLocation().getBlock().getTemperature() < 0.15) {
            effect(player, PotionEffectType.SLOWNESS, 0);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player player) || !is(player) || !transformed.contains(player.getUniqueId())
                || !(event.getEntity() instanceof LivingEntity target)) {
            return;
        }
        Profile profile = Profile.of(player);
        event.setDamage(event.getDamage() + 2 + profile.rank("ferocity"));
        if (profile.rank("contagion") > 0) {
            target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 100, 0));
            target.addPotionEffect(new PotionEffect(PotionEffectType.WEAKNESS, 100, 0));
        }
        Fx.burst(target.getLocation().add(0, target.getHeight() / 2, 0), Particle.CRIT, 8, 0.3, 0.1);
        xp(player, 1);
    }

    @EventHandler(ignoreCancelled = true)
    public void onEat(PlayerItemConsumeEvent event) {
        Player player = event.getPlayer();
        if (!is(player) || !RAW_MEAT.contains(event.getItem().getType())) {
            return;
        }
        plugin.getServer().getScheduler().runTask(plugin, () -> {
            player.removePotionEffect(PotionEffectType.HUNGER);
            player.setFoodLevel(Math.min(20, player.getFoodLevel() + 5));
            player.setSaturation(Math.min(player.getFoodLevel(), player.getSaturation() + 6));
        });
    }

    @EventHandler
    public void onKill(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        if (killer != null && is(killer)) {
            boolean form = transformed.contains(killer.getUniqueId());
            xp(killer, event.getEntity() instanceof Monster ? (form ? 8 : 4) : 2);
        }
    }
}
