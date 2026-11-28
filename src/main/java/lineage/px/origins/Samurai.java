package lineage.px.origins;

import arcana.px.util.Damage;
import arcana.px.util.Fx;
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
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.Vector;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import static lineage.px.origin.ClassInfo.skill;

public final class Samurai extends OriginClass {
    private static final double STEP = 0.25;
    private static final double STEP_UP = 0.6;
    private static final double STEP_UP_PRECISION = 0.0625;
    private static final double MAX_LIFT = 1.2;
    private final Map<UUID, Location> lastSpot = new HashMap<>();
    private final Map<UUID, Integer> stillTicks = new HashMap<>();

    public Samurai() {
        super(ClassInfo.of("samurai", "Samurai", Material.NETHERITE_SWORD)
                .describe("A disciplined blade from the cherry groves.")
                .homeland(Homeland.surface("Cherry Grove", Biome.CHERRY_GROVE))
                .affinity("hemorrhage", "momentum", "backstab")
                .passive("Attacks 10% faster.")
                .weakness("2 less armor.")
                .ability("Sakura Dash", 8, "Dash forward through enemies, cutting everything you pass.")
                .branch("Blade",
                        skill("keen_edge", "Keen Edge", 3, "+5% damage with your katana per rank."),
                        skill("iaijutsu", "Iaijutsu", 1, "The first hit on a full-health mob deals +30%."))
                .branch("Discipline",
                        skill("focus", "Focus", 3, "Sakura Dash cooldown -1s per rank."),
                        skill("stillness", "Stillness", 1, "Standing still for 2s grants Resistance I."))
                .branch("Sakura",
                        skill("petal_step", "Petal Step", 3, "Sakura Dash travels 2 more blocks per rank."),
                        skill("blossom_ward", "Blossom Ward", 1, "Sakura Dash grants 2 hearts of absorption.")));
    }

    @Override
    protected ItemStack createKit() {
        return Kits.create(Material.NETHERITE_SWORD, "Katana", id());
    }

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        Kits.set(kit, Enchantment.SHARPNESS, Kits.scale(profile.level(), 3, 8));
        return kit;
    }

    @Override
    protected void attributes(Player player, Profile profile) {
        Attributes.multiply(player, Attribute.ATTACK_SPEED, "samurai_speed", 0.10);
        Attributes.add(player, Attribute.ARMOR, "samurai_armor", -2);
    }

    @Override
    protected long cooldownMillis(Profile profile) {
        return (baseCooldown() - profile.rank("focus")) * 1000L;
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        Location from = player.getLocation();
        Vector direction = from.getDirection().setY(0);
        if (direction.lengthSquared() < 1.0E-4) {
            return false;
        }
        direction.normalize();
        Vector travel = path(player, direction, 8 + 2 * profile.rank("petal_step"));
        double reach = Math.hypot(travel.getX(), travel.getZ());
        if (reach < 1.5) {
            return false;
        }
        Location to = from.clone().add(travel);
        double damage = 6 + profile.level() / 5.0;
        Set<UUID> hit = new HashSet<>();
        for (double step = 0; step <= reach; step += 0.5) {
            Location point = from.clone().add(travel.clone().multiply(step / reach)).add(0, 1, 0);
            Fx.burst(point, Particle.CHERRY_LEAVES, 4, 0.3, 0);
            for (LivingEntity target : point.getNearbyLivingEntities(1.3)) {
                if (target != player && hit.add(target.getUniqueId())) {
                    Damage.deal(target, damage, player);
                    Fx.burst(target.getLocation().add(0, 1, 0), Particle.SWEEP_ATTACK, 1, 0, 0);
                }
            }
        }
        player.teleport(to);
        player.setFallDistance(0);
        Fx.sound(to, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 1f, 1.6f);
        Fx.sound(to, Sound.BLOCK_CHERRY_LEAVES_BREAK, 1f, 1f);
        if (profile.rank("blossom_ward") > 0) {
            shield(player, 4, 600);
        }
        return true;
    }

    // Sweeps the whole hitbox in small overlapping steps, so the dash stops before any wall, ceiling or corner
    // instead of landing inside it. Half blocks and stairs are climbed like normal walking.
    private static Vector path(Player player, Vector direction, double distance) {
        BoundingBox box = player.getBoundingBox().expand(-0.001);
        var world = player.getWorld();
        Vector reached = new Vector();
        double lift = 0;
        for (double step = STEP; step <= distance + 1.0E-6; step += STEP) {
            Vector offset = direction.clone().multiply(step);
            if (world.hasCollisionsIn(box.clone().shift(offset.getX(), lift, offset.getZ()))) {
                double raised = Double.NaN;
                for (double up = STEP_UP_PRECISION; up <= STEP_UP + 1.0E-6 && lift + up <= MAX_LIFT; up += STEP_UP_PRECISION) {
                    if (world.hasCollisionsIn(box.clone().shift(reached.getX(), lift + up, reached.getZ()))) {
                        break;
                    }
                    if (!world.hasCollisionsIn(box.clone().shift(offset.getX(), lift + up, offset.getZ()))) {
                        raised = lift + up;
                        break;
                    }
                }
                if (Double.isNaN(raised)) {
                    break;
                }
                lift = raised;
            }
            reached = offset.setY(lift);
        }
        return reached;
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (profile.rank("stillness") == 0) {
            return;
        }
        Location now = player.getLocation();
        Location before = lastSpot.put(player.getUniqueId(), now);
        boolean still = before != null && before.getWorld() == now.getWorld() && before.distanceSquared(now) < 0.01;
        int ticks = still ? stillTicks.merge(player.getUniqueId(), 1, Integer::sum) : 0;
        if (!still) {
            stillTicks.remove(player.getUniqueId());
        }
        if (ticks >= 2) {
            effect(player, PotionEffectType.RESISTANCE, 0);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player player) || !is(player) || !holdingKit(player)
                || !(event.getEntity() instanceof LivingEntity target)) {
            return;
        }
        Profile profile = Profile.of(player);
        double bonus = 0.05 * profile.rank("keen_edge");
        var maxHealth = target.getAttribute(Attribute.MAX_HEALTH);
        if (profile.rank("iaijutsu") > 0 && maxHealth != null && target.getHealth() >= maxHealth.getValue()) {
            bonus += 0.3;
            Fx.burst(target.getLocation().add(0, 1, 0), Particle.CHERRY_LEAVES, 12, 0.4, 0);
        }
        event.setDamage(event.getDamage() * (1 + bonus));
        xp(player, 1);
    }

    @EventHandler
    public void onKill(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        if (killer != null && is(killer) && holdingKit(killer)) {
            xp(killer, event.getEntity() instanceof Monster ? 8 : 2);
        }
    }
}
