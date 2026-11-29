package lineage.px.origins;

import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.Kits;
import lineage.px.origin.OriginClass;
import org.bukkit.Color;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.block.Biome;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Creaking;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.event.world.EntitiesLoadEvent;
import org.bukkit.event.world.EntitiesUnloadEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public final class PaleWatcher extends OriginClass {
    private static final NamespacedKey HELD = new NamespacedKey("lineage", "pale_held");
    private static final double WARD_RADIUS = 24;
    private static final double MARK_FLAT = 2;
    private final Set<UUID> held = new HashSet<>();
    private final Map<UUID, UUID> marks = new HashMap<>();
    private final Map<UUID, Long> markEnds = new HashMap<>();

    @Override
    public void enable(Plugin plugin) {
        super.enable(plugin);
        plugin.getServer().getScheduler().runTaskTimer(plugin, this::wardCreakings, 1L, 1L);
    }

    // A creaking picks its target in Creaking#checkCanMove by writing ATTACK_TARGET straight into its brain,
    // so EntityTargetEvent never fires for it. Creakings locked onto a watcher get their AI paused until
    // someone else is around to chase, or the watcher leaves.
    private void wardCreakings() {
        Set<Creaking> creakings = new HashSet<>();
        for (Player player : plugin.getServer().getOnlinePlayers()) {
            if (is(player)) {
                creakings.addAll(player.getLocation().getNearbyEntitiesByType(Creaking.class, WARD_RADIUS));
            }
        }
        for (UUID id : List.copyOf(held)) {
            if (plugin.getServer().getEntity(id) instanceof Creaking creaking && creaking.isValid()) {
                creakings.add(creaking);
            } else {
                held.remove(id);
            }
        }
        creakings.forEach(this::ward);
    }

    private void ward(Creaking creaking) {
        if (!(creaking.getTarget() instanceof Player watcher) || !is(watcher)) {
            release(creaking);
            return;
        }
        if (!watcher.isValid() || watcher.isDead() || watcher.getWorld() != creaking.getWorld()
                || watcher.getLocation().distanceSquared(creaking.getLocation()) > WARD_RADIUS * WARD_RADIUS) {
            release(creaking);
            creaking.deactivate();
            return;
        }
        Player prey = prey(creaking);
        if (prey != null) {
            release(creaking);
            creaking.activate(prey);
        } else if (held.add(creaking.getUniqueId())) {
            creaking.setAware(false);
            creaking.getPersistentDataContainer().set(HELD, PersistentDataType.BOOLEAN, true);
        }
    }

    private Player prey(Creaking creaking) {
        Player nearest = null;
        double best = 144;
        for (Player player : creaking.getLocation().getNearbyPlayers(12)) {
            GameMode mode = player.getGameMode();
            if (is(player) || player.isDead() || (mode != GameMode.SURVIVAL && mode != GameMode.ADVENTURE)
                    || !creaking.hasLineOfSight(player)) {
                continue;
            }
            double distance = player.getLocation().distanceSquared(creaking.getLocation());
            if (distance < best) {
                best = distance;
                nearest = player;
            }
        }
        return nearest;
    }

    private void release(Creaking creaking) {
        if (held.remove(creaking.getUniqueId()) || creaking.getPersistentDataContainer().has(HELD)) {
            creaking.setAware(true);
            creaking.getPersistentDataContainer().remove(HELD);
        }
    }

    @Override
    public void disable() {
        for (UUID id : List.copyOf(held)) {
            if (plugin.getServer().getEntity(id) instanceof Creaking creaking) {
                release(creaking);
            }
        }
    }

    @EventHandler
    public void onUnload(EntitiesUnloadEvent event) {
        for (Entity entity : event.getEntities()) {
            if (entity instanceof Creaking creaking && held.contains(creaking.getUniqueId())) {
                release(creaking);
            }
        }
    }

    @EventHandler
    public void onLoad(EntitiesLoadEvent event) {
        for (Entity entity : event.getEntities()) {
            if (entity instanceof Creaking creaking && creaking.getPersistentDataContainer().has(HELD)) {
                release(creaking);
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onCreakingHit(EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof Creaking && event.getEntity() instanceof Player player && is(player)) {
            event.setCancelled(true);
        }
    }

    @Override
    protected ItemStack tune(ItemStack kit, Profile profile) {
        int level = profile.level();
        Material type = level >= 28 ? Material.NETHERITE_SWORD : level >= 20 ? Material.DIAMOND_SWORD
                : level >= 12 ? Material.IRON_SWORD : level >= 5 ? Material.STONE_SWORD : Material.WOODEN_SWORD;
        ItemStack tuned = kit.getType() == type ? kit : kit.withType(type);
        Kits.set(tuned, Enchantment.SHARPNESS, Kits.scale(level, 1, 5));
        return tuned;
    }

    @Override
    protected boolean cast(Player player, Profile profile) {
        LivingEntity target = aimed(player, 30);
        if (target == null) {
            return false;
        }
        int seconds = 10 + 3 * profile.rank("long_gaze");
        marks.put(player.getUniqueId(), target.getUniqueId());
        markEnds.put(player.getUniqueId(), System.currentTimeMillis() + seconds * 1000L);
        target.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, seconds * 20, 0, false, false));
        if (profile.rank("bind") > 0) {
            target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 40, 9));
            Fx.block(target.getLocation(), Material.PALE_OAK_LOG.createBlockData(), 20, 0.4);
        }
        Fx.line(player.getEyeLocation(), target.getEyeLocation(), Particle.PALE_OAK_LEAVES, 0.5);
        Fx.dust(target.getEyeLocation().add(0, 0.6, 0), Color.fromRGB(255, 140, 40), 1.6f, 12, 0.2);
        Fx.sound(target.getLocation(), Sound.ENTITY_CREAKING_ACTIVATE, 1f, 1.2f);
        return true;
    }

    private boolean marked(Player player, LivingEntity target) {
        Long end = markEnds.get(player.getUniqueId());
        return end != null && end > System.currentTimeMillis()
                && target.getUniqueId().equals(marks.get(player.getUniqueId()));
    }

    private static boolean night(Player player) {
        return !player.getWorld().isDayTime();
    }

    @Override
    public void tick(Player player, Profile profile) {
        if (night(player)) {
            effect(player, PotionEffectType.STRENGTH, 0);
            if (profile.rank("pale_sight") > 0) {
                player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, 300, 0, true, false, true));
            }
        } else if (player.getLocation().getBlock().getLightFromSky() >= 12) {
            effect(player, PotionEffectType.WEAKNESS, 0);
        }
    }

    // The Pale Guardian can turn nearby Creakings against the player they strike.
    // Use Creaking.activate rather than Mob#setTarget: Paper exposes this specifically
    // to engage the Creaking's own brain/attack state.
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void rallyCreakings(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player attacker) || !is(attacker)
                || !(event.getEntity() instanceof Player victim) || victim.isDead()
                || (victim.getGameMode() != GameMode.SURVIVAL && victim.getGameMode() != GameMode.ADVENTURE)) {
            return;
        }
        // Defer world mutation until after the damage event has finished dispatching.
        plugin.getServer().getScheduler().runTask(plugin, () -> {
            if (!victim.isOnline() || victim.isDead()
                    || (victim.getGameMode() != GameMode.SURVIVAL && victim.getGameMode() != GameMode.ADVENTURE)) {
                return;
            }
            // Use the actual Creaking target API: Mob#setTarget does not engage its special brain.
            for (Creaking creaking : victim.getLocation().getNearbyEntitiesByType(Creaking.class, 12)) {
                if (creaking.isValid() && !creaking.isDead()) {
                    // A Creaking may have been paused by the Guardian's protection passive.
                    release(creaking);
                    creaking.activate(victim);
                }
            }
        });
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onHit(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player player) || !is(player) || !(event.getEntity() instanceof LivingEntity target)) {
            return;
        }
        double bonus = night(player) ? 0.05 * rank(player, "night_hunter") : 0;
        double flat = 0;
        if (marked(player, target)) {
            flat = MARK_FLAT;
            bonus += 0.25 + (rank(player, "piercing_gaze") > 0 ? 0.25 : 0);
            Fx.sound(target.getLocation(), Sound.ENTITY_PLAYER_ATTACK_CRIT, 0.8f, 0.7f);
            int grasp = rank(player, "grasping");
            if (grasp > 0) {
                target.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 20 * grasp, 1));
            }
            Fx.burst(target.getLocation().add(0, 1, 0), Particle.PALE_OAK_LEAVES, 6, 0.3, 0);
        }
        event.setDamage((event.getDamage() + flat) * (1 + bonus));
        if (holdingKit(player)) {
            xp(player, 1);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onTarget(EntityTargetLivingEntityEvent event) {
        if (event.getEntityType() == EntityType.CREAKING && event.getTarget() instanceof Player player && is(player)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onKill(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        if (killer != null && is(killer) && event.getEntity() instanceof Monster) {
            xp(killer, night(killer) ? 8 : 4);
        }
    }
}
