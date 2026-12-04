package lineage.px.classes.star_platinum

import lineage.px.classes.common.Hitscan
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.model.StandFollower
import org.bukkit.Color
import org.bukkit.Sound

// Star Finger: two fingers stretch out like a spear and pierce everything on a short line.
class StarFinger : Ability("star_finger", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        context.services.stands.show(player, StarPlatinumClass.STAND, 15, StandFollower.Anchor.FRONT, "punch")
        val line = Hitscan.line(player, context.param("range", 6.0), 0.4)
        Hitscan.draw(context.services.vfx.particles, player, line.end, Color.fromRGB(120, 70, 200), 0.9f, 0.25)
        line.targets.take(context.paramInt("pierce", 2)).forEach {
            context.services.damage.deal(player, it, context.param("damage", 5.0))
            it.velocity = it.velocity.add(player.eyeLocation.direction.multiply(context.param("knockback", 0.6)))
        }
        player.world.playSound(player.location, Sound.ITEM_TRIDENT_HIT, 1f, 1.4f)
        return CastResult.Ok
    }
}
