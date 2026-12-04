package lineage.px.core.vfx

import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.util.Vector

// Warnings drawn before something lands, then `onDone` fires. Fair play: big hits always show where they'll go.
class Telegraph(private val vfx: Vfx) {
    fun circle(center: Location, radius: Double, ticks: Int, color: Color, onDone: () -> Unit) {
        vfx.animate(ticks) { progress ->
            vfx.dust(Shapes.ring(center.clone().add(0.0, 0.1, 0.0), radius, (radius * 10).toInt().coerceAtLeast(12)), color, 1f)
            vfx.dust(Shapes.ring(center.clone().add(0.0, 0.1, 0.0), radius * progress, 12), color, 0.6f)
            if (progress >= 1.0) onDone()
        }
    }

    fun line(from: Location, direction: Vector, length: Double, ticks: Int, color: Color, onDone: () -> Unit) {
        val to = from.clone().add(direction.clone().normalize().multiply(length))
        vfx.animate(ticks) { progress ->
            vfx.dust(Shapes.line(from, to, 0.5), color, 0.6f)
            if (progress >= 1.0) onDone()
        }
    }

    fun cone(origin: Location, direction: Vector, length: Double, degrees: Double, ticks: Int, color: Color, onDone: () -> Unit) {
        vfx.animate(ticks) { progress ->
            vfx.dust(Shapes.arc(origin, direction, length, degrees, 16), color, 0.8f)
            vfx.dust(Shapes.arc(origin, direction, length * progress, degrees, 10), color, 0.5f)
            if (progress >= 1.0) onDone()
        }
    }
}
