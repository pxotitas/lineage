package lineage.px.classes.stone_free

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.FluidCollisionMode
import org.bukkit.Location
import org.bukkit.Sound

// A string shot from her finger: it drags a target to Jolyne, or Jolyne to the block it sticks to.
class StringPull : Ability("string_pull", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val range = context.param("range", 14.0)
        val target = Targeting.look(player, range, 0.6)
        if (target != null) {
            draw(context, target.location.add(0.0, 1.0, 0.0))
            target.velocity = player.location.toVector().subtract(target.location.toVector()).multiply(context.param("pull", 0.18)).setY(0.4)
            context.services.damage.deal(player, target, context.param("damage", 2.0))
            return CastResult.Ok
        }
        val hit = player.world.rayTraceBlocks(player.eyeLocation, player.eyeLocation.direction, range, FluidCollisionMode.NEVER, true)
            ?: return CastResult.Fail("cast.no-target")
        val point = hit.hitPosition.toLocation(player.world)
        draw(context, point)
        player.velocity = point.toVector().subtract(player.location.toVector()).multiply(context.param("grapple", 0.2)).setY(0.6)
        player.world.playSound(player.location, Sound.ENTITY_FISHING_BOBBER_RETRIEVE, 1f, 1.2f)
        return CastResult.Ok
    }

    private fun draw(context: CastContext, to: Location) {
        context.services.vfx.particles.dust(Shapes.line(context.player.location.add(0.0, 1.2, 0.0), to, 0.4), Color.fromRGB(80, 140, 255), 0.5f)
    }
}
