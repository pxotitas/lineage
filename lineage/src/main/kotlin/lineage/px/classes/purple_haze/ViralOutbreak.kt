package lineage.px.classes.purple_haze

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.model.StandFollower
import org.bukkit.Sound

// Purple Haze loses control: every capsule opens around it at once. Fugo is caught in it too.
class ViralOutbreak(private val owner: PurpleHazeClass) : Ability("viral_outbreak", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        context.services.stands.show(player, PurpleHazeClass.STAND, 40, StandFollower.Anchor.FRONT, "barrage")
        val count = context.paramInt("capsules", 6)
        val spread = context.param("spread", 5.0)
        val radius = context.param("radius", 3.5)
        val seconds = context.param("duration", 8.0)
        repeat(count) { i ->
            val angle = Math.PI * 2 * i / count
            owner.cloud(context, player.location.add(Math.cos(angle) * spread, 0.0, Math.sin(angle) * spread), radius, seconds)
        }
        owner.cloud(context, player.location, radius, seconds)
        player.world.playSound(player.location, Sound.ENTITY_WITHER_SHOOT, 1f, 0.6f)
        context.services.messages.actionBar(player, "classes.purple_haze.shout.outbreak")
        return CastResult.Ok
    }
}
