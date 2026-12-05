package lineage.px.classes.common

import org.bukkit.Location
import org.bukkit.block.data.BlockData
import org.bukkit.entity.BlockDisplay
import org.bukkit.plugin.Plugin
import org.bukkit.util.Transformation
import org.joml.Quaternionf
import org.joml.Vector3f

// Temporary block-shaped props (thorns, totems, hives, mushrooms). They never touch real blocks and remove themselves.
object Props {
    fun block(plugin: Plugin, at: Location, data: BlockData, ticks: Int?, width: Float = 1f, height: Float = 1f): BlockDisplay {
        val display = at.world.spawn(at, BlockDisplay::class.java) {
            it.isPersistent = false
            it.block = data
            it.transformation = Transformation(Vector3f(-width / 2, 0f, -width / 2), Quaternionf(), Vector3f(width, height, width), Quaternionf())
        }
        if (ticks != null) plugin.server.scheduler.runTaskLater(plugin, Runnable { display.remove() }, ticks.toLong())
        return display
    }

    // The first standing spot at or below `from` (up to 12 blocks down), centred on the block.
    fun ground(from: Location): Location? {
        val at = from.clone()
        repeat(12) {
            if (!at.block.isPassable) return at.block.location.add(0.5, 1.0, 0.5)
            at.subtract(0.0, 1.0, 0.0)
        }
        return null
    }
}
