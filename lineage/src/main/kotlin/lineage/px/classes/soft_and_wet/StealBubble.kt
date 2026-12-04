package lineage.px.classes.soft_and_wet

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.model.StandFollower
import org.bukkit.Particle
import org.bukkit.Sound

// A slow bubble that steals one thing when it pops. Double Steal (keystone): it also steals the next thing on the list.
class StealBubble(id: String, slot: AbilitySlot, private val what: SoftAndWetClass.Steal, private val owner: SoftAndWetClass) : Ability(id, slot) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        context.services.stands.show(player, SoftAndWetClass.STAND, 15, StandFollower.Anchor.FRONT, "punch")
        val direction = player.eyeLocation.direction
        val speed = owner.bubbleSpeed(player, context.param("speed", 0.35))
        val count = context.paramInt("bubbles", 1)
        repeat(count) { i ->
            val spread = direction.clone().rotateAroundY((i - (count - 1) / 2.0) * 0.12)
            val shot = context.services.shots.fire(player, player.eyeLocation.add(spread.clone().multiply(0.8)), spread.clone().multiply(speed),
                null, context.paramInt("lifetime-ticks", 60), 0.5) { target ->
                owner.steal(context, target, what, spread)
                if (context.has("double_steal")) {
                    val next = SoftAndWetClass.Steal.entries[(what.ordinal + 1) % SoftAndWetClass.Steal.entries.size]
                    owner.steal(context, target, next, spread)
                }
            }
            shot.trail = {
                it.world.spawnParticle(Particle.BUBBLE, it, 3, 0.15, 0.15, 0.15, 0.0)
                it.world.spawnParticle(Particle.DOLPHIN, it, 2, 0.1, 0.1, 0.1, 0.0)
            }
        }
        player.world.playSound(player.location, Sound.BLOCK_BUBBLE_COLUMN_UPWARDS_INSIDE, 1f, 1.4f)
        return CastResult.Ok
    }
}
