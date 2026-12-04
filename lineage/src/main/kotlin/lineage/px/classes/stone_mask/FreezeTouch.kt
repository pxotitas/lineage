package lineage.px.classes.stone_mask

import lineage.px.classes.common.Strike
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.status.StatusType
import org.bukkit.Material
import org.bukkit.Particle

// Vaporising Freeze: the vampire draws the heat out of whatever it grabs. The target nearly stops and frosts over.
class FreezeTouch : Strike("freeze_touch", AbilitySlot.PRIMARY_2, onHit = { context, target ->
    val ticks = context.ticks("duration", 2.5)
    context.services.status.apply(target, StatusType.SLOW, ticks, context.player, context.param("slow", 0.7))
    target.freezeTicks = maxOf(target.freezeTicks, target.maxFreezeTicks + ticks)
    context.services.vfx.displays.block(target.location, Material.PACKED_ICE.createBlockData(), 0.9f, ticks.toLong())
    target.world.spawnParticle(Particle.SNOWFLAKE, target.location.add(0.0, 1.0, 0.0), 20, 0.3, 0.5, 0.3, 0.02)
})
