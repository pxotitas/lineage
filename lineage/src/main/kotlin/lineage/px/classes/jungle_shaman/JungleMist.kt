package lineage.px.classes.jungle_shaman

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A green jungle mist: enemies inside go dark and get a weak poison, the shaman moves faster in it.
class JungleMist : Ability("jungle_mist", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val center = player.location
        val radius = context.param("radius", 5.0)
        Zones.run(context, { center }, radius, context.ticks("duration", 6.0), 10, draw = { at, r ->
            at.world.spawnParticle(Particle.DUST, at.clone().add(0.0, 1.0, 0.0), 14, r / 2, 0.8, r / 2, 0.0, Particle.DustOptions(Color.fromRGB(70, 150, 70), 2.2f))
        }) { _, at ->
            Friends.foes(player, at, radius).forEach {
                it.addPotionEffect(PotionEffect(PotionEffectType.DARKNESS, 40, 0, false, false, true))
                it.addPotionEffect(PotionEffect(PotionEffectType.POISON, 25, 0, false, true, true))
            }
            if (player.location.distanceSquared(at) <= radius * radius) player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, 15, 0, true, false, true))
        }
        player.world.playSound(center, Sound.BLOCK_FIRE_EXTINGUISH, 1f, 0.5f)
        return CastResult.Ok
    }
}
