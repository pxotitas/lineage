package lineage.px.classes.ringo

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult

// An instant shot from the hip. The revolver reloads one bullet at a time by itself.
class QuickDraw(private val owner: RingoClass) : Ability("quick_draw", AbilitySlot.PRIMARY_1) {
    override fun check(context: CastContext): CastResult =
        if (owner.ammo(context.player) <= 0) CastResult.Fail("classes.ringo.reloading") else CastResult.Ok

    override fun cast(context: CastContext): CastResult {
        Revolver.fire(owner, context, context.param("damage", 3.5), context.param("range", 30.0))
        return CastResult.Ok
    }
}
