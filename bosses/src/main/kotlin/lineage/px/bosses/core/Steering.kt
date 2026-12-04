package lineage.px.bosses.core

import org.bukkit.Location
import org.bukkit.entity.LivingEntity
import org.bukkit.util.Vector

// Mannequins have no AI: walk them toward a spot by hand, hopping up single blocks.
object Steering {
    fun face(body: LivingEntity, at: Location) {
        val direction = at.toVector().subtract(body.eyeLocation.toVector())
        if (direction.lengthSquared() < 1.0E-4) return
        val look = body.location.setDirection(direction)
        body.setRotation(look.yaw, look.pitch)
    }

    fun walk(body: LivingEntity, to: Location, speed: Double, stopAt: Double) {
        val from = body.location
        val flat = to.toVector().subtract(from.toVector()).setY(0)
        if (flat.lengthSquared() <= stopAt * stopAt) {
            body.velocity = body.velocity.setX(0).setZ(0)
            return
        }
        val direction = flat.normalize()
        val velocity = direction.clone().multiply(speed).setY(body.velocity.y)
        if (body.isOnGround && blocked(from, direction)) velocity.y = 0.45
        body.velocity = velocity
    }

    private fun blocked(from: Location, direction: Vector): Boolean {
        val ahead = from.clone().add(direction.clone().multiply(0.8))
        return ahead.block.isSolid && !ahead.clone().add(0.0, 1.0, 0.0).block.isSolid && !ahead.clone().add(0.0, 2.0, 0.0).block.isSolid
    }

    // A safe spot to stand near `at`: the first open space on top of the ground.
    fun ground(at: Location): Location {
        val world = at.world
        val top = world.getHighestBlockAt(at.blockX, at.blockZ)
        val y = if (top.y + 1 > at.y + 6 || top.y + 1 < at.y - 12) at.y else top.y + 1.0
        return Location(world, at.blockX + 0.5, y, at.blockZ + 0.5, at.yaw, at.pitch)
    }
}
