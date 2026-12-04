package lineage.px.classes.crazy_diamond

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.model.StandFollower
import lineage.px.core.status.StatusType
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity

// A punched-off shard: when it sticks in someone, Crazy Diamond "fixes" it back to where it came from, target and all.
// Back Home (keystone): the shard returns to Josuke instead.
class Fragment : Ability("fragment", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val origin = player.location
        context.services.stands.show(player, CrazyDiamondClass.STAND, 15, StandFollower.Anchor.FRONT, "punch")
        val count = context.paramInt("count", 1)
        repeat(count) { i ->
            val direction = player.eyeLocation.direction.rotateAroundY((i - (count - 1) / 2.0) * 0.1)
            context.services.shots.fire(player, player.eyeLocation.add(direction.clone().multiply(0.6)), direction.multiply(context.param("speed", 1.5)),
                Material.PRISMARINE_SHARD, (context.param("flight", 1.0) * 20).toInt(), 0.35, 0.4f) { target ->
                context.services.damage.deal(player, target, context.param("damage", 4.0), DamageKind.PROJECTILE)
                pull(context, target, if (context.has("back_home")) player.location else origin)
            }
        }
        player.world.playSound(player.location, Sound.BLOCK_GLASS_BREAK, 1f, 1.4f)
        return CastResult.Ok
    }

    private fun pull(context: CastContext, target: LivingEntity, to: Location) {
        val ticks = context.ticks("pull", 1.2)
        context.services.status.apply(target, StatusType.GRAB, ticks, context.player)
        context.services.vfx.particles.animate(ticks) { _ ->
            if (!target.isValid || target.world != to.world) return@animate
            val delta = to.toVector().subtract(target.location.toVector())
            if (delta.lengthSquared() < 1.0) return@animate
            target.velocity = delta.normalize().multiply(context.param("pull-speed", 0.9))
        }
    }
}
