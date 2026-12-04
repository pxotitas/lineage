package lineage.px.classes.magicians_red

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Particle
import org.bukkit.Sound

// Red Bind: ropes of fire tie the target in place while they burn.
class RedBind(private val owner: MagiciansRedClass) : Ability("red_bind", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 8.0), 0.8) ?: return CastResult.Fail("cast.no-target")
        val ticks = context.ticks("root", 2.0)
        context.services.status.apply(target, StatusType.ROOT, ticks, player)
        owner.burn(context, target, context.param("damage", 2.0), context.param("burn", 3.0))
        context.services.vfx.particles.animate(ticks) { progress ->
            if (!target.isValid) return@animate
            val ring = Shapes.helix(target.location.add(0.0, 0.1, 0.0), 0.7, target.height, 2.0, 14)
            context.services.vfx.particles.draw(ring.drop((progress * 3).toInt()), Particle.FLAME)
        }
        player.world.playSound(target.location, Sound.ENTITY_BLAZE_AMBIENT, 1f, 0.7f)
        return CastResult.Ok
    }
}
