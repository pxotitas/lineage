package lineage.px.classes.king_crimson

import lineage.px.classes.common.Strike
import lineage.px.core.ability.AbilitySlot

// The punch that goes straight through: huge damage and the victim bleeds afterwards.
class DonutPunch : Strike("donut_punch", AbilitySlot.PRIMARY_3, KingCrimsonClass.STAND, onHit = { context, target ->
    context.services.bleed.apply(context.player, target, context.param("bleed", 1.0), context.paramInt("bleed-hits", 4))
})
