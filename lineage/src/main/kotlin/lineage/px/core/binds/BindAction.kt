package lineage.px.core.binds

import lineage.px.core.ability.AbilitySlot

enum class BindAction(val slot: AbilitySlot?, val defaultTrigger: Trigger) {
    PRIMARY_1(AbilitySlot.PRIMARY_1, Trigger.HOTBAR_1),
    PRIMARY_2(AbilitySlot.PRIMARY_2, Trigger.HOTBAR_2),
    PRIMARY_3(AbilitySlot.PRIMARY_3, Trigger.HOTBAR_3),
    UTILITY(AbilitySlot.UTILITY, Trigger.HOTBAR_4),
    ULTIMATE(AbilitySlot.ULTIMATE, Trigger.HOTBAR_5),
    FORM(AbilitySlot.FORM, Trigger.HOTBAR_6),
    COMBAT_MODE(null, Trigger.SNEAK_SWAP_HANDS),
}
