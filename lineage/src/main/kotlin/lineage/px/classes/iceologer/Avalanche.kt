package lineage.px.classes.iceologer

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound

// The sky goes dark: every second a block of ice drops on the closest enemy around her.
class Avalanche : Ability("avalanche", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 8.0)
        val interval = context.ticks("interval", 1.0).coerceAtLeast(1)
        var age = 0
        context.services.messages.actionBar(player, "classes.iceologer.shout.avalanche")
        player.world.playSound(player.location, Sound.ENTITY_EVOKER_PREPARE_WOLOLO, 1f, 0.6f)
        context.services.vfx.particles.animate(ticks) { _ ->
            if (!player.isOnline || player.isDead) return@animate
            if (age % 4 == 0) player.world.spawnParticle(Particle.SNOWFLAKE, player.location.add(0.0, 5.0, 0.0), 20, 6.0, 1.0, 6.0, 0.05)
            if (age++ % interval == 0) {
                Friends.foes(player, player.location, context.param("search", 12.0)).minByOrNull { it.location.distanceSquared(player.location) }
                    ?.let { Chunks.drop(context, it) }
            }
        }
        return CastResult.Ok
    }
}
