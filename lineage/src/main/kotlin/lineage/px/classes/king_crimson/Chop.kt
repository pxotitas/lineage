package lineage.px.classes.king_crimson

import lineage.px.classes.common.Strike
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.status.StatusType

// King Crimson's chop: a heavy blow that leaves the target reeling.
class Chop : Strike("chop", AbilitySlot.PRIMARY_1, KingCrimsonClass.STAND, onHit = { context, target ->
    context.services.status.apply(target, StatusType.SLOW, context.ticks("slow-duration", 1.5), context.player, context.param("slow", 0.3))
})
