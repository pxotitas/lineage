package lineage.px.classes.magicians_red

import lineage.px.classes.common.Hitscan
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.model.StandFollower
import lineage.px.core.vfx.Shapes
import org.bukkit.Particle
import org.bukkit.Sound

// A straight jet of fire. "YES I AM!": hitting someone already burning brings the beam right back.
class FlameBeam(private val owner: MagiciansRedClass) : Ability("flame_beam", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        context.services.stands.show(player, MagiciansRedClass.STAND, 15, StandFollower.Anchor.FRONT, "punch")
        val line = Hitscan.line(player, context.param("range", 12.0), 0.4)
        context.services.vfx.particles.draw(Shapes.line(player.eyeLocation.add(player.eyeLocation.direction.multiply(0.6)), line.end, 0.4),
            Particle.FLAME, spread = 0.05, speed = 0.01)
        var crit = false
        line.targets.take(context.paramInt("pierce", 3)).forEach {
            if (it.fireTicks > 0) crit = true
            owner.burn(context, it, context.param("damage", 4.0), context.param("burn", 3.0))
        }
        player.world.playSound(player.location, Sound.ENTITY_BLAZE_SHOOT, 1f, 1.2f)
        if (crit && context.has("yes_i_am")) {
            context.services.messages.actionBar(player, "classes.magicians_red.shout.yes_i_am")
            return CastResult.Cooldown(context.ticks("yes-cooldown", 1.0))
        }
        return CastResult.Ok
    }
}
