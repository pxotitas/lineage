package lineage.px.classes.sporeling

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A brown spore cloud bursts around her: enemies get nausea, slow and a weak poison.
class SporeCloud : Ability("spore_cloud", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 5.0)
        context.services.vfx.particles.animate(10) { progress ->
            val r = radius * progress
            player.world.spawnParticle(Particle.DUST, player.location.add(0.0, 1.0, 0.0), 25, r / 2, 0.6, r / 2, 0.0, Particle.DustOptions(Color.fromRGB(120, 85, 55), 2f))
        }
        val ticks = context.ticks("nausea", 3.0)
        Friends.foes(player, player.location, radius).forEach {
            it.addPotionEffect(PotionEffect(PotionEffectType.NAUSEA, ticks, 0, false, false, true))
            it.addPotionEffect(PotionEffect(PotionEffectType.POISON, context.ticks("poison", 3.0), 0, false, true, true))
            context.services.status.apply(it, StatusType.SLOW, ticks, player, context.param("slow", 0.3))
        }
        player.world.playSound(player.location, Sound.BLOCK_SPORE_BLOSSOM_BREAK, 1.4f, 0.6f)
        return CastResult.Ok
    }
}
