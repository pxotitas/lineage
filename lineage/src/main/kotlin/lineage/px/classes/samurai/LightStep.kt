package lineage.px.classes.samurai

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound

// A light hop backwards; the next sword hit within a few seconds is a critical.
class LightStep(private val owner: SamuraiClass) : Ability("light_step", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        player.velocity = player.location.direction.setY(0).normalize().multiply(-context.param("distance", 5.0) * 0.15).setY(0.3)
        player.fallDistance = 0f
        owner.focus(player, context.ticks("focus", 3.0))
        player.world.spawnParticle(Particle.CHERRY_LEAVES, player.location.add(0.0, 0.5, 0.0), 15, 0.4, 0.2, 0.4, 0.0)
        player.world.playSound(player.location, Sound.ENTITY_BREEZE_JUMP, 0.8f, 1.4f)
        return CastResult.Ok
    }
}
