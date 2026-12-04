package lineage.px.classes.ringo

import lineage.px.core.combat.AbilityDamage
import lineage.px.core.combat.Duels
import org.bukkit.entity.Entity
import org.bukkit.entity.Projectile
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent

// Duels also count for melee hits and plain arrows, not only abilities.
class DuelListener : Listener {
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    fun onHit(event: EntityDamageByEntityEvent) {
        if (AbilityDamage.dealing) return
        val source = (event.damager as? Projectile)?.shooter as? Entity ?: event.damager
        event.damage *= Duels.multiplier(source, event.entity)
    }
}
