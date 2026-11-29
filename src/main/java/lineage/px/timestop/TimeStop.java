package lineage.px.timestop;

import arcana.px.util.Damage;
import lineage.px.origin.Attributes;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Block;
import org.bukkit.entity.ComplexEntityPart;
import org.bukkit.entity.Display;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Fireball;
import org.bukkit.entity.Hanging;
import org.bukkit.entity.Interaction;
import org.bukkit.entity.LightningStrike;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Marker;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.Cancellable;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockBurnEvent;
import org.bukkit.event.block.BlockDispenseEvent;
import org.bukkit.event.block.BlockFadeEvent;
import org.bukkit.event.block.BlockFormEvent;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.event.block.BlockGrowEvent;
import org.bukkit.event.block.BlockIgniteEvent;
import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.event.block.BlockPistonRetractEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.block.BlockRedstoneEvent;
import org.bukkit.event.block.BlockSpreadEvent;
import org.bukkit.event.block.LeavesDecayEvent;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.entity.EntityTargetEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.world.EntitiesLoadEvent;
import org.bukkit.event.world.EntitiesUnloadEvent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.ToIntFunction;

// Frozen entities keep their old AI and gravity in a tag, so a crash or unload mid-stop can't leave them stuck.
public final class TimeStop implements Listener {
    private static final NamespacedKey TAG = new NamespacedKey("lineage", "time_stop");
    private static final Attribute[] STILL = {Attribute.MOVEMENT_SPEED, Attribute.JUMP_STRENGTH, Attribute.GRAVITY,
            Attribute.FLYING_SPEED};
    private static final Set<CreatureSpawnEvent.SpawnReason> HALTED_SPAWNS = EnumSet.of(
            CreatureSpawnEvent.SpawnReason.NATURAL, CreatureSpawnEvent.SpawnReason.SPAWNER,
            CreatureSpawnEvent.SpawnReason.REINFORCEMENTS, CreatureSpawnEvent.SpawnReason.PATROL,
            CreatureSpawnEvent.SpawnReason.RAID, CreatureSpawnEvent.SpawnReason.BREEDING,
            CreatureSpawnEvent.SpawnReason.EGG, CreatureSpawnEvent.SpawnReason.SLIME_SPLIT);

    private final Plugin plugin;
    private final Map<UUID, Zone> zones = new HashMap<>();
    private final Map<UUID, Frozen> frozen = new HashMap<>();

    public TimeStop(Plugin plugin) {
        this.plugin = plugin;
    }

    public static final class Zone {
        private final Player caster;
        private final Location center;
        private final double radius;
        private final int duration;
        private final ToIntFunction<Player> grace;
        private final double multiplier;
        private final Runnable onEnd;
        private final Set<UUID> members = new HashSet<>();
        private int elapsed;
        private BukkitTask task;

        private Zone(Player caster, double radius, int duration, ToIntFunction<Player> grace, double multiplier, Runnable onEnd) {
            this.caster = caster;
            this.center = caster.getLocation();
            this.radius = radius;
            this.duration = duration;
            this.grace = grace;
            this.multiplier = multiplier;
            this.onEnd = onEnd;
        }

        public int remaining() {
            return duration - elapsed;
        }

        public Location center() {
            return center.clone();
        }

        public List<Player> frozenPlayers() {
            List<Player> players = new ArrayList<>();
            for (Player player : center.getWorld().getPlayers()) {
                if (members.contains(player.getUniqueId())) {
                    players.add(player);
                }
            }
            return players;
        }

        private boolean contains(Location location) {
            return location.getWorld() == center.getWorld() && location.distanceSquared(center) <= radius * radius;
        }
    }

    private static final class Frozen {
        private final Entity entity;
        private final Zone zone;
        private final Vector velocity;
        private final boolean gravity;
        private final Boolean ai;
        private final int fuse;
        private final Vector acceleration;
        private double damage;

