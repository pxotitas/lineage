package lineage.px.classes.dinosaur

import lineage.px.classes.common.Strike
import lineage.px.core.ability.AbilitySlot

// A raking claw. It leaves the dinosaur infection behind.
class Claw(owner: DinosaurClass) : Strike("claw", AbilitySlot.PRIMARY_1, onHit = { context, target ->
    owner.infect(context.player, target, context.ticks("infection", 10.0))
    context.services.bleed.apply(context.player, target, context.param("bleed", 0.5), context.paramInt("bleed-hits", 3))
})
