package lineage.px.core.combatlog

import org.bukkit.entity.Player
import org.bukkit.entity.Projectile
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.PlayerDeathEvent
import org.bukkit.event.player.PlayerQuitEvent

class CombatLogListener(private val tag: CombatTag) : Listener {
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    fun onHit(event: EntityDamageByEntityEvent) {
        val victim = event.entity as? Player ?: return
        val attacker = event.damager as? Player ?: ((event.damager as? Projectile)?.shooter as? Player) ?: event.damageSource.causingEntity as? Player ?: return
        if (attacker != victim) tag.tag(attacker, victim)
    }

    @EventHandler
    fun onDeath(event: PlayerDeathEvent) = tag.clear(event.player)

    @EventHandler(priority = EventPriority.LOWEST)
    fun onQuit(event: PlayerQuitEvent) {
        if (!tag.tagged(event.player)) return
        tag.clear(event.player)
        event.player.health = 0.0
    }
}
