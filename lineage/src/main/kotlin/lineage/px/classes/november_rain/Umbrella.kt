package lineage.px.classes.november_rain

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.vfx.Shapes
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Projectile
import org.bukkit.util.Vector

// A ring of protective rain around Jodio: any projectile that enters is beaten into the ground.
class Umbrella : Ability("umbrella", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 4.0)
        var age = 0
        context.services.vfx.particles.animate(context.ticks("duration", 5.0)) { _ ->
            if (!player.isOnline) return@animate
            val center = player.location
            if (age++ % 3 == 0) context.services.vfx.particles.draw(Shapes.ring(center.clone().add(0.0, 3.0, 0.0), radius, 20), Particle.FALLING_WATER)
            center.getNearbyEntities(radius, radius, radius).filterIsInstance<Projectile>()
                .filter { it.shooter != player }
                .forEach { it.velocity = Vector(0.0, -1.5, 0.0) }
        }
        player.world.playSound(player.location, Sound.WEATHER_RAIN_ABOVE, 1f, 1f)
        return CastResult.Ok
    }
}
