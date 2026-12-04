package lineage.px.classes.echoes

import lineage.px.classes.common.Strike
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.status.StatusType
import org.bukkit.Material

// Act 3 drives the weight straight down: the target is slammed into the ground and pinned there.
class Sink : Strike("sink", AbilitySlot.PRIMARY_3, EchoesClass.STAND, onHit = { context, target ->
    target.velocity = target.velocity.setY(-1.5)
    context.services.status.apply(target, StatusType.ROOT, context.ticks("root", 1.5), context.player)
    context.services.vfx.displays.shockwave(target.location, Material.STONE.createBlockData(), 1.8f, 10)
})
