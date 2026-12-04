package lineage.px.core.corpse

import org.bukkit.Material

// The nine parts of the Saint's Corpse. Each one is drawn with a vanilla item's model.
enum class CorpsePart(val key: String, val model: Material) {
    LEFT_ARM("left_arm", Material.BONE),
    EYES("eyes", Material.ENDER_EYE),
    HEART("heart", Material.HEART_OF_THE_SEA),
    SPINE("spine", Material.IRON_CHAIN),
    RIBCAGE("ribcage", Material.NAUTILUS_SHELL),
    RIGHT_ARM("right_arm", Material.BONE),
    LEGS("legs", Material.RABBIT_FOOT),
    EARS("ears", Material.RABBIT_HIDE),
    HEAD("head", Material.SKELETON_SKULL);

    companion object {
        fun byKey(key: String): CorpsePart? = entries.firstOrNull { it.key == key }
    }
}
