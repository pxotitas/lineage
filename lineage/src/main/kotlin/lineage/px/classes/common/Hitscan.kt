package lineage.px.classes.common

import lineage.px.core.vfx.Shapes
import lineage.px.core.vfx.Vfx
import org.bukkit.Color
import org.bukkit.FluidCollisionMode
import org.bukkit.Location
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player

// Instant lines from the eyes: beams, bullets, jets. Returns who the line crosses, closest first, and where it stops.
object Hitscan {
    class Result(val targets: List<LivingEntity>, val end: Location)

    fun line(player: Player, range: Double, width: Double = 0.3, throughWalls: Boolean = false): Result {
        val eye = player.eyeLocation
        val direction = eye.direction
        val length = if (throughWalls) range else
            player.world.rayTraceBlocks(eye, direction, range, FluidCollisionMode.NEVER, true)?.hitPosition?.distance(eye.toVector()) ?: range
        val middle = eye.clone().add(direction.clone().multiply(length / 2))
        val targets = player.world.getNearbyEntities(middle, length / 2 + 1, length / 2 + 1, length / 2 + 1)
            .filterIsInstance<LivingEntity>()
            .filter { it != player && it != player.vehicle && !it.isDead }
            .mapNotNull { target -> target.boundingBox.expand(width).rayTrace(eye.toVector(), direction, length)?.let { target to it.hitPosition.distance(eye.toVector()) } }
            .sortedBy { it.second }
            .map { it.first }
        return Result(targets, eye.clone().add(direction.clone().multiply(length)))
    }

    fun draw(vfx: Vfx, player: Player, end: Location, color: Color, size: Float = 0.8f, step: Double = 0.4) {
        val from = player.eyeLocation.add(player.eyeLocation.direction.multiply(0.5))
        vfx.dust(Shapes.line(from, end, step), color, size)
    }
}
