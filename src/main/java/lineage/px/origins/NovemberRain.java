package lineage.px.origins;

import arcana.px.util.Damage;
import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.OriginClass;
import lineage.px.origin.Powers;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public final class NovemberRain extends OriginClass {
    public NovemberRain() {
        ability("downpour", this::downpour);
        ability("crush", this::crush);
    }

    // Heavy Rain: a column of crushing drops over the target that never touches the caster.
    @Override
    protected boolean cast(Player player, Profile profile) {
        LivingEntity target = aimed(player, (int) param(player, "heavy_rain.range", 24));
        if (target == null) {
            return false;
        }
        int pulses = (int) Math.round(param(player, "heavy_rain.duration", 3) * 2);
        double damage = param(player, "heavy_rain.damage", 2);
        new BukkitRunnable() {
            int left = pulses;

            @Override
            public void run() {
                if (left-- <= 0 || !target.isValid() || target.isDead()) {
                    cancel();
                    return;
                }
                Location top = target.getLocation().add(0, target.getHeight() + 4, 0);
                Fx.burst(top, Particle.FALLING_WATER, 60, 0.4, 0);
                Fx.line(top, target.getLocation().add(0, target.getHeight(), 0), Particle.SPLASH, 0.22);
                Fx.line(top, target.getLocation().add(0, 0.1, 0), Particle.END_ROD, 0.35);
                Fx.dustRing(target.getLocation().add(0, 0.12, 0), 1.1, org.bukkit.Color.fromRGB(70, 190, 175), 1.1f, 22);
                Damage.deal(target, damage, player);
                target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 15, 1));
                target.setVelocity(target.getVelocity().setY(Math.min(-0.3, target.getVelocity().getY())));
                Fx.sound(target.getLocation(), Sound.WEATHER_RAIN, 1.2f, 0.6f);
            }
        }.runTaskTimer(plugin, 0L, 10L);
        return true;
    }

    // Downpour: a curtain of rain around the caster that knocks enemy projectiles out of the air.
    private boolean downpour(Player player, Profile profile) {
        double radius = param(player, "downpour.radius", 4);
        int ticks = (int) Math.round(param(player, "downpour.duration", 6) * 20);
        Fx.sound(player.getLocation(), Sound.WEATHER_RAIN_ABOVE, 1.5f, 0.8f);
        new BukkitRunnable() {
            int left = ticks;

            @Override
            public void run() {
                if (left-- <= 0 || !player.isOnline() || player.isDead()) {
                    cancel();
                    return;
                }
                Location center = player.getLocation();
                if (left % 4 == 0) {
                    Fx.ring(center.clone().add(0, 3, 0), radius, Particle.FALLING_WATER, 28);
                    Fx.dustRing(center.clone().add(0, 0.12, 0), radius, org.bukkit.Color.fromRGB(70, 190, 175), 0.9f, 24);
                    Fx.burst(center.clone().add(0, 2.6, 0), Particle.SPLASH, 8, radius * 0.45, 0.02);
                }
                for (Entity entity : center.getWorld().getNearbyEntities(center, radius, radius, radius)) {
                    if (entity instanceof Projectile shot && !player.equals(shot.getShooter())) {
                        Fx.burst(shot.getLocation(), Particle.SPLASH, 10, 0.2, 0);
                        shot.remove();
                    }
                }
            }
        }.runTaskTimer(plugin, 0L, 1L);
        return true;
    }

    // Crush: one huge drop on a single target, or on the block you look at.
    private boolean crush(Player player, Profile profile) {
        int range = (int) param(player, "crush.range", 20);
        LivingEntity target = aimed(player, range);
        if (target != null) {
            Damage.deal(target, param(player, "crush.damage", 8), player);
            target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, (int) Math.round(param(player, "crush.pin", 2) * 20), 4));
            target.setVelocity(new Vector(0, -1.2, 0));
            Fx.burst(target.getLocation().add(0, target.getHeight() + 1, 0), Particle.FALLING_WATER, 80, 0.3, 0);
            Fx.burst(target.getLocation(), Particle.SPLASH, 40, 0.6, 0.1);
            Fx.dustRing(target.getLocation().add(0, 0.12, 0), 1.5, org.bukkit.Color.fromRGB(70, 190, 175), 1.5f, 28);
            Fx.ring(target.getLocation().add(0, 0.18, 0), 2.1, Particle.SPLASH, 24);
            Fx.sound(target.getLocation(), Sound.ENTITY_GENERIC_SPLASH, 1.5f, 0.5f);
            return true;
        }
        Block block = player.getTargetBlockExact(range);
        if (block == null || block.getType().getHardness() < 0 || block.getType().getHardness() > param(player, "crush.hardness", 3)) {
            return false;
        }
        Fx.burst(block.getLocation().add(0.5, 1.5, 0.5), Particle.FALLING_WATER, 60, 0.3, 0);
        Fx.sound(block.getLocation(), Sound.ENTITY_GENERIC_SPLASH, 1.5f, 0.6f);
        return player.breakBlock(block);
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (player.getWorld().hasStorm() && player.getLocation().getBlock().getLightFromSky() >= 15) {
            Powers.heal(player, param(player, "rain_heal", 0.5));
        }
    }
    @Override
    public void disable() {
    }
}
