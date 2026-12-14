package lineage.px.classes.bog_witch

import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Projectile
import org.bukkit.entity.Slime
import org.bukkit.entity.Witch
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityTargetLivingEntityEvent

// Slimes and witches ignore her. Whoever carries the weak curse hits softer.
class BogWitchListener(private val owner: BogWitchClass) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onTarget(event: EntityTargetLivingEntityEvent) {
        if (event.entity !is Slime && event.entity !is Witch) return
        val player = event.target as? Player ?: return
        if (owner.playing(player)) event.isCancelled = true
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    fun onHit(event: EntityDamageByEntityEvent) {
        val source = (event.damager as? Projectile)?.shooter as? LivingEntity ?: event.damager as? LivingEntity ?: return
        val reduction = owner.weakReduction(source)
        if (reduction > 0) event.damage *= 1 - reduction
    }
}
