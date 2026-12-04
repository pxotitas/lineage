package lineage.px.classes.purple_haze

import lineage.px.classes.common.Strike
import lineage.px.core.ability.AbilitySlot

// Fugo's fork: a quick stab that leaves virus charges.
class Fork(owner: PurpleHazeClass) : Strike("fork", AbilitySlot.PRIMARY_1, onHit = { context, target ->
    owner.infect(context, target, context.paramInt("charges", 1))
})
