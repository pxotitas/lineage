package lineage.px.classes.weather_report

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Wes wraps himself in cloud: a cushion that soaks hits and lets him float down.
class CloudSuit : Ability("cloud_suit", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 6.0)
        player.addPotionEffect(PotionEffect(PotionEffectType.ABSORPTION, ticks, context.paramInt("absorption", 1), false, false, true))
        if (context.paramInt("slow-fall", 1) > 0) player.addPotionEffect(PotionEffect(PotionEffectType.SLOW_FALLING, ticks, 0, false, false, true))
        context.services.vfx.particles.animate(ticks) { _ ->
            if (player.isValid) player.world.spawnParticle(Particle.CLOUD, player.location.add(0.0, 0.8, 0.0), 2, 0.4, 0.5, 0.4, 0.0)
        }
        player.world.playSound(player.location, Sound.WEATHER_RAIN_ABOVE, 1f, 1.4f)
        return CastResult.Ok
    }
}
