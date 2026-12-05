package lineage.px.classes.stormcaller

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Hitscan
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound

// A straight lance of lightning from her hand that hits everyone in the line. It never falls from the sky.
// With Chain it also jumps to two enemies near each one it hits.
class LightningLance(private val owner: StormcallerClass) : Ability("lightning_lance", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val windup = context.paramInt("windup-ticks", 5)
        context.services.vfx.particles.animate(windup) { _ ->
            player.world.spawnParticle(Particle.ELECTRIC_SPARK, player.eyeLocation.add(player.eyeLocation.direction.multiply(0.6)).subtract(0.0, 0.3, 0.0), 3, 0.1, 0.1, 0.1, 0.02)
        }
        player.world.playSound(player.location, Sound.BLOCK_BEACON_ACTIVATE, 0.6f, 2f)
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!player.isOnline || player.isDead) return@Runnable
            fire(context)
        }, windup.toLong())
        owner.charge(player)
        return CastResult.Ok
    }

    private fun fire(context: CastContext) {
        val player = context.player
        val result = Hitscan.line(player, context.param("range", 16.0), context.param("width", 0.5))
        owner.spark(player.eyeLocation.add(player.eyeLocation.direction.multiply(0.6)), result.end)
        result.end.world.spawnParticle(Particle.END_ROD, result.end, 6, 0.1, 0.1, 0.1, 0.05)
        val struck = result.targets.map { it.uniqueId }.toMutableSet()
        result.targets.forEach { target ->
            context.services.damage.deal(player, target, context.param("damage", 6.0))
            if (!context.has("chain")) return@forEach
            Friends.foes(player, target.location, context.param("chain-range", 5.0)).filter { it.uniqueId !in struck }
                .sortedBy { it.location.distanceSquared(target.location) }.take(context.paramInt("chain-targets", 2)).forEach {
                    struck += it.uniqueId
                    owner.spark(target.location.add(0.0, 1.0, 0.0), it.location.add(0.0, 1.0, 0.0))
                    context.services.damage.deal(player, it, context.param("chain-damage", 3.0))
                }
        }
        player.world.playSound(player.location, Sound.ENTITY_LIGHTNING_BOLT_IMPACT, 0.9f, 1.8f)
    }
}
