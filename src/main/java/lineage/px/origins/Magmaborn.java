package lineage.px.origins;

import arcana.px.util.Damage;
import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.OriginClass;
import lineage.px.origin.Powers;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

// Eruption is a JSON script; the shell and the bounce need listeners, so they live here.
public final class Magmaborn extends OriginClass {
    private final Map<UUID, Long> shells = new HashMap<>();
    private final Map<UUID, Long> bouncing = new HashMap<>();

    public Magmaborn() {
        ability("magma_shell", this::shell);
        ability("bounce", this::bounce);
    }

    private boolean shell(Player player, Profile profile) {
        int ticks = (int) Math.round(param(player, "magma_shell.duration", 8) * 20);
        shells.put(player.getUniqueId(), System.currentTimeMillis() + ticks * 50L);
        shield(player, param(player, "magma_shell.absorption", 4), ticks);
        player.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, ticks, 0));
        Fx.block(player.getLocation().add(0, 1, 0), Material.MAGMA_BLOCK.createBlockData(), 30, 0.5);
        Fx.sound(player.getLocation(), Sound.ENTITY_MAGMA_CUBE_SQUISH, 1.2f, 0.6f);
        return true;
    }

    private boolean bounce(Player player, Profile profile) {
        if (!player.getLocation().subtract(0, 0.2, 0).getBlock().isSolid()) {
            return false;
        }
        player.setVelocity(player.getLocation().getDirection().setY(0).multiply(0.4).setY(param(player, "bounce.height", 1.1)));
        bouncing.put(player.getUniqueId(), System.currentTimeMillis() + 6000);
        Fx.sound(player.getLocation(), Sound.ENTITY_MAGMA_CUBE_JUMP, 1.2f, 0.7f);
        new BukkitRunnable() {
            int ticks = 0;

            @Override
            public void run() {
                ticks++;
                if (!player.isOnline() || !bouncing.containsKey(player.getUniqueId()) || ticks > 120) {
                    bouncing.remove(player.getUniqueId());
                    cancel();
                    return;
                }
                if (ticks > 5 && player.getLocation().subtract(0, 0.2, 0).getBlock().isSolid()) {
                    slam(player);
                    bouncing.remove(player.getUniqueId());
                    cancel();
                }
            }
        }.runTaskTimer(plugin, 1L, 1L);
        return true;
    }

    private void slam(Player player) {
        double radius = param(player, "bounce.radius", 3);
        for (LivingEntity foe : Powers.foes(player, player.getLocation(), radius)) {
            Damage.deal(foe, param(player, "bounce.damage", 5), player);
            foe.setFireTicks(Math.max(foe.getFireTicks(), 60));
            Vector away = foe.getLocation().toVector().subtract(player.getLocation().toVector());
            foe.setVelocity((away.lengthSquared() < 0.01 ? new Vector(0, 0, 0) : away.normalize().multiply(0.8)).setY(0.4));
        }
        Fx.burst(player.getLocation(), Particle.LAVA, 25, radius / 2, 0);
        Fx.ring(player.getLocation().add(0, 0.2, 0), radius, Particle.FLAME, 30);
        Fx.sound(player.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 0.6f, 1.4f);
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onFall(EntityDamageEvent event) {
        if (event.getCause() == EntityDamageEvent.DamageCause.FALL && event.getEntity() instanceof Player player
                && bouncing.containsKey(player.getUniqueId())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onStruck(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof Player player) || !is(player)) {
            return;
        }
        Long until = shells.get(player.getUniqueId());
        if (until == null || until < System.currentTimeMillis()) {
            return;
        }
        var source = event.getDamager() instanceof Projectile shot && shot.getShooter() instanceof LivingEntity shooter ? shooter : event.getDamager();
        if (source instanceof LivingEntity attacker && !attacker.equals(player)) {
            attacker.setFireTicks(Math.max(attacker.getFireTicks(), (int) Math.round(param(player, "magma_shell.burn", 4) * 20)));
            Fx.burst(attacker.getLocation().add(0, 1, 0), Particle.FLAME, 10, 0.3, 0.02);
        }
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (player.isInWater()) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 40, 1, true, false));
            player.setRemainingAir(Math.max(0, player.getRemainingAir() - 40));
        }
    }
}
