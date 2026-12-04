package lineage.px.classes.killer_queen

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import org.bukkit.Sound

// Killer Queen touches something and it becomes the First Bomb: the creature looked at, or else the block.
class FirstBomb(private val owner: KillerQueenClass) : Ability("first_bomb", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val reach = context.param("reach", 4.0)
        context.services.stands.show(player, KillerQueenClass.STAND, 15, StandFollower.Anchor.FRONT, "punch")
        val target = Targeting.look(player, reach, 0.6)
        val bomb = if (target != null) {
            KillerQueenClass.Bomb(target.uniqueId, null)
        } else {
            val block = player.rayTraceBlocks(reach)?.hitPosition?.toLocation(player.world) ?: return CastResult.Fail("cast.no-target")
            KillerQueenClass.Bomb(null, block)
        }
        owner.bombs[player.uniqueId] = bomb
        player.playSound(player.location, Sound.BLOCK_NOTE_BLOCK_HAT, 1f, 1.8f)
        context.services.messages.actionBar(player, "classes.killer_queen.shout.touched")
        return CastResult.Ok
    }
}
