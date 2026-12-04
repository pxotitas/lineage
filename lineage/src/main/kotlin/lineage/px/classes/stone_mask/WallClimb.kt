package lineage.px.classes.stone_mask

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Sound
import org.bukkit.block.BlockFace
import org.bukkit.entity.Player
import org.bukkit.util.Vector

// For a while, walls are floors: walking into one climbs it, sneaking holds on.
class WallClimb : Ability("wall_climb", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        context.services.vfx.particles.animate(context.ticks("duration", 8.0)) { _ ->
            if (!player.isOnline || player.isDead || !touchingWall(player)) return@animate
            player.fallDistance = 0f
            player.velocity = when {
                player.isSneaking -> Vector(player.velocity.x * 0.5, 0.0, player.velocity.z * 0.5)
                else -> player.velocity.setY(context.param("speed", 0.25))
            }
        }
        player.world.playSound(player.location, Sound.ENTITY_SPIDER_AMBIENT, 1f, 0.7f)
        return CastResult.Ok
    }

    private fun touchingWall(player: Player): Boolean {
        val base = player.location.block
        return listOf(BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST).any { face ->
            !base.getRelative(face).isPassable || !base.getRelative(BlockFace.UP).getRelative(face).isPassable
        }
    }
}
