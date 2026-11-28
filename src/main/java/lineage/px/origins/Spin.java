package lineage.px.origins;

import arcana.px.util.Damage;
import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.OriginClass;
import lineage.px.origin.Powers;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowball;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public final class Spin extends OriginClass {
    private static final Color GOLD = Color.fromRGB(240, 190, 40);
    private final NamespacedKey ball = new NamespacedKey("lineage", "steel_ball");

    public Spin() {
        ability("golden_spin", this::golden);
        ability("healing_spin", this::healing);
    }

    private double mounted(Player player) {
        return player.isInsideVehicle() || player.isSprinting() ? param(player, "mounted_bonus", 1.5) : 1;
    }

    // Steel Ball: a spinning ball that leaves the target twitching, then comes back to your hand.
    @Override
    protected boolean cast(Player player, Profile profile) {
        Snowball shot = player.launchProjectile(Snowball.class, player.getLocation().getDirection().multiply(param(player, "steel_ball.speed", 2)));
        shot.setItem(new ItemStack(Material.HEART_OF_THE_SEA));
        shot.getPersistentDataContainer().set(ball, PersistentDataType.DOUBLE, param(player, "steel_ball.damage", 6) * mounted(player));
        Fx.sound(player.getLocation(), Sound.ENTITY_SNOWBALL_THROW, 1f, 0.6f);
        new BukkitRunnable() {
            int ticks = 0;

            @Override
            public void run() {
                if (!shot.isValid() || ticks++ > 40) {
                    cancel();
                    return;
                }
                Fx.dust(shot.getLocation(), GOLD, 0.8f, 2, 0.05);
            }
        }.runTaskTimer(plugin, 1L, 1L);
        return true;
    }

    @EventHandler
    public void onBall(ProjectileHitEvent event) {
        if (!(event.getEntity() instanceof Snowball shot) || !(shot.getShooter() instanceof Player player)) {
            return;
        }
        Double damage = shot.getPersistentDataContainer().get(ball, PersistentDataType.DOUBLE);
        if (damage == null) {
            return;
        }
        if (event.getHitEntity() instanceof LivingEntity target && Powers.foe(player, target)) {
            Damage.deal(target, damage, player);
            spasm(target, (int) Math.round(param(player, "steel_ball.spasm", 2) * 20));
        }
        Location from = shot.getLocation();
        Fx.line(from, player.getEyeLocation(), Particle.ELECTRIC_SPARK, 0.6);
        Fx.sound(player.getLocation(), Sound.ITEM_TRIDENT_RETURN, 0.8f, 1.4f);
    }

    private void spasm(LivingEntity target, int ticks) {
        target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, ticks, 1));
        target.addPotionEffect(new PotionEffect(PotionEffectType.WEAKNESS, ticks, 0));
        new BukkitRunnable() {
            int left = ticks / 5;

            @Override
            public void run() {
                if (left-- <= 0 || !target.isValid()) {
                    cancel();
                    return;
                }
                ThreadLocalRandom random = ThreadLocalRandom.current();
                target.setVelocity(target.getVelocity().add(new Vector(random.nextDouble(-0.2, 0.2), 0.05, random.nextDouble(-0.2, 0.2))));
                Fx.burst(target.getLocation().add(0, target.getHeight() / 2, 0), Particle.ELECTRIC_SPARK, 4, 0.3, 0);
            }
        }.runTaskTimer(plugin, 0L, 5L);
    }

    // Golden Spin: a perfect throw that pierces everything in a line. Stronger on horseback or running.
    private boolean golden(Player player, Profile profile) {
        double range = param(player, "golden_spin.range", 30);
        List<LivingEntity> hit = Powers.line(player, range, 0.8);
        Location eye = player.getEyeLocation();
        Vector direction = eye.getDirection();
        for (double d = 0; d < range; d += 0.4) {
            Location at = eye.clone().add(direction.clone().multiply(d));
            if (!at.getBlock().isPassable()) {
                break;
            }
            double angle = d * 1.5;
            Vector spiral = direction.clone().crossProduct(new Vector(0, 1, 0)).normalize().multiply(0.3 * Math.cos(angle))
                    .add(new Vector(0, 0.3 * Math.sin(angle), 0));
            Fx.dust(at.clone().add(spiral), GOLD, 1f, 1, 0);
        }
        double damage = param(player, "golden_spin.damage", 10) * mounted(player);
        for (LivingEntity target : hit) {
            Damage.deal(target, damage, player);
            spasm(target, 40);
        }
        Fx.sound(player.getLocation(), Sound.ENTITY_PLAYER_ATTACK_SWEEP, 1f, 0.5f);
        Fx.sound(player.getLocation(), Sound.BLOCK_BEACON_POWER_SELECT, 0.7f, 1.6f);
        return true;
    }

    // Healing Spin: turn the spin on yourself to close wounds and shake off effects.
    private boolean healing(Player player, Profile profile) {
        Powers.heal(player, param(player, "healing_spin.heal", 6));
        player.getActivePotionEffects().stream()
                .filter(effect -> effect.getType().getEffectCategory() == PotionEffectType.Category.HARMFUL)
                .forEach(effect -> player.removePotionEffect(effect.getType()));
        player.setFireTicks(0);
        player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION,
                (int) Math.round(param(player, "healing_spin.regen", 4) * 20), 0));
        Fx.dustRing(player.getLocation().add(0, 1, 0), 0.9, GOLD, 1.2f, 20);
        Fx.sound(player.getLocation(), Sound.BLOCK_AMETHYST_BLOCK_RESONATE, 1f, 1.4f);
        return true;
    }
}
