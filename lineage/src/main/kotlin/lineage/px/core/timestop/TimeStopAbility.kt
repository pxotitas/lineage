package lineage.px.core.timestop

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// "ZA WARUDO!" Stops time around the caster (params: duration, radius). Pressing again resumes it early.
open class TimeStopAbility(id: String, private val shoutKey: String, private val stand: String?, slot: AbilitySlot = AbilitySlot.ULTIMATE) : Ability(id, slot) {
    override fun ignoresCooldown(context: CastContext): Boolean = context.services.timeStop.zoneOf(context.player) != null

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val engine = context.services.timeStop
        if (engine.zoneOf(player) != null) {
            engine.stop(player)
            player.world.playSound(player.location, Sound.BLOCK_BEACON_DEACTIVATE, 1f, 1.4f)
            return CastResult.Silent
        }
        val ticks = context.ticks("duration", 4.0)
        val radius = context.param("radius", 20.0)
        engine.start(player, radius, ticks)
        stand?.let { context.services.stands.show(player, it, ticks, lineage.px.core.model.StandFollower.Anchor.FRONT, "time_stop") }
        context.services.messages.actionBar(player, shoutKey)
        player.world.playSound(player.location, Sound.BLOCK_BELL_RESONATE, 1.5f, 0.5f)
        player.world.playSound(player.location, Sound.BLOCK_BEACON_ACTIVATE, 1f, 0.5f)
        player.world.getNearbyPlayers(player.location, radius).filter { it != player }.forEach {
            it.addPotionEffect(PotionEffect(PotionEffectType.DARKNESS, 30, 0, true, false, false))
        }
        context.services.vfx.particles.burst(player.location.add(0.0, 1.0, 0.0), Particle.REVERSE_PORTAL, 80, 2.0, 0.4)
        onStart(context, ticks)
        return CastResult.Ok
    }

    protected open fun onStart(context: CastContext, ticks: Int) {}
}
