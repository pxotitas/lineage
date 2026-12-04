package lineage.px.core.vfx

import org.bukkit.Location
import org.bukkit.util.Vector
import kotlin.math.PI
import kotlin.math.acos
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

object Shapes {
    private val GOLDEN = PI * (3 - sqrt(5.0))

    fun ring(center: Location, radius: Double, points: Int): List<Location> = List(points) { i ->
        val angle = 2 * PI * i / points
        center.clone().add(cos(angle) * radius, 0.0, sin(angle) * radius)
    }

    fun sphere(center: Location, radius: Double, points: Int): List<Location> = List(points) { i ->
        val y = 1 - 2 * (i + 0.5) / points
        val r = sqrt(1 - y * y)
        center.clone().add(cos(GOLDEN * i) * r * radius, y * radius, sin(GOLDEN * i) * r * radius)
    }

    fun line(from: Location, to: Location, step: Double): List<Location> {
        val delta = to.toVector().subtract(from.toVector())
        val count = (delta.length() / step).toInt().coerceAtLeast(1)
        return List(count + 1) { i -> from.clone().add(delta.clone().multiply(i.toDouble() / count)) }
    }

    fun helix(base: Location, radius: Double, height: Double, turns: Double, points: Int): List<Location> = List(points) { i ->
        val t = i.toDouble() / points
        val angle = 2 * PI * turns * t
        base.clone().add(cos(angle) * radius, height * t, sin(angle) * radius)
    }

    // A flat arc in front of `origin`, spanning `degrees` around `direction`.
    fun arc(origin: Location, direction: Vector, radius: Double, degrees: Double, points: Int): List<Location> {
        val flat = direction.clone().setY(0).let { if (it.lengthSquared() < 1.0E-4) Vector(0, 0, 1) else it.normalize() }
        val half = Math.toRadians(degrees / 2)
        return List(points) { i ->
            val angle = -half + 2 * half * i / (points - 1).coerceAtLeast(1)
            origin.clone().add(flat.clone().rotateAroundY(angle).multiply(radius))
        }
    }

    fun cone(origin: Location, direction: Vector, length: Double, degrees: Double, points: Int): List<Location> {
        val forward = direction.clone().normalize()
        val maxAngle = Math.toRadians(degrees / 2)
        return List(points) { i ->
            val t = (i + 1).toDouble() / points
            val spin = GOLDEN * i
            val tilt = acos(1 - t * (1 - cos(maxAngle)))
            val side = forward.clone().getCrossProduct(Vector(0, 1, 0)).let { if (it.lengthSquared() < 1.0E-4) Vector(1, 0, 0) else it.normalize() }
            val ray = forward.clone().rotateAroundAxis(side, tilt).rotateAroundAxis(forward, spin)
            origin.clone().add(ray.multiply(length * t))
        }
    }
}
