package lineage.px.classes.purple_haze

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.model.StandFollower
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.util.Vector

// Purple Haze throws one of its knuckle capsules: it breaks into a virus cloud where it lands.
class Capsule(private val owner: PurpleHazeClass) : Ability("capsule", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        context.services.stands.show(player, PurpleHazeClass.STAND, 20, StandFollower.Anchor.FRONT, "punch")
        val direction = player.eyeLocation.direction
        val shot = context.services.shots.fire(player, player.eyeLocation.add(direction.clone().multiply(0.6)),
            direction.multiply(context.param("speed", 1.0)).add(Vector(0.0, 0.15, 0.0)), Material.LIME_DYE, 30, 0.4, 0.4f) { burst(context, it.location) }
        shot.onEnd = { at, _ -> burst(context, at) }
        return CastResult.Ok
    }

    private fun burst(context: CastContext, at: Location) {
        at.world.playSound(at, Sound.BLOCK_GLASS_BREAK, 1f, 1.3f)
        owner.cloud(context, at, context.param("radius", 3.0), context.param("duration", 5.0))
    }
}
