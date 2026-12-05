package lineage.px.core.timestop

import org.bukkit.entity.Projectile
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.ProjectileHitEvent
import org.bukkit.event.player.PlayerQuitEvent
import org.bukkit.event.world.EntitiesUnloadEvent

// Hits on frozen targets are stored instead of dealt; frozen projectiles can't land.
class TimeStopListener(private val engine: TimeStopEngine) : Listener {
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    fun onHit(event: EntityDamageByEntityEvent) {
        val source = event.damageSource.causingEntity ?: ((event.damager as? Projectile)?.shooter as? org.bukkit.entity.Entity) ?: event.damager
        if (engine.store(event.entity, source.uniqueId, event.finalDamage)) event.isCancelled = true
    }

    @EventHandler
    fun onQuit(event: PlayerQuitEvent) = engine.release(event.player)

    @EventHandler
    fun onUnload(event: EntitiesUnloadEvent) = event.entities.forEach(engine::release)

    @EventHandler(ignoreCancelled = true)
    fun onProjectile(event: ProjectileHitEvent) {
        if (engine.isFrozen(event.entity)) event.isCancelled = true
    }
}
