package lineage.px.classes.king_crimson

import lineage.px.core.vfx.RigSpec
import org.bukkit.Material
import org.joml.Vector3f

// Epitaph's little face on Doppio's forehead, made of concrete and wool slivers. Doppio himself doesn't see it.
object EpitaphFaceRig {
    val SPEC = RigSpec(listOf(
        RigSpec.block(Material.PINK_CONCRETE, Vector3f(0f, 0.2f, 0.27f), Vector3f(0.22f, 0.16f, 0.03f), hidden = true),
        RigSpec.block(Material.WHITE_CONCRETE, Vector3f(-0.05f, 0.23f, 0.29f), Vector3f(0.05f, 0.04f, 0.01f), hidden = true),
        RigSpec.block(Material.WHITE_CONCRETE, Vector3f(0.05f, 0.23f, 0.29f), Vector3f(0.05f, 0.04f, 0.01f), hidden = true),
        RigSpec.block(Material.BLACK_CONCRETE, Vector3f(-0.05f, 0.23f, 0.30f), Vector3f(0.02f, 0.03f, 0.01f), hidden = true),
        RigSpec.block(Material.BLACK_CONCRETE, Vector3f(0.05f, 0.23f, 0.30f), Vector3f(0.02f, 0.03f, 0.01f), hidden = true),
        RigSpec.block(Material.MAGENTA_CONCRETE, Vector3f(0f, 0.15f, 0.29f), Vector3f(0.08f, 0.015f, 0.01f), hidden = true),
    ))
}
