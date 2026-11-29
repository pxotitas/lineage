package lineage.px.origins;

import arcana.px.util.Damage;
import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.OriginClass;
import lineage.px.origin.Powers;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public final class MadeInHeaven extends OriginClass {
    private static final Color HEAVEN = Color.fromRGB(200, 240, 255);

    public MadeInHeaven() {
        ability("afterimage_rush", this::rush);
        ability("heavens_step", this::step);
    }

    // Accelerate: you speed up, everything near you slows down and the sky races by.
    @Override
    protected boolean cast(Player player, Profile profile) {
        int ticks = (int) Math.round(param(player, "accelerate.duration", 8) * 20);
        double radius = param(player, "accelerate.radius", 30);
        int skip = (int) param(player, "accelerate.time_speed", 60);
        player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, ticks, (int) param(player, "accelerate.speed", 3)));
        player.addPotionEffect(new PotionEffect(PotionEffectType.HASTE, ticks, 1));
        Fx.sound(player.getLocation(), Sound.BLOCK_BEACON_POWER_SELECT, 1.5f, 2f);
        World world = player.getWorld();
        new BukkitRunnable() {
            int left = ticks;

            @Override
            public void run() {
                if (left-- <= 0 || !player.isOnline() || player.isDead() || !is(player)) {
                    cancel();
                    return;
                }
                world.setFullTime(world.getFullTime() + skip);
                if (left % 10 == 0) {
                    for (LivingEntity foe : Powers.foes(player, player.getLocation(), radius)) {
                        foe.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 15, 2));
                    }
                }
                Location at = player.getLocation();
                Fx.dust(at.clone().add(0, 1, 0), HEAVEN, 1.1f, 4, 0.35);
                if (left % 4 == 0) {
                    Fx.ring(at.clone().add(0, 0.15, 0), 0.8 + Math.sin(left * 0.22) * 0.18,
                            Particle.END_ROD, 20);
                    Fx.burst(at.clone().add(0, 1.1, 0), Particle.REVERSE_PORTAL, 5, 0.22, 0.02);
                }
                if (left % 10 == 0) {
                    Fx.dustRing(at.clone().add(0, 0.08, 0), 1.15, HEAVEN, 1.15f, 24);
                }
            }
        }.runTaskTimer(plugin, 0L, 1L);
        return true;
    }

    // Afterimage Rush: four dashes in a second, cutting everything you pass.
    private boolean rush(Player player, Profile profile) {
        int dashes = (int) param(player, "afterimage_rush.dashes", 4);
        double damage = param(player, "afterimage_rush.damage", 5);
        new BukkitRunnable() {
            int left = dashes;

            @Override
            public void run() {
                if (left-- <= 0 || !player.isOnline() || player.isDead() || !is(player)) {
                    cancel();
                    return;
                }
                Location origin = player.getLocation();
                Vector direction = origin.getDirection().setY(0).normalize();
                Fx.dustRing(origin.clone().add(0, 0.12, 0), 0.75, HEAVEN, 1.25f, 18);
                Fx.burst(origin.clone().add(0, 1, 0), Particle.REVERSE_PORTAL, 14, 0.28, 0.04);
                Fx.line(origin.clone().add(0, 1, 0),
                        origin.clone().add(direction.clone().multiply(2.8)).add(0, 1, 0),
                        Particle.END_ROD, 0.22);
                player.setVelocity(direction.multiply(1.5).setY(0.1));
                player.setFallDistance(0);
                Set<UUID> struck = new HashSet<>();
                for (LivingEntity foe : Powers.foes(player, player.getLocation().add(direction.clone().multiply(1.5)), 2.5)) {
                    if (struck.add(foe.getUniqueId())) {
                        Damage.deal(foe, damage, player);
                    }
                }
                Fx.dust(player.getLocation().add(0, 1, 0), HEAVEN, 1.6f, 12, 0.3);
                Fx.sound(player.getLocation(), Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0.8f, 1.8f);
            }
        }.runTaskTimer(plugin, 0L, 5L);
        return true;
    }

    // Heaven's Step: a chain of short blinks along your view.
    private boolean step(Player player, Profile profile) {
        int steps = (int) param(player, "heavens_step.steps", 3);
        double distance = param(player, "heavens_step.distance", 7);
        new BukkitRunnable() {
            int left = steps;

            @Override
            public void run() {
                if (left-- <= 0 || !player.isOnline() || player.isDead() || !is(player)) {
                    cancel();
                    return;
                }
                Location from = player.getLocation();
                Vector direction = from.getDirection();
                Location to = from.clone();
                for (double d = 0.5; d <= distance; d += 0.5) {
                    Location next = from.clone().add(direction.clone().multiply(d));
                    Block feet = next.getBlock();
                    if (!Powers.safe(next) || !feet.getRelative(0, 1, 0).isPassable()) {
                        break;
                    }
                    to = next;
                }
                if (to.distanceSquared(from) < 1) {
                    cancel();
                    return;
                }
                Fx.dustRing(from.clone().add(0, 0.1, 0), 0.9, HEAVEN, 1.3f, 24);
                Fx.burst(from.clone().add(0, 1, 0), Particle.REVERSE_PORTAL, 24, 0.35, 0.08);
                Fx.line(from.clone().add(0, 1, 0), to.clone().add(0, 1, 0), Particle.END_ROD, 0.3);
                player.teleport(to);
                player.setFallDistance(0);
                Fx.dustRing(to.clone().add(0, 0.1, 0), 1.0, HEAVEN, 1.5f, 28);
                Fx.burst(to.clone().add(0, 1, 0), Particle.END_ROD, 18, 0.3, 0.08);
                Fx.burst(to.clone().add(0, 1, 0), Particle.REVERSE_PORTAL, 16, 0.25, 0.04);
                Fx.sound(to, Sound.ENTITY_ENDERMAN_TELEPORT, 0.6f, 1.8f);
            }
        }.runTaskTimer(plugin, 0L, 4L);
        return true;
    }
    @Override
    public void disable() {
    }
}
