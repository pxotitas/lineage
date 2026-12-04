package lineage.px.core.vfx

import org.bukkit.Material
import org.joml.Vector3f

// A little model made of vanilla blocks and items. Offsets are in blocks from the anchor, before facing is applied.
// Parts are centred on their offset; `rotation` is in degrees (x, y, z).
class RigSpec(val parts: List<Part>) {
    class Part(
        val block: Material? = null,
        val item: Material? = null,
        val offset: Vector3f,
        val scale: Vector3f,
        val rotation: Vector3f = Vector3f(),
        val hiddenFromAnchor: Boolean = false,
    )

    companion object {
        fun block(material: Material, offset: Vector3f, scale: Vector3f, rotation: Vector3f = Vector3f(), hidden: Boolean = false) =
            Part(block = material, offset = offset, scale = scale, rotation = rotation, hiddenFromAnchor = hidden)

        fun item(material: Material, offset: Vector3f, scale: Vector3f, rotation: Vector3f = Vector3f(), hidden: Boolean = false) =
            Part(item = material, offset = offset, scale = scale, rotation = rotation, hiddenFromAnchor = hidden)
    }
}
