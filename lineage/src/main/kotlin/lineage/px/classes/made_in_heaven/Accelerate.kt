package lineage.px.classes.made_in_heaven

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import lineage.px.core.status.StatusType
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.attribute.Attribute

// Time speeds up for Pucci only: his own sky races (player time, never the world's), his cooldowns run faster
// and everyone nearby is left behind, slowed. New Universe (keystone): at the end every other cooldown resets and he heals fully.
class Accelerate(private val owner: MadeInHeavenClass) : Ability("accelerate", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 10.0)
        val radius = context.param("radius", 16.0)
        val slow = context.param("slow", 0.45)
        val sky = context.param("sky", 300.0).toLong()
        owner.accelerate(player, ticks)
        context.services.stands.show(player, MadeInHeavenClass.STAND, ticks, StandFollower.Anchor.SHOULDER, "summon")
        context.services.messages.actionBar(player, "classes.made_in_heaven.shout.accelerate")
        player.world.playSound(player.location, Sound.BLOCK_BEACON_POWER_SELECT, 1.2f, 1.8f)
        var time = player.world.time
        var age = 0
        context.services.vfx.particles.animate(ticks) { _ ->
            if (!player.isOnline || player.isDead) return@animate
            time += sky
            player.setPlayerTime(time, false)
            if (age++ % 10 != 0) return@animate
            Targeting.radius(player.location, radius, player).forEach { context.services.status.apply(it, StatusType.SLOW, 14, player, slow) }
            player.world.spawnParticle(Particle.END_ROD, player.location.add(0.0, 1.0, 0.0), 6, 0.5, 0.8, 0.5, 0.05)
        }
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!player.isOnline) return@Runnable
            player.resetPlayerTime()
            if (context.has("new_universe") && !player.isDead) reset(context)
        }, ticks.toLong())
        return CastResult.Ok
    }

    override fun cooldownTicks(context: CastContext): Int =
        (super.cooldownTicks(context) / owner.cooldownScale(context.player)).toInt()

    private fun reset(context: CastContext) {
        val player = context.player
        owner.abilities.filter { it !== this }.forEach { context.services.cooldowns.start(player.uniqueId, it.id, 0) }
        player.health = player.getAttribute(Attribute.MAX_HEALTH)?.value ?: player.health
        context.services.messages.actionBar(player, "classes.made_in_heaven.shout.reset")
        player.world.playSound(player.location, Sound.BLOCK_END_PORTAL_SPAWN, 0.7f, 2f)
    }
}
