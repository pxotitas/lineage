package lineage.px.classes.common

import lineage.px.core.ability.CastContext
import lineage.px.core.combat.Allies
import lineage.px.core.combat.Targeting
import org.bukkit.Location
import org.bukkit.entity.LivingEntity

// Something left on the ground that fires once when someone steps close (Echoes' sounds, Stone Free's string).
// Allies of the caster never set it off unless `allies` handles them.
object Traps {
    fun place(
        context: CastContext,
        at: Location,
        radius: Double,
        ticks: Int,
        idle: (Location) -> Unit,
        allies: ((LivingEntity) -> Unit)? = null,
        onTrigger: (List<LivingEntity>, Location) -> Unit,
    ) {
        val player = context.player
        var done = false
        context.services.vfx.particles.animate(ticks) { _ ->
            if (done) return@animate
            idle(at)
            val near = Targeting.radius(at, radius, player).filter { it != player.vehicle }
            val (friends, foes) = near.partition { Allies.allied(player, it) }
            if (foes.isNotEmpty()) {
                done = true
                onTrigger(foes, at)
            } else if (allies != null && friends.isNotEmpty()) {
                done = true
                friends.forEach(allies)
            }
        }
    }
}
