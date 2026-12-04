package lineage.px.classes.stone_mask

import lineage.px.core.vfx.RigSpec
import org.bukkit.Material
import org.joml.Vector3f

// The Stone Mask over the face: polished andesite, black slits for eyes and mouth, bone spikes. Hidden from its wearer.
object StoneMaskRig {
    val SPEC = RigSpec(listOf(
        RigSpec.block(Material.POLISHED_ANDESITE, Vector3f(0f, 0f, 0.27f), Vector3f(0.5f, 0.55f, 0.05f), hidden = true),
        RigSpec.block(Material.BLACK_CONCRETE, Vector3f(-0.11f, 0.06f, 0.3f), Vector3f(0.12f, 0.04f, 0.02f), hidden = true),
        RigSpec.block(Material.BLACK_CONCRETE, Vector3f(0.11f, 0.06f, 0.3f), Vector3f(0.12f, 0.04f, 0.02f), hidden = true),
        RigSpec.block(Material.BLACK_CONCRETE, Vector3f(0f, -0.14f, 0.3f), Vector3f(0.18f, 0.03f, 0.02f), hidden = true),
        RigSpec.block(Material.BONE_BLOCK, Vector3f(-0.2f, 0.3f, 0.22f), Vector3f(0.05f, 0.14f, 0.05f), Vector3f(0f, 0f, 25f), hidden = true),
        RigSpec.block(Material.BONE_BLOCK, Vector3f(0f, 0.33f, 0.22f), Vector3f(0.05f, 0.16f, 0.05f), hidden = true),
        RigSpec.block(Material.BONE_BLOCK, Vector3f(0.2f, 0.3f, 0.22f), Vector3f(0.05f, 0.14f, 0.05f), Vector3f(0f, 0f, -25f), hidden = true),
    ))
}
