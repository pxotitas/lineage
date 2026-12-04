package lineage.px.classes.the_hand

import lineage.px.classes.common.Hitscan
import lineage.px.classes.common.Spatial
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.model.StandFollower
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity

// The space between Okuyasu and the target is erased; they snap right in front of him.
// GAOON (keystone): everyone on the line comes.
class ErasePull(private val owner: TheHandClass) : Ability("erase_pull", AbilitySlot.PRIMARY_2) {
    override fun check(context: CastContext): CastResult =
        if (owner.handFree(context.player)) CastResult.Ok else CastResult.Fail("classes.the_hand.hand-busy")

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val range = context.param("range", 12.0)
        if (Hitscan.line(player, range, 0.5).targets.isEmpty()) return CastResult.Fail("cast.no-target")
        context.services.vfx.telegraph.line(player.eyeLocation, player.eyeLocation.direction, range, context.paramInt("windup-ticks", 6), Color.fromRGB(60, 80, 200)) {
            if (!player.isOnline || player.isDead) return@line
            val line = Hitscan.line(player, range, 0.5)
            val pulled = if (context.has("gaoon")) line.targets else line.targets.take(1)
            pulled.forEach { pull(context, it) }
            context.services.stands.show(player, TheHandClass.STAND, 15, StandFollower.Anchor.FRONT, "punch")
            player.world.playSound(player.location, Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 0.5f)
        }
        return CastResult.Ok
    }

    private fun pull(context: CastContext, target: LivingEntity) {
        if (Spatial.immune(target)) return
        val player = context.player
        val front = player.location.add(player.location.direction.setY(0).normalize().multiply(1.5))
        if (!front.block.isPassable) return
        target.teleport(front.setDirection(player.location.toVector().subtract(front.toVector())))
        context.services.damage.deal(player, target, context.param("damage", 2.0))
    }
}
