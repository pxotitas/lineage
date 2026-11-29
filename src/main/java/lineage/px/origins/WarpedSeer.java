package lineage.px.origins;

import arcana.px.util.Fx;
import lineage.px.data.Profile;
import lineage.px.origin.OriginClass;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Enderman;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;

// Blink and Stare are JSON scripts. Swap and the enderman passives need Java.
public final class WarpedSeer extends OriginClass {
    public WarpedSeer() {
        ability("swap", this::swap);
    }

    private boolean swap(Player player, Profile profile) {
        LivingEntity target = aimed(player, (int) param(player, "swap.range", 24));
        if (target == null || target instanceof Player other && other.isMarkedInvulnerable()) {
            return false;
        }
        Location mine = player.getLocation();
        Location theirs = target.getLocation();
        mine.setDirection(theirs.toVector().subtract(mine.toVector()).multiply(-1));
        theirs.setDirection(mine.toVector().subtract(theirs.toVector()).multiply(-1));
        if (!target.teleport(mine)) {
            return false;
        }
        if (!player.teleport(theirs)) {
            target.teleport(theirs);
            return false;
        }
        player.setFallDistance(0);
        target.setFallDistance(0);
        Fx.burst(mine.clone().add(0, 1, 0), Particle.PORTAL, 40, 0.4, 0.5);
        Fx.burst(theirs.clone().add(0, 1, 0), Particle.PORTAL, 40, 0.4, 0.5);
        Fx.sound(theirs, Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1.2f);
        Fx.sound(mine, Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 0.8f);
        return true;
    }

    @EventHandler(ignoreCancelled = true)
    public void onTarget(EntityTargetLivingEntityEvent event) {
        if (event.getEntity() instanceof Enderman && event.getTarget() instanceof Player player && is(player)
                && event.getReason() != EntityTargetLivingEntityEvent.TargetReason.TARGET_ATTACKED_ENTITY) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onPearl(EntityDamageEvent event) {
        if (event.getEntity() instanceof Player player && is(player)
                && event.getDamageSource().getDamageType() == org.bukkit.damage.DamageType.ENDER_PEARL) {
            event.setCancelled(true);
        }
    }

    @Override
    public void tick(Player player, Profile profile) {
        boolean rain = player.getWorld().hasStorm() && player.getLocation().getBlock().getLightFromSky() >= 15;
        if (player.isInWater() || rain) {
            player.damage(param(player, "water_damage", 1));
            Fx.burst(player.getLocation().add(0, 1, 0), Particle.PORTAL, 10, 0.3, 0.2);
        }
    }
}
