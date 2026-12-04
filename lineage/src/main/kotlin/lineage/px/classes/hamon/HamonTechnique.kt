package lineage.px.classes.hamon

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult

// Every Hamon technique needs breath (param `breath`) and air to breathe.
abstract class HamonTechnique(protected val owner: HamonClass, id: String, slot: AbilitySlot) : Ability(id, slot) {
    override fun check(context: CastContext): CastResult = when {
        context.player.isUnderWater -> CastResult.Fail("classes.hamon.underwater")
        owner.breath(context.player) < context.param("breath", 20.0) -> CastResult.Fail("classes.hamon.no-breath")
        else -> CastResult.Ok
    }

    override fun cast(context: CastContext): CastResult {
        if (!owner.spend(context)) return CastResult.Fail("classes.hamon.no-breath")
        return technique(context)
    }

    abstract fun technique(context: CastContext): CastResult
}
