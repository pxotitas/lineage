package lineage.px.classes.made_in_heaven

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Pucci alone moves faster for a few seconds: a burst of speed and a lighter jump.
class OwnSpeed : Ability("own_speed", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 5.0)
        val level = context.paramInt("level", 2).coerceAtLeast(0)
        player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, ticks, level + 1, true, false, true))
        player.addPotionEffect(PotionEffect(PotionEffectType.JUMP_BOOST, ticks, 1, true, false, true))
        context.services.vfx.particles.animate(ticks) { _ ->
            if (player.isOnline && !player.isDead) player.world.spawnParticle(Particle.END_ROD, player.location.add(0.0, 0.2, 0.0), 1, 0.2, 0.0, 0.2, 0.0)
        }
        player.world.playSound(player.location, Sound.ITEM_TRIDENT_RIPTIDE_1, 1f, 1.6f)
        return CastResult.Ok
    }
}
