package lineage.px.classes.gold_experience

import lineage.px.classes.common.Barrage
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.status.StatusType
import org.bukkit.entity.LivingEntity

// Giorno's rush. Life Overdrive (keystone): every hit also overloads the target, once per rush.
class MudaMuda(stand: String, private val overload: () -> Ability?) : Barrage("muda_muda", stand, "classes.gold_experience.shout.muda", AbilitySlot.PRIMARY_1) {
    override fun onHit(context: CastContext, target: LivingEntity) {
        if (!context.has("overdrive") || context.services.status.has(target, StatusType.SLOW)) return
        val ability = overload() ?: return
        LifeOverload.overload(context.with(ability), target)
    }
}
