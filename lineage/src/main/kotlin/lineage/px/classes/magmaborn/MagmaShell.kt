package lineage.px.classes.magmaborn

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Her skin hardens into magma: absorption, Resistance I, and attackers catch fire. Living Basalt reflects melee damage.
class MagmaShell(private val owner: MagmabornClass) : Ability("magma_shell", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 6.0)
        owner.harden(player, ticks)
        player.addPotionEffect(PotionEffect(PotionEffectType.ABSORPTION, ticks, (context.param("absorption", 4.0) / 4 - 1).toInt().coerceAtLeast(0), true, false, true))
        player.addPotionEffect(PotionEffect(PotionEffectType.RESISTANCE, ticks, 0, true, false, true))
        context.services.vfx.particles.animate(ticks) { _ ->
            if (player.ticksLived % 4 == 0) {
                player.world.spawnParticle(Particle.LARGE_SMOKE, player.location.add(0.0, 1.0, 0.0), 1, 0.3, 0.5, 0.3, 0.0)
                player.world.spawnParticle(Particle.DRIPPING_LAVA, player.location.add(0.0, 1.2, 0.0), 2, 0.3, 0.5, 0.3, 0.0)
            }
        }
        player.world.playSound(player.location, Sound.BLOCK_BASALT_PLACE, 1f, 0.6f)
        player.world.playSound(player.location, Sound.BLOCK_LAVA_EXTINGUISH, 0.8f, 0.8f)
        return CastResult.Ok
    }
}