        private Frozen(Entity entity, Zone zone) {
            this.entity = entity;
            this.zone = zone;
            this.velocity = entity.getVelocity();
            this.gravity = entity.hasGravity();
            this.ai = entity instanceof Mob mob ? mob.hasAI() : null;
            this.fuse = entity instanceof TNTPrimed tnt ? tnt.getFuseTicks() : -1;
            this.acceleration = entity instanceof Fireball fireball ? fireball.getAcceleration() : null;
        }
    }

    public Zone zone(Player caster) {
        return zones.get(caster.getUniqueId());
    }

    public boolean frozen(Entity entity) {
        return frozen.containsKey(entity.getUniqueId());
    }

    public Zone start(Player caster, double radius, int duration, ToIntFunction<Player> grace, double multiplier, Runnable onEnd) {
        if (zones.containsKey(caster.getUniqueId()) || frozen(caster)) {
            return null;
        }
        Location start = caster.getLocation();
        // A frozen entity can belong to only one zone. Reject intersecting time stops
        // rather than letting the first zone to end thaw entities still inside another.
        for (Zone active : zones.values()) {
            if (active.center.getWorld() == start.getWorld()) {
                double reach = active.radius + radius;
                if (active.center.distanceSquared(start) <= reach * reach) {
                    return null;
                }
            }
        }
        Zone zone = new Zone(caster, radius, duration, grace, multiplier, onEnd);
        zones.put(caster.getUniqueId(), zone);
        scan(zone);
        zone.task = plugin.getServer().getScheduler().runTaskTimer(plugin, () -> tick(zone), 1L, 1L);
        return zone;
    }

    public void end(Player caster) {
        Zone zone = zones.get(caster.getUniqueId());
        if (zone != null) {
            stop(zone, true);
        }
    }

    public void stopAll() {
        new ArrayList<>(zones.values()).forEach(zone -> stop(zone, false));
    }

    private void tick(Zone zone) {
        zone.elapsed++;
        if (!zone.caster.isOnline() || zone.caster.isDead() || zone.elapsed >= zone.duration) {
            stop(zone, true);
            return;
        }
        if (zone.elapsed % 5 == 0) {
            scan(zone);
        }
        for (UUID id : zone.members) {
            Frozen state = frozen.get(id);
            if (state != null && state.entity.isValid()) {
                hold(state);
            }
        }
    }

    private void stop(Zone zone, boolean resume) {
        if (zones.remove(zone.caster.getUniqueId()) == null) {
            return;
        }
        zone.task.cancel();
        List<Frozen> thawed = new ArrayList<>();
        for (UUID id : zone.members) {
            Frozen state = frozen.get(id);
            if (state != null && state.zone == zone) {
                thaw(state);
                thawed.add(state);
            }
        }
        zone.members.clear();
        if (resume) {
            Entity source = zone.caster.isOnline() ? zone.caster : null;
            for (Frozen state : thawed) {
                if (state.damage > 0 && state.entity instanceof LivingEntity living && living.isValid() && !living.isDead()) {
                    Damage.deal(living, state.damage * zone.multiplier, source);
                }
            }
        }
        zone.onEnd.run();
    }

    private void scan(Zone zone) {
        World world = zone.center.getWorld();
        for (Entity entity : world.getNearbyEntities(zone.center, zone.radius, zone.radius, zone.radius)) {
            if (zone.contains(entity.getLocation())) {
                freeze(zone, entity);
            }
        }
    }

    private boolean exempt(Zone zone, Entity entity) {
        Player caster = zone.caster;
        if (entity == caster || entity.equals(caster.getVehicle()) || caster.getPassengers().contains(entity)) {
            return true;
        }
        if (entity instanceof Display || entity instanceof Interaction || entity instanceof Marker
                || entity instanceof Hanging || entity instanceof ComplexEntityPart || entity instanceof LightningStrike) {
            return true;
        }
        if (entity instanceof Projectile projectile && caster.equals(projectile.getShooter()) && projectile.getTicksLived() < 3) {
            return true;
        }
        if (entity instanceof Player player) {
            return player.getGameMode() == GameMode.SPECTATOR || zone.elapsed < zone.grace.applyAsInt(player);
        }
        return false;
    }

