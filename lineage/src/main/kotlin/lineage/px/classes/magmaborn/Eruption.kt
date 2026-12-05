package lineage.px.classes.magmaborn

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.Sound

// A magma geyser bursts where she aims after the ground bubbles: damage, fire and a toss upward.
// Fissure fires three geysers in a line, one after another.
class Eruption(private val owner: MagmabornClass) : Ability("eruption", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val aimed = Props.ground(Zones.aimed(context, context.param("range", 16.0)).add(0.0, 0.5, 0.0)) ?: return CastResult.Fail("cast.no-target")
        if (!owner.has(player, "fissure")) {
            geyser(context, aimed)
            return CastResult.Ok
        }
        val start = player.location
        val step = aimed.toVector().subtract(start.toVector()).setY(0).multiply(1.0 / 3)
        val gap = context.paramInt("fissure-gap", 6).toLong()
        for (i in 1..3) {
            val spot = start.clone().add(step.clone().multiply(i))
            context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
                if (player.isOnline) Props.ground(spot.add(0.0, 1.5, 0.0))?.let { geyser(context, it) }
            }, gap * (i - 1))
        }
        return CastResult.Ok
    }

    private fun geyser(context: CastContext, at: Location) {
        val player = context.player
        val radius = context.param("radius", 2.5)
        at.world.playSound(at, Sound.BLOCK_LAVA_AMBIENT, 1f, 1.2f)
        context.services.vfx.particles.animate(context.ticks("windup", 0.6)) { _ ->
            at.world.spawnParticle(Particle.BUBBLE_POP, at.clone().add(0.0, 0.1, 0.0), 4, radius / 2, 0.0, radius / 2, 0.0)
        }
        context.services.vfx.telegraph.circle(at, radius, context.ticks("windup", 0.6), Color.fromRGB(255, 100, 20)) {
            if (!player.isOnline) return@circle
            Friends.foes(player, at, radius).forEach {
                context.services.damage.deal(player, it, context.param("damage", 6.0))
                it.fireTicks = maxOf(it.fireTicks, context.ticks("burn", 3.0))
                it.velocity = it.velocity.setY(context.param("lift", 0.9))
            }
            context.services.vfx.particles.animate(8) { progress ->
                at.world.spawnParticle(Particle.LAVA, at.clone().add(0.0, progress * 3, 0.0), 3, 0.3, 0.2, 0.3, 0.0)
                at.world.spawnParticle(Particle.FLAME, at.clone().add(0.0, progress * 3, 0.0), 6, 0.3, 0.3, 0.3, 0.02)
            }
            at.world.playSound(at, Sound.ENTITY_GENERIC_EXPLODE, 0.8f, 0.8f)
        }
    }
}
