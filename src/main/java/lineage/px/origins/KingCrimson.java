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
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public final class KingCrimson extends OriginClass {
    private static final Color CRIMSON = Color.fromRGB(190, 20, 40);
    private final Map<UUID, Long> erased = new HashMap<>();
    private final Map<UUID, Long> epitaph = new HashMap<>();
    private final Map<UUID, Long> afterErase = new HashMap<>();

    public KingCrimson() {
        ability("epitaph", this::epitaph);
        ability("time_erase", this::erase);
    }

    private static boolean active(Map<UUID, Long> map, Player player) {
        Long until = map.get(player.getUniqueId());
        return until != null && until > System.currentTimeMillis();
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        LivingEntity target = Powers.first(player, param(player, "impalement.range", 4.5), 0.6);
        if (target == null) {
            return false;
        }
        Location eye = player.getEyeLocation();
        Location torso = target.getLocation().add(0, target.getHeight() * 0.52, 0);
        Fx.line(eye, torso, Particle.CRIT, 0.18);
        Fx.line(eye, torso, Particle.DAMAGE_INDICATOR, 0.32);
        Fx.dust(torso, CRIMSON, 1.8f, 36, 0.28);
        Fx.burst(torso, Particle.DAMAGE_INDICATOR, 14, 0.22, 0.12);
        Fx.burst(torso, Particle.REVERSE_PORTAL, 12, 0.2, 0.03);
        Fx.dustRing(target.getLocation().add(0, 0.12, 0), 0.72, CRIMSON, 1.1f, 18);
        Damage.deal(target, param(player, "impalement.damage", 9), player);
        int bleed = (int) Math.round(param(player, "impalement.bleed", 3) * 20);
        target.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, bleed, 0));
        target.setVelocity(eye.getDirection().multiply(-0.4).setY(0.15));
        Fx.sound(target.getLocation(), Sound.ITEM_TRIDENT_HIT, 1f, 0.6f);
        Fx.sound(target.getLocation(), Sound.ENTITY_PLAYER_ATTACK_CRIT, 1f, 0.8f);
        return true;
    }

    private boolean epitaph(Player player, Profile profile) {
        long millis = Math.round(param(player, "epitaph.duration", 5) * 1000);
        epitaph.put(player.getUniqueId(), System.currentTimeMillis() + millis);
        for (LivingEntity foe : Powers.foes(player, player.getLocation(), param(player, "epitaph.radius", 16))) {
            foe.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, (int) (millis / 50), 0, false, false));
        }
        Fx.sound(player.getLocation(), Sound.BLOCK_BEACON_ACTIVATE, 0.8f, 1.8f);
        Fx.dustRing(player.getLocation().add(0, 2.2, 0), 0.5, CRIMSON, 1f, 20);
        Fx.ring(player.getLocation().add(0, 1.4, 0), 0.9, Particle.WITCH, 18);
        Fx.burst(player.getLocation().add(0, 1, 0), Particle.REVERSE_PORTAL, 18, 0.35, 0.04);
        return true;
    }

    private boolean erase(Player player, Profile profile) {
        long millis = Math.round(param(player, "time_erase.duration", 2) * 1000);
        UUID id = player.getUniqueId();
        erased.put(id, System.currentTimeMillis() + millis);
        player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, (int) (millis / 50), 0, false, false));
        player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, (int) (millis / 50), 1, false, false));
        for (Player other : player.getServer().getOnlinePlayers()) {
            if (!other.equals(player)) {
                other.hidePlayer(plugin, player);
            }
        }
        for (Entity entity : player.getNearbyEntities(32, 32, 32)) {
            if (entity instanceof Mob mob && player.equals(mob.getTarget())) {
                mob.setTarget(null);
            }
        }
        Fx.sound(player.getLocation(), Sound.BLOCK_END_PORTAL_SPAWN, 0.5f, 2f);
        new BukkitRunnable() {
            @Override
            public void run() {
                if (!player.isOnline()) {
                    cancel();
                    return;
                }
                if (!active(erased, player)) {
                    finish(player, true);
                    cancel();
                    return;
                }
                Location afterimage = player.getLocation();
                Fx.dust(afterimage.clone().add(0, 1, 0), CRIMSON, 1.25f, 6, 0.38);
                if (player.getTicksLived() % 4 == 0) {
                    Fx.burst(afterimage.clone().add(0, 1, 0), Particle.REVERSE_PORTAL, 7, 0.25, 0.03);
                    Fx.dustRing(afterimage.clone().add(0, 0.08, 0), 0.55, CRIMSON, 0.9f, 14);
                }
            }
        }.runTaskTimer(plugin, 1L, 2L);
        return true;
    }

    private void finish(Player player, boolean bonus) {
        erased.remove(player.getUniqueId());
        for (Player other : player.getServer().getOnlinePlayers()) {
            other.showPlayer(plugin, player);
        }
        player.removePotionEffect(PotionEffectType.INVISIBILITY);
        if (bonus) {
            afterErase.put(player.getUniqueId(), System.currentTimeMillis() + 3000);
            Fx.sound(player.getLocation(), Sound.BLOCK_GLASS_BREAK, 1f, 0.5f);
            Fx.burst(player.getLocation().add(0, 1, 0), Particle.REVERSE_PORTAL, 40, 0.5, 0.05);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onHurt(EntityDamageEvent event) {
        if (event.getEntity() instanceof Player player && is(player) && active(erased, player)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        Entity source = event.getDamager() instanceof Projectile shot && shot.getShooter() instanceof Entity shooter ? shooter : event.getDamager();
        if (source instanceof Player attacker && is(attacker)) {
            if (active(erased, attacker)) {
                event.setCancelled(true);
                return;
            }
            if (active(afterErase, attacker) && !(event.getDamager() instanceof Projectile)) {
                afterErase.remove(attacker.getUniqueId());
                event.setDamage(event.getDamage() * (1 + param(attacker, "time_erase.exit_bonus", 0.6)));
                Fx.dust(event.getEntity().getLocation().add(0, 1, 0), CRIMSON, 2f, 25, 0.4);
            }
        }
        if (!(event.getEntity() instanceof Player victim) || !is(victim)) {
            return;
        }
        if (active(epitaph, victim) && source instanceof LivingEntity attacker) {
            event.setCancelled(true);
            epitaph.remove(victim.getUniqueId());
            Location spot = Powers.behind(attacker);
            if (spot != null) {
                victim.teleport(spot);
            }
            Fx.sound(victim.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 0.8f, 0.6f);
            victim.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 60, 0));
            return;
        }
        if (ThreadLocalRandom.current().nextDouble() < param(victim, "dodge", 0.08)) {
            event.setCancelled(true);
            Vector side = victim.getLocation().getDirection().crossProduct(new Vector(0, 1, 0)).normalize().multiply(0.5);
            victim.setVelocity(side.setY(0.1));
            Fx.dust(victim.getLocation().add(0, 1, 0), CRIMSON, 1f, 10, 0.3);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onTarget(EntityTargetLivingEntityEvent event) {
        if (event.getTarget() instanceof Player player && is(player) && active(erased, player)) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onProjectile(ProjectileHitEvent event) {
        if (event.getHitEntity() instanceof Player player && is(player) && active(erased, player)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        if (erased.containsKey(event.getPlayer().getUniqueId())) {
            finish(event.getPlayer(), false);
        }
    }

    @Override
    public void release(Player player) {
        finish(player, false);
        epitaph.remove(player.getUniqueId());
    }

    @Override
    public void disable() {
        for (UUID id : Map.copyOf(erased).keySet()) {
            Player player = plugin.getServer().getPlayer(id);
            if (player != null) {
                finish(player, false);
            }
        }
    }
}
