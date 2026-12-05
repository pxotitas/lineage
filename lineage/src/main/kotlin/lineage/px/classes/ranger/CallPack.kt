package lineage.px.classes.ranger

import lineage.px.classes.common.Pack
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound

// A howl: wolves come out of the trees and fight for a while.
class CallPack : Ability("call_pack", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val name = context.services.messages.text(player, "classes.ranger.wolf")
        repeat(context.paramInt("count", 2)) { i ->
            val at = player.location.add(player.location.direction.setY(0).normalize().rotateAroundY(Math.PI / 2 * (if (i % 2 == 0) 1 else -1)).multiply(1.5))
            Pack.spawn(context.services.plugin, player, at, context.param("lifetime", 20.0), context.param("wolf-damage", 3.0), context.param("wolf-health", 20.0), name)
            at.world.spawnParticle(Particle.POOF, at.clone().add(0.0, 0.5, 0.0), 8, 0.3, 0.3, 0.3, 0.02)
        }
        player.world.playSound(player.location, Sound.ENTITY_WOLF_AMBIENT, 1f, 0.8f)
        return CastResult.Ok
    }
}
