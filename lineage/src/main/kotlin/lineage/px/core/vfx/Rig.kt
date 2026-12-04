package lineage.px.core.vfx

import org.bukkit.Location
import org.bukkit.entity.BlockDisplay
import org.bukkit.entity.Display
import org.bukkit.entity.ItemDisplay
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack
import org.bukkit.plugin.Plugin
import org.bukkit.util.Transformation
import org.joml.Quaternionf
import org.joml.Vector3f

// A spawned RigSpec: one display per part, all sharing a base location; facing is baked into each transformation.
class Rig(private val plugin: Plugin, private val spec: RigSpec, at: Location, private val hiddenFrom: Player?) {
    private val displays: List<Display>
    private var yaw = at.yaw
    private var pitch = at.pitch

    val valid: Boolean get() = displays.all { it.isValid }

    init {
        val base = at.clone().apply { yaw = 0f; pitch = 0f }
        displays = spec.parts.map { part ->
            val display: Display = if (part.block != null) {
                base.world.spawn(base, BlockDisplay::class.java) { it.block = part.block.createBlockData() }
            } else {
                base.world.spawn(base, ItemDisplay::class.java) { it.setItemStack(ItemStack(part.item ?: org.bukkit.Material.STONE)) }
            }
            display.isPersistent = false
            display.teleportDuration = 2
            display.interpolationDuration = 2
            if (part.hiddenFromAnchor) hiddenFrom?.hideEntity(plugin, display)
            display
        }
        apply(false)
    }

    fun place(at: Location, yaw: Float, pitch: Float = 0f) {
        displays.forEach { it.teleport(at.clone().apply { this.yaw = 0f; this.pitch = 0f }) }
        turn(yaw, true, pitch)
    }

    fun turn(yaw: Float, interpolate: Boolean, pitch: Float = this.pitch) {
        if (yaw == this.yaw && pitch == this.pitch) return
        this.yaw = yaw
        this.pitch = pitch
        apply(interpolate)
    }

    fun remove() = displays.forEach { it.remove() }

    private fun apply(interpolate: Boolean) {
        val facing = Quaternionf().rotateY(Math.toRadians(-yaw.toDouble()).toFloat()).rotateX(Math.toRadians(pitch.toDouble()).toFloat())
        spec.parts.zip(displays).forEach { (part, display) ->
            val local = Quaternionf().rotateXYZ(
                Math.toRadians(part.rotation.x.toDouble()).toFloat(),
                Math.toRadians(part.rotation.y.toDouble()).toFloat(),
                Math.toRadians(part.rotation.z.toDouble()).toFloat(),
            )
            val rotation = Quaternionf(facing).mul(local)
            // Block displays grow from a corner; shift by half the scaled size so the part is centred on its offset.
            val centre = if (display is BlockDisplay) Vector3f(part.scale).mul(-0.5f).rotate(rotation) else Vector3f()
            val translation = Vector3f(part.offset).rotate(facing).add(centre)
            if (interpolate) display.interpolationDelay = 0
            display.transformation = Transformation(translation, rotation, Vector3f(part.scale), Quaternionf())
        }
    }
}
