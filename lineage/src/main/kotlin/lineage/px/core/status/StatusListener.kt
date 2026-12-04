package lineage.px.core.status

import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Projectile
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDeathEvent
import org.bukkit.event.entity.EntityRegainHealthEvent
import org.bukkit.event.entity.ProjectileLaunchEvent
import org.bukkit.event.player.PlayerQuitEvent

class StatusListener(private val status: StatusManager) : Listener {
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    fun onAttack(event: EntityDamageByEntityEvent) {
        val attacker = event.damager as? LivingEntity ?: return
        if (status.active(attacker).any { it.type.blocksAttack }) event.isCancelled = true
    }

    @EventHandler(ignoreCancelled = true)
    fun onShoot(event: ProjectileLaunchEvent) {
        val shooter = (event.entity as Projectile).shooter as? LivingEntity ?: return
        if (status.active(shooter).any { it.type.blocksAttack }) event.isCancelled = true
    }

    @EventHandler(ignoreCancelled = true)
    fun onHeal(event: EntityRegainHealthEvent) {
        if (status.has(event.entity, StatusType.ANTI_HEAL)) event.isCancelled = true
    }

    @EventHandler
    fun onDeath(event: EntityDeathEvent) = status.forget(event.entity.uniqueId)

    @EventHandler
    fun onQuit(event: PlayerQuitEvent) = status.forgetPlayer(event.player)
}
