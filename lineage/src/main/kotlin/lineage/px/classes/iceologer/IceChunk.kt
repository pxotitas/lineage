package lineage.px.classes.iceologer

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting

// Drops a giant block of ice on the target she is looking at.
class IceChunk : Ability("ice_chunk", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val target = Targeting.look(context.player, context.param("range", 20.0)) ?: return CastResult.Fail("cast.no-target")
        Chunks.drop(context, target)
        return CastResult.Ok
    }
}
