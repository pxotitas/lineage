package lineage.px.classes.king_crimson

import org.bukkit.Bukkit
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.event.entity.EntityTargetEvent

// Epitaph's dodge and Time Erase's untouchable window, for whoever has them active.
class EpitaphListener(private val owner: KingCrimsonClass) : Listener {
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    fun onDamage(event: EntityDamageEvent) {
        val player = event.entity as? Player ?: return
        val now = Bukkit.getCurrentTick()
        if ((owner.erasedUntil[player.uniqueId] ?: 0) > now) {
            event.isCancelled = true
            return
        }
        if ((owner.epitaphUntil[player.uniqueId] ?: 0) <= now || event !is EntityDamageByEntityEvent) return
        owner.epitaphUntil.remove(player.uniqueId)
        event.isCancelled = true
        val attacker = event.damageSource.causingEntity ?: event.damager
        val behind = attacker.location.clone().add(attacker.location.direction.setY(0).normalize().multiply(-1.2))
        if (behind.block.isPassable && behind.clone().add(0.0, 1.0, 0.0).block.isPassable) {
            player.teleport(behind.setDirection(attacker.location.toVector().subtract(behind.toVector())))
        }
        player.heal(owner.passive(player, "dodge-heal", 2.0))
        player.world.spawnParticle(Particle.REVERSE_PORTAL, player.location.add(0.0, 1.0, 0.0), 20, 0.3, 0.5, 0.3, 0.05)
        player.world.playSound(player.location, Sound.ENTITY_ENDERMAN_TELEPORT, 0.7f, 1.6f)
    }

    @EventHandler(ignoreCancelled = true)
    fun onTarget(event: EntityTargetEvent) {
        val player = event.target as? Player ?: return
        if ((owner.erasedUntil[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()) event.isCancelled = true
    }
}
