package lineage.px.classes.soft_and_wet

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Gappy rides a big bubble up for a few seconds, then drifts down gently.
class BubbleFloat : Ability("bubble_float", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 3.0)
        player.addPotionEffect(PotionEffect(PotionEffectType.LEVITATION, ticks, context.paramInt("lift", 1), true, false, true))
        player.addPotionEffect(PotionEffect(PotionEffectType.SLOW_FALLING, ticks + 100, 0, true, false, true))
        context.services.vfx.particles.animate(ticks) { _ ->
            if (player.isOnline) player.world.spawnParticle(Particle.BUBBLE_POP, player.location.add(0.0, 1.0, 0.0), 6, 0.6, 0.8, 0.6, 0.0)
        }
        player.world.playSound(player.location, Sound.BLOCK_BUBBLE_COLUMN_UPWARDS_AMBIENT, 1f, 1.2f)
        return CastResult.Ok
    }
}
