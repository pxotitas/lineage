package lineage.px.core.vfx

import org.bukkit.Location
import org.bukkit.block.data.BlockData
import org.bukkit.entity.BlockDisplay
import org.bukkit.entity.Display
import org.bukkit.entity.ItemDisplay
import org.bukkit.inventory.ItemStack
import org.bukkit.plugin.Plugin
import org.bukkit.util.Transformation
import org.joml.AxisAngle4f
import org.joml.Vector3f
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

// Short-lived block and item displays: debris, shockwaves, props.
class DisplayFx(private val plugin: Plugin) {
    fun block(at: Location, data: BlockData, scale: Float, ttlTicks: Long, configure: (BlockDisplay) -> Unit = {}): BlockDisplay =
        at.world.spawn(at, BlockDisplay::class.java) {
            it.block = data
            prepare(it, scale, centred = true)
            configure(it)
        }.also { expire(it, ttlTicks) }

    fun item(at: Location, item: ItemStack, scale: Float, ttlTicks: Long, configure: (ItemDisplay) -> Unit = {}): ItemDisplay =
        at.world.spawn(at, ItemDisplay::class.java) {
            it.setItemStack(item)
            prepare(it, scale, centred = false)
            configure(it)
        }.also { expire(it, ttlTicks) }

    // Interpolates the display's scale over `ticks`.
    fun scaleTo(display: Display, scale: Float, ticks: Int, delayTicks: Long = 2L) {
        plugin.server.scheduler.runTaskLater(plugin, Runnable {
            if (!display.isValid) return@Runnable
            val current = display.transformation
            val offset = if (display is BlockDisplay) Vector3f(-scale / 2, 0f, -scale / 2) else current.translation
            display.interpolationDelay = 0
            display.interpolationDuration = ticks
            display.transformation = Transformation(offset, current.leftRotation, Vector3f(scale), current.rightRotation)
        }, delayTicks)
    }

    // A ring of blocks bursting out of the ground.
    fun shockwave(center: Location, data: BlockData, radius: Float, ticks: Int) {
        val count = (radius * 6).toInt().coerceIn(8, 40)
        repeat(count) { i ->
            val angle = 2 * PI * i / count
            val at = center.clone().add(cos(angle) * radius, -0.3, sin(angle) * radius)
            val display = block(at, data, 0.6f, ticks.toLong() + 4)
            scaleTo(display, 0.05f, ticks)
        }
    }

    private fun prepare(display: Display, scale: Float, centred: Boolean) {
        display.isPersistent = false
        display.teleportDuration = 1
        val offset = if (centred) Vector3f(-scale / 2, 0f, -scale / 2) else Vector3f()
        display.transformation = Transformation(offset, AxisAngle4f(), Vector3f(scale), AxisAngle4f())
    }

    private fun expire(display: Display, ttlTicks: Long) {
        plugin.server.scheduler.runTaskLater(plugin, Runnable { display.remove() }, ttlTicks)
    }
}
