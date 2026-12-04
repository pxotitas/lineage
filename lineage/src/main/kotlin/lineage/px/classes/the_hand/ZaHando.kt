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

// "ZA HANDO!" A long erased line: everything on it is dragged to Okuyasu and takes one enormous swipe.
class ZaHando(private val owner: TheHandClass) : Ability("za_hando", AbilitySlot.ULTIMATE) {
    override fun check(context: CastContext): CastResult =
        if (owner.handFree(context.player)) CastResult.Ok else CastResult.Fail("classes.the_hand.hand-busy")

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val range = context.param("range", 15.0)
        context.services.messages.actionBar(player, "classes.the_hand.shout.za-hando")
        context.services.stands.show(player, TheHandClass.STAND, 40, StandFollower.Anchor.FRONT, "time_stop")
        context.services.vfx.telegraph.line(player.eyeLocation, player.eyeLocation.direction, range, context.paramInt("windup-ticks", 16), Color.fromRGB(60, 80, 200)) {
            if (!player.isOnline || player.isDead) return@line
            val front = player.location.add(player.location.direction.setY(0).normalize().multiply(1.5))
            Hitscan.line(player, range, 1.0, throughWalls = true).targets.filterNot { Spatial.immune(it) }.forEach {
                if (front.block.isPassable) it.teleport(front.clone().setDirection(player.location.toVector().subtract(front.toVector())))
                owner.erase(context, it, context.param("damage", 14.0))
            }
            player.world.playSound(player.location, Sound.ENTITY_WARDEN_SONIC_BOOM, 1f, 0.6f)
        }
        return CastResult.Ok
    }
}
