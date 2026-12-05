package lineage.px.classes.ranger

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.util.Vector
import kotlin.math.ceil
import kotlin.math.min

// An arrow with a rope. Into a block it reels the ranger in; into an enemy it hurts, slows and drags them closer.
class GrappleArrow(private val owner: RangerClass) : Ability("grapple_arrow", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val speed = context.param("speed", 2.5)
        val direction = player.eyeLocation.direction
        val shot = context.services.shots.fire(player, player.eyeLocation.add(direction.clone().multiply(0.5)), direction.multiply(speed),
            Material.ARROW, ceil(context.param("range", 20.0) / speed).toInt(), 0.3, 0.6f) { target ->
            context.services.damage.deal(player, target, context.param("damage", 4.0), DamageKind.PROJECTILE)
            val pull = player.location.toVector().subtract(target.location.toVector()).setY(0)
            if (pull.lengthSquared() > 0.01) target.velocity = pull.normalize().multiply(context.param("pull", 3.0) * 0.3).setY(0.3)
            context.services.status.apply(target, StatusType.SLOW, context.ticks("slow-duration", 1.5), player, context.param("slow", 0.3))
            player.world.playSound(target.location, Sound.ENTITY_FISHING_BOBBER_RETRIEVE, 1f, 0.8f)
        }
        shot.trail = { at -> rope(context, at) }
        shot.onEnd = { at, normal -> if (normal != null) reel(context, at) }
        player.world.playSound(player.location, Sound.ENTITY_ARROW_SHOOT, 1f, 0.8f)
        return CastResult.Ok
    }

    private fun rope(context: CastContext, at: Location) {
        val from = context.player.location.add(0.0, 1.2, 0.0)
        if (from.world == at.world) context.services.vfx.particles.dust(Shapes.line(from, at, 0.6), Color.fromRGB(205, 190, 160), 0.4f)
    }

    private fun reel(context: CastContext, at: Location) {
        val player = context.player
        if (!player.isOnline || at.world != player.world) return
        val to = at.toVector().subtract(player.location.toVector())
        val distance = to.length()
        if (distance < 1.0) return
        player.velocity = to.normalize().multiply(min(2.2, 0.5 + distance * 0.09)).add(Vector(0.0, 0.35, 0.0))
        owner.protectFall(player, 60)
        rope(context, at)
        player.world.playSound(player.location, Sound.ENTITY_FISHING_BOBBER_RETRIEVE, 1f, 1.2f)
    }
}