    private void freeze(Zone zone, Entity entity) {
        if (frozen.containsKey(entity.getUniqueId()) || exempt(zone, entity)) {
            return;
        }
        Frozen state = new Frozen(entity, zone);
        frozen.put(entity.getUniqueId(), state);
        zone.members.add(entity.getUniqueId());
        if (entity instanceof Player player) {
            still(player, true);
            player.setVelocity(new Vector());
            return;
        }
        entity.getPersistentDataContainer().set(TAG, PersistentDataType.STRING,
                (state.ai == null ? "-" : state.ai.toString()) + ":" + state.gravity);
        entity.setGravity(false);
        if (entity instanceof Mob mob) {
            mob.setAI(false);
        }
        hold(state);
    }

    // Players are held still through their own attributes, so the client stops by itself instead of being
    // pulled back every tick. Cancelling movement below only catches what the attributes can't, like knockback.
    private static void still(Player player, boolean frozen) {
        for (Attribute attribute : STILL) {
            Attributes.multiply(player, attribute, "time_stop_" + attribute.getKey().getKey(), frozen ? -1 : 0);
        }
    }

    private static void hold(Frozen state) {
        Entity entity = state.entity;
        entity.setVelocity(new Vector());
        if (entity instanceof Player) {
            return;
        }
        if (entity instanceof TNTPrimed tnt) {
            tnt.setFuseTicks(state.fuse);
        }
        if (entity instanceof Fireball fireball) {
            fireball.setAcceleration(new Vector());
        }
    }

    private void thaw(Frozen state) {
        Entity entity = state.entity;
        frozen.remove(entity.getUniqueId());
        if (entity instanceof Player player) {
            still(player, false);
            return;
        }
        if (!entity.isValid()) {
            return;
        }
        entity.getPersistentDataContainer().remove(TAG);
        entity.setGravity(state.gravity);
        if (entity instanceof Mob mob && state.ai != null) {
            mob.setAI(state.ai);
        }
        if (entity instanceof Fireball fireball && state.acceleration != null) {
            fireball.setAcceleration(state.acceleration);
        }
        entity.setVelocity(state.velocity);
    }

    private static void restore(Entity entity) {
        String raw = entity.getPersistentDataContainer().get(TAG, PersistentDataType.STRING);
        entity.getPersistentDataContainer().remove(TAG);
        if (raw == null || !raw.contains(":")) {
            return;
        }
        String[] parts = raw.split(":");
        entity.setGravity(Boolean.parseBoolean(parts[1]));
        if (entity instanceof Mob mob && !parts[0].equals("-")) {
            mob.setAI(Boolean.parseBoolean(parts[0]));
        }
    }

    private boolean inZone(Location location) {
        for (Zone zone : zones.values()) {
            if (zone.contains(location)) {
                return true;
            }
        }
        return false;
    }

    private void haltIn(Block block, Cancellable event) {
        if (!zones.isEmpty() && inZone(block.getLocation())) {
            event.setCancelled(true);
        }
    }

    private void haltFrozen(Entity entity, Cancellable event) {
        if (!frozen.isEmpty() && frozen(entity)) {
            event.setCancelled(true);
        }
    }

