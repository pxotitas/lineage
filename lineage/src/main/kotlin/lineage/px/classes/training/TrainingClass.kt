package lineage.px.classes.training

import lineage.px.classes.common.Strike
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.lineage.LineageClass
import org.bukkit.Material

// The starting lineage: a jab and a roll, just enough to learn the binds before picking a real one.
class TrainingClass : LineageClass("training") {
    override val icon: Material = Material.WOODEN_SWORD

    override val abilities: List<Ability> = listOf(Strike("jab", AbilitySlot.PRIMARY_1), Roll())
}
