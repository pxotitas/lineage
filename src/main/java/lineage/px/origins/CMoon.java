package lineage.px.origins;

import arcana.px.util.Damage;
import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.Attributes;
import lineage.px.origin.OriginClass;
import lineage.px.origin.Powers;
import org.bukkit.Color;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class CMoon extends OriginClass {
    private static final Color MOON = Color.fromRGB(120, 230, 140);
    private final Map<UUID, Long> walking = new HashMap<>();
    private final Map<UUID, Long> safeFall = new HashMap<>();

    public CMoon() {
        ability("gravity_field", this::field);
        ability("wall_walk", this::wallWalk);
    }

    @Override
    public void enable(org.bukkit.plugin.Plugin plugin) {
        super.enable(plugin);
        plugin.getServer().getScheduler().runTaskTimer(plugin, this::walk, 2L, 2L);
    }

    // Gravity Inversion: the target falls upward, then the world takes it back.
    @Override
    protected boolean cast(Player player, Profile profile) {
        LivingEntity target = Powers.first(player, 4.5, 0.6);
        if (target == null) {
            return false;
        }
        Damage.deal(target, param(player, "gravity_inversion.damage", 4), player);
        int ticks = (int) Math.round(param(player, "gravity_inversion.duration", 2) * 20);
        target.addPotionEffect(new PotionEffect(PotionEffectType.LEVITATION, ticks, (int) param(player, "gravity_inversion.strength", 3)));
        Fx.dustRing(target.getLocation().add(0, 0.1, 0), 0.8, MOON, 1.2f, 16);
        Fx.sound(target.getLocation(), Sound.ENTITY_SHULKER_SHOOT, 1f, 0.6f);
        return true;
    }

    // Gravity Field: for a few seconds everything around you falls toward you.
    private boolean field(Player player, Profile profile) {
        double radius = param(player, "gravity_field.radius", 8);
        int ticks = (int) Math.round(param(player, "gravity_field.duration", 3) * 20);
        double pull = param(player, "gravity_field.pull", 0.35);
        Fx.sound(player.getLocation(), Sound.BLOCK_BEACON_AMBIENT, 1.5f, 0.5f);
        new BukkitRunnable() {
            int left = ticks / 5;

            @Override
            public void run() {
                if (left-- <= 0 || !player.isOnline() || player.isDead()) {
                    cancel();
                    return;
                }
                Location center = player.getLocation().add(0, 1, 0);
                Fx.dustRing(center, radius * left / Math.max(1.0, ticks / 5.0), MOON, 1f, 24);
                for (Entity entity : center.getWorld().getNearbyEntities(center, radius, radius, radius)) {
                    if (entity instanceof Item || Powers.foe(player, entity)) {
                        Vector toward = center.toVector().subtract(entity.getLocation().toVector());
                        if (toward.lengthSquared() > 1) {
                            entity.setVelocity(entity.getVelocity().add(toward.normalize().multiply(pull)));
                        }
                    }
                }
            }
        }.runTaskTimer(plugin, 0L, 5L);
        return true;
    }

    // Wall Walk: walk up walls, and look straight up to fall onto the ceiling.
    private boolean wallWalk(Player player, Profile profile) {
        long millis = Math.round(param(player, "wall_walk.duration", 6) * 1000);
        walking.put(player.getUniqueId(), System.currentTimeMillis() + millis);
        Fx.sound(player.getLocation(), Sound.ENTITY_ILLUSIONER_PREPARE_MIRROR, 1f, 1.4f);
        return true;
    }

    private void walk() {
        long now = System.currentTimeMillis();
        for (Player player : plugin.getServer().getOnlinePlayers()) {
            Long until = walking.get(player.getUniqueId());
            if (until == null) {
                continue;
            }
            if (until < now || !is(player) || player.getGameMode() == GameMode.SPECTATOR) {
                stop(player);
                continue;
            }
            boolean ceiling = player.getLocation().getPitch() < -60;
            Attributes.add(player, Attribute.GRAVITY, "c_moon_gravity", ceiling ? -0.16 : 0);
            player.setFallDistance(0);
            Block feet = player.getLocation().getBlock();
            BlockFace facing = player.getFacing();
            boolean ahead = Powers.solid(feet.getRelative(facing)) || Powers.solid(feet.getRelative(BlockFace.UP).getRelative(facing));
            if (!ceiling && ahead && player.getCurrentInput().isForward()) {
                player.setVelocity(player.getVelocity().setY(0.28));
            }
            if (player.getTicksLived() % 4 == 0) {
                Fx.dust(player.getLocation(), MOON, 0.8f, 3, 0.3);
            }
        }
    }

    private void stop(Player player) {
        walking.remove(player.getUniqueId());
        Attributes.add(player, Attribute.GRAVITY, "c_moon_gravity", 0);
        safeFall.put(player.getUniqueId(), System.currentTimeMillis() + 4000);
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onFall(EntityDamageEvent event) {
        if (event.getCause() == EntityDamageEvent.DamageCause.FALL && event.getEntity() instanceof Player player) {
            Long until = safeFall.get(player.getUniqueId());
            if (walking.containsKey(player.getUniqueId()) || until != null && until > System.currentTimeMillis()) {
                event.setCancelled(true);
            }
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        if (walking.containsKey(event.getPlayer().getUniqueId())) {
            stop(event.getPlayer());
        }
    }

    @Override
    public void release(Player player) {
        stop(player);
    }

    @Override
    public void disable() {
        for (UUID id : Map.copyOf(walking).keySet()) {
            Player player = plugin.getServer().getPlayer(id);
            if (player != null) {
                stop(player);
            }
        }
    }
}
