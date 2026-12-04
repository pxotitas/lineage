package lineage.px.bosses.core

import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player
import org.bukkit.util.Vector
import kotlin.math.cos
import kotlin.math.sin

// Particle shapes and area checks the bosses share.
object Fx {
    fun dust(points: List<Location>, color: Color, size: Float = 1f) {
        val options = Particle.DustOptions(color, size)
        points.forEach { it.world.spawnParticle(Particle.DUST, it, 1, 0.0, 0.0, 0.0, 0.0, options) }
    }

    fun ring(center: Location, radius: Double, points: Int = (radius * 10).toInt().coerceAtLeast(12)): List<Location> = List(points) { i ->
        val angle = Math.PI * 2 * i / points
        center.clone().add(cos(angle) * radius, 0.0, sin(angle) * radius)
    }

    fun line(from: Location, to: Location, step: Double = 0.4): List<Location> {
        val direction = to.toVector().subtract(from.toVector())
        val length = direction.length()
        if (length < 1.0E-4) return listOf(from)
        direction.normalize()
        return List((length / step).toInt() + 1) { from.clone().add(direction.clone().multiply(it * step)) }
    }

    fun blast(at: Location, radius: Double) {
        at.world.spawnParticle(Particle.EXPLOSION, at, (radius * 2).toInt().coerceAtLeast(1), radius / 2, 0.4, radius / 2, 0.0)
        at.world.playSound(at, Sound.ENTITY_GENERIC_EXPLODE, 1.2f, 1f)
    }

    fun inCone(player: Player, origin: Location, direction: Vector, length: Double, degrees: Double): Boolean {
        val to = player.location.toVector().subtract(origin.toVector()).setY(0)
        if (to.length() > length) return false
        if (to.lengthSquared() < 0.5) return true
        return Math.toDegrees(to.angle(direction.clone().setY(0)).toDouble()) <= degrees / 2
    }

    fun onLine(player: Player, from: Location, direction: Vector, length: Double, width: Double): Boolean {
        val d = direction.clone().setY(0).normalize()
        val to = player.location.toVector().subtract(from.toVector()).setY(0)
        val along = to.dot(d)
        if (along < 0 || along > length) return false
        return to.subtract(d.multiply(along)).length() <= width
    }

    fun behind(target: Player, distance: Double): Location {
        val back = target.location.direction.setY(0).normalize().multiply(-distance)
        return target.location.add(back).setDirection(target.location.direction)
    }
}
