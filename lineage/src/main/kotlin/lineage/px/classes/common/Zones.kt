package lineage.px.classes.common

import lineage.px.core.ability.CastContext
import lineage.px.core.combat.Targeting
import org.bukkit.Location
import org.bukkit.entity.LivingEntity

// A circle that lasts a few seconds (rain, hail, virus clouds, gravity fields). `center` can move each tick.
object Zones {
    fun run(
        context: CastContext,
        center: () -> Location?,
        radius: Double,
        ticks: Int,
        interval: Int = 10,
        includeCaster: Boolean = false,
        draw: (Location, Double) -> Unit = { _, _ -> },
        onPulse: (List<LivingEntity>, Location) -> Unit,
    ) {
        val player = context.player
        var age = 0
        context.services.vfx.particles.animate(ticks) { _ ->
            if (!player.isOnline) return@animate
            val at = center() ?: return@animate
            if (age % 2 == 0) draw(at, radius)
            if (age++ % interval == 0) {
                val inside = Targeting.radius(at, radius, if (includeCaster) null else player).filter { it != player.vehicle }
                onPulse(inside, at)
            }
        }
    }

    // Where the player is aiming on the ground, up to `range` blocks away.
    fun aimed(context: CastContext, range: Double): Location {
        val player = context.player
        val hit = player.rayTraceBlocks(range)
        return hit?.hitPosition?.toLocation(player.world) ?: player.eyeLocation.add(player.eyeLocation.direction.multiply(range))
    }
}
