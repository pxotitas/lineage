package lineage.px.classes.king_crimson

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound

// Diavolo hides as Doppio, or Doppio hands the body back to the boss.
class ToggleDoppio(private val owner: KingCrimsonClass) : Ability("toggle_doppio", AbilitySlot.FORM) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val doppio = owner.toggleDoppio(player)
        player.world.spawnParticle(Particle.DUST, player.location.add(0.0, 1.0, 0.0), 30, 0.3, 0.6, 0.3, 0.0, Particle.DustOptions(org.bukkit.Color.fromRGB(200, 60, 120), 1.2f))
        player.world.playSound(player.location, Sound.ENTITY_ILLUSIONER_MIRROR_MOVE, 1f, if (doppio) 1.4f else 0.7f)
        context.services.messages.actionBar(player, if (doppio) "classes.king_crimson.shout.doppio" else "classes.king_crimson.shout.diavolo")
        return CastResult.Ok
    }
}
