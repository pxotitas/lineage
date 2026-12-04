package lineage.px.classes.echoes

import lineage.px.classes.common.Strike
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.status.StatusType
import org.bukkit.Material
import org.bukkit.Particle

// "3 FREEZE!" Act 3's punch makes the target so heavy they sink to the ground and crawl.
class ThreeFreeze : Strike("three_freeze", AbilitySlot.PRIMARY_2, EchoesClass.STAND, onHit = { context, target ->
    val ticks = context.ticks("duration", 2.5)
    context.services.status.apply(target, StatusType.HEAVY, ticks, context.player)
    context.services.status.apply(target, StatusType.SLOW, ticks, context.player, context.param("slow", 0.6))
    target.world.spawnParticle(Particle.BLOCK_CRUMBLE, target.location, 20, 0.4, 0.05, 0.4, 0.0, Material.STONE.createBlockData())
    context.services.messages.actionBar(context.player, "classes.echoes.shout.freeze")
})
