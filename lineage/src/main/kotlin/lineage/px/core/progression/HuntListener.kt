package lineage.px.core.progression

import lineage.px.core.lineage.ClassService
import lineage.px.core.tree.StatKind
import lineage.px.core.tree.TreeService
import org.bukkit.entity.Player
import org.bukkit.entity.Projectile
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.PlayerDeathEvent

// Predators earn XP for player kills, if they did most of the recent damage and haven't farmed this victim lately.
class HuntListener(
    private val classes: ClassService,
    private val tree: TreeService,
    private val progression: Progression,
    private val damage: DamageLedger,
    private val hunts: HuntLedger,
    private val baseXp: () -> Int,
) : Listener {
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    fun onHit(event: EntityDamageByEntityEvent) {
        val victim = event.entity as? Player ?: return
        val attacker = event.damageSource.causingEntity as? Player ?: (event.damager as? Projectile)?.shooter as? Player ?: event.damager as? Player ?: return
        if (attacker != victim) damage.record(victim.uniqueId, attacker.uniqueId, event.finalDamage)
    }

    @EventHandler
    fun onDeath(event: PlayerDeathEvent) {
        val victim = event.player
        val killer = victim.killer ?: return
        val multiplier = (classes.current(killer)?.huntXpMultiplier(killer) ?: 0.0) + tree.stat(killer, StatKind.HUNT)
        val share = damage.share(victim.uniqueId, killer.uniqueId)
        damage.forget(victim.uniqueId)
        if (multiplier <= 0 || share <= 0.5 || !hunts.allowed(killer.uniqueId, victim.uniqueId)) return
        progression.give(killer, (baseXp() * multiplier).toInt())
    }
}
