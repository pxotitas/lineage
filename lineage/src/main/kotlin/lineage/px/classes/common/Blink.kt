package lineage.px.classes.common

import org.bukkit.FluidCollisionMode
import org.bukkit.Location
import org.bukkit.block.BlockFace
import org.bukkit.entity.Player

// A safe spot straight ahead (stops before walls, needs room to stand). Used by dashes and space skips.
object Blink {
    fun ahead(player: Player, range: Double): Location? {
        val from = player.location
        val direction = from.direction.setY(0).let { if (it.lengthSquared() < 1.0E-4) return null else it.normalize() }
        val wall = player.world.rayTraceBlocks(player.eyeLocation, direction, range, FluidCollisionMode.NEVER, true)
        var distance = (wall?.hitPosition?.distance(player.eyeLocation.toVector())?.minus(0.8) ?: range).coerceAtLeast(0.0)
        while (distance > 0.5) {
            val probe = from.clone().add(direction.clone().multiply(distance))
            for (dy in listOf(0, 1, -1)) {
                val spot = probe.clone().add(0.0, dy.toDouble(), 0.0)
                if (spot.block.isPassable && spot.block.getRelative(BlockFace.UP).isPassable) return spot.apply { yaw = from.yaw; pitch = from.pitch }
            }
            distance -= 0.5
        }
        return null
    }
}
