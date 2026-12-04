package lineage.px.classes.killer_queen

import org.bukkit.entity.Player
import org.bukkit.entity.Projectile
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent

// Whoever hurts Kira while Bites the Dust is active gets marked.
class BitesTheDustListener(private val owner: KillerQueenClass) : Listener {
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    fun onHit(event: EntityDamageByEntityEvent) {
        val kira = event.entity as? Player ?: return
        val loop = owner.dusted[kira.uniqueId] ?: return
        val attacker = event.damageSource.causingEntity ?: ((event.damager as? Projectile)?.shooter as? org.bukkit.entity.Entity) ?: event.damager
        if (attacker != kira) loop.marked += attacker.uniqueId
    }
}