    private static Entity source(Entity damager) {
        return damager instanceof Projectile projectile && projectile.getShooter() instanceof Entity shooter ? shooter : damager;
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onDamage(EntityDamageEvent event) {
        if (frozen.isEmpty()) {
            return;
        }
        Entity attacker = null;
        if (event instanceof EntityDamageByEntityEvent byEntity) {
            if (frozen(byEntity.getDamager())) {
                event.setCancelled(true);
                return;
            }
            attacker = source(byEntity.getDamager());
            if (frozen(attacker)) {
                event.setCancelled(true);
                return;
            }
        }
        Frozen state = frozen.get(event.getEntity().getUniqueId());
        if (state == null) {
            return;
        }
        event.setCancelled(true);
        if (attacker != null && attacker.equals(state.zone.caster)) {
            state.damage += event.getDamage();
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onMove(PlayerMoveEvent event) {
        if (!frozen.isEmpty() && frozen(event.getPlayer()) && (event.hasChangedPosition() || event.hasChangedOrientation())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onInteract(PlayerInteractEvent event) {
        haltFrozen(event.getPlayer(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onInteractEntity(PlayerInteractEntityEvent event) {
        haltFrozen(event.getPlayer(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onDrop(PlayerDropItemEvent event) {
        haltFrozen(event.getPlayer(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onSwap(PlayerSwapHandItemsEvent event) {
        haltFrozen(event.getPlayer(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onConsume(PlayerItemConsumeEvent event) {
        haltFrozen(event.getPlayer(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        haltFrozen(event.getPlayer(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onPlace(BlockPlaceEvent event) {
        haltFrozen(event.getPlayer(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onTeleport(PlayerTeleportEvent event) {
        var cause = event.getCause();
        if (cause != PlayerTeleportEvent.TeleportCause.PLUGIN && cause != PlayerTeleportEvent.TeleportCause.COMMAND) {
            haltFrozen(event.getPlayer(), event);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onShoot(EntityShootBowEvent event) {
        haltFrozen(event.getEntity(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onLaunch(ProjectileLaunchEvent event) {
        if (event.getEntity().getShooter() instanceof Entity shooter) {
            haltFrozen(shooter, event);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onTarget(EntityTargetEvent event) {
        haltFrozen(event.getEntity(), event);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        Zone zone = zones.get(player.getUniqueId());
        if (zone != null) {
            stop(zone, true);
        }
        Frozen state = frozen.get(player.getUniqueId());
        if (state != null) {
            state.zone.members.remove(player.getUniqueId());
            thaw(state);
        }
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        if (!frozen(event.getPlayer())) {
            still(event.getPlayer(), false);
        }
    }

    @EventHandler
    public void onUnload(EntitiesUnloadEvent event) {
        if (frozen.isEmpty()) {
            return;
        }
        for (Entity entity : event.getEntities()) {
            Frozen state = frozen.get(entity.getUniqueId());
            if (state != null) {
                state.zone.members.remove(entity.getUniqueId());
                thaw(state);
            }
        }
    }

    @EventHandler
    public void onLoad(EntitiesLoadEvent event) {
        for (Entity entity : event.getEntities()) {
            if (entity.getPersistentDataContainer().has(TAG) && !frozen(entity)) {
                restore(entity);
            }
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onSpawn(CreatureSpawnEvent event) {
        if (!zones.isEmpty() && HALTED_SPAWNS.contains(event.getSpawnReason()) && inZone(event.getLocation())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onFlow(BlockFromToEvent event) {
        haltIn(event.getBlock(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onGrow(BlockGrowEvent event) {
        haltIn(event.getBlock(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onForm(BlockFormEvent event) {
        haltIn(event.getBlock(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onSpread(BlockSpreadEvent event) {
        haltIn(event.getBlock(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onFade(BlockFadeEvent event) {
        haltIn(event.getBlock(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onBurn(BlockBurnEvent event) {
        haltIn(event.getBlock(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onIgnite(BlockIgniteEvent event) {
        if (event.getCause() != BlockIgniteEvent.IgniteCause.FLINT_AND_STEEL) {
            haltIn(event.getBlock(), event);
        }
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onDecay(LeavesDecayEvent event) {
        haltIn(event.getBlock(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onPistonExtend(BlockPistonExtendEvent event) {
        haltIn(event.getBlock(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onPistonRetract(BlockPistonRetractEvent event) {
        haltIn(event.getBlock(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onDispense(BlockDispenseEvent event) {
        haltIn(event.getBlock(), event);
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onRedstone(BlockRedstoneEvent event) {
        if (!zones.isEmpty() && inZone(event.getBlock().getLocation())) {
            event.setNewCurrent(event.getOldCurrent());
        }
    }
}
