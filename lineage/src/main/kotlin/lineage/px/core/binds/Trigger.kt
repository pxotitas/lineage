package lineage.px.core.binds

// Inputs a player can bind. Hotbar keys only count while combat mode is on.
enum class Trigger(val combatOnly: Boolean) {
    SWAP_HANDS(false),
    SNEAK_SWAP_HANDS(false),
    DROP(true),
    SNEAK_DROP(true),
    HOTBAR_1(true),
    HOTBAR_2(true),
    HOTBAR_3(true),
    HOTBAR_4(true),
    HOTBAR_5(true),
    HOTBAR_6(true),
    NONE(false);

    companion object {
        fun hotbar(slot: Int): Trigger? = entries.firstOrNull { it.name == "HOTBAR_${slot + 1}" }
    }
}
