package lineage.px.classes.november_rain

import lineage.px.classes.common.Hitscan
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.vfx.Shapes
import org.bukkit.Particle
import org.bukkit.Sound

// The rain falls sideways: a horizontal torrent that shoves everything in a line.
class SideRain(private val owner: NovemberRainClass) : Ability("side_rain", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val line = Hitscan.line(player, context.param("range", 10.0), 1.0)
        context.services.vfx.particles.draw(Shapes.line(player.eyeLocation, line.end, 0.3), Particle.SPLASH, spread = 0.3)
        val push = player.eyeLocation.direction.setY(0).normalize().multiply(context.param("knockback", 1.6)).setY(0.25)
        owner.foes(player, line.targets).forEach {
            owner.drops(context, it, context.param("damage", 3.0))
            it.velocity = push
        }
        player.world.playSound(player.location, Sound.ENTITY_PLAYER_SPLASH_HIGH_SPEED, 1f, 0.8f)
        return CastResult.Ok
    }
}
