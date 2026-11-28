package lineage.px.origins;

import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.OriginClass;
import lineage.px.origin.Powers;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Bee;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

// Royal Jelly is a JSON script. The swarm and the mark need to steer bees, so they live here.
public final class Apiarist extends OriginClass {
    private final NamespacedKey keeper = new NamespacedKey("lineage", "apiarist_bee");
    private final Map<UUID, UUID> marks = new HashMap<>();

    public Apiarist() {
        ability("hive_mind", this::mark);
    }

    // Swarm: friendly bees that go after the mob you look at (or your mark).
    @Override
    protected boolean cast(Player player, Profile profile) {
        LivingEntity target = marked(player);
        if (target == null) {
            target = aimed(player, (int) param(player, "swarm.range", 20));
        }
        if (target == null) {
            return false;
        }
        int count = (int) param(player, "swarm.bees", 3);
        long life = Math.round(param(player, "swarm.duration", 12) * 20);
        Location at = player.getEyeLocation();
        LivingEntity prey = target;
        for (int i = 0; i < count; i++) {
            Bee bee = at.getWorld().spawn(at, Bee.class, false, spawned -> {
                spawned.setPersistent(false);
                spawned.setCannotEnterHiveTicks(Integer.MAX_VALUE);
                spawned.getPersistentDataContainer().set(keeper, PersistentDataType.STRING, player.getUniqueId().toString());
                spawned.setAnger(Integer.MAX_VALUE);
                spawned.setTarget(prey);
            });
            bee.getScheduler().runAtFixedRate(plugin, task -> {
                if (bee.getTicksLived() > life || !player.isOnline()) {
                    Fx.burst(bee.getLocation(), Particle.FALLING_HONEY, 4, 0.2, 0);
                    bee.remove();
                    task.cancel();
                    return;
                }
                bee.setHasStung(false);
                LivingEntity goal = marked(player);
                LivingEntity current = bee.getTarget();
                if (goal != null && goal != current) {
                    bee.setTarget(goal);
                } else if (current == null || current.isDead()) {
                    Powers.foes(player, bee.getLocation(), 10).stream()
                            .filter(foe -> !(foe instanceof Bee)).findFirst().ifPresent(bee::setTarget);
                }
            }, null, 10L, 10L);
        }
        Fx.sound(at, Sound.ENTITY_BEE_LOOP_AGGRESSIVE, 1.2f, 1.1f);
        return true;
    }

    private boolean mark(Player player, Profile profile) {
        LivingEntity target = aimed(player, (int) param(player, "hive_mind.range", 24));
        if (target == null) {
            return false;
        }
        int ticks = (int) Math.round(param(player, "hive_mind.duration", 10) * 20);
        marks.put(player.getUniqueId(), target.getUniqueId());
        target.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, ticks, 0, false, false));
        plugin.getServer().getScheduler().runTaskLater(plugin, () -> marks.remove(player.getUniqueId(), target.getUniqueId()), ticks);
        Fx.burst(target.getEyeLocation(), Particle.WAX_ON, 20, 0.4, 0.05);
        Fx.sound(target.getLocation(), Sound.BLOCK_BEEHIVE_WORK, 1.2f, 1f);
        return true;
    }

    private LivingEntity marked(Player player) {
        UUID id = marks.get(player.getUniqueId());
        Entity entity = id == null ? null : plugin.getServer().getEntity(id);
        return entity instanceof LivingEntity living && !living.isDead() ? living : null;
    }

    private UUID owner(Entity bee) {
        String raw = bee.getPersistentDataContainer().get(keeper, PersistentDataType.STRING);
        return raw == null ? null : UUID.fromString(raw);
    }

    @EventHandler(ignoreCancelled = true)
    public void onBeeTarget(EntityTargetLivingEntityEvent event) {
        if (event.getTarget() instanceof Player player && (is(player) && event.getEntity() instanceof Bee
                || player.getUniqueId().equals(owner(event.getEntity())))) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onMarkedHit(EntityDamageByEntityEvent event) {
        Entity source = event.getDamager() instanceof Projectile shot && shot.getShooter() instanceof Entity shooter ? shooter : event.getDamager();
        UUID beeOwner = owner(source);
        Player player = source instanceof Player direct ? direct : beeOwner == null ? null : plugin.getServer().getPlayer(beeOwner);
        if (player == null || !is(player)) {
            return;
        }
        if (beeOwner != null) {
            event.setDamage(param(player, "swarm.sting", 3));
        }
        if (event.getEntity().getUniqueId().equals(marks.get(player.getUniqueId()))) {
            event.setDamage(event.getDamage() * (1 + param(player, "hive_mind.bonus", 0.2)));
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onHoney(PlayerItemConsumeEvent event) {
        if (is(event.getPlayer()) && event.getItem().getType() == Material.HONEY_BOTTLE) {
            Powers.heal(event.getPlayer(), param(event.getPlayer(), "honey_heal", 6));
        }
    }
}
