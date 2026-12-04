package lineage.px.classes.magicians_red

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Life Detector: little flames spread out and glow on every living thing nearby, even through walls.
class LifeDetector : Ability("life_detector", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 20.0)
        val found = player.getNearbyEntities(radius, radius, radius).filterIsInstance<LivingEntity>()
        found.forEach {
            it.addPotionEffect(PotionEffect(PotionEffectType.GLOWING, context.ticks("duration", 6.0), 0, true, false, false))
            player.spawnParticle(Particle.SMALL_FLAME, it.location.add(0.0, it.height + 0.3, 0.0), 6, 0.15, 0.1, 0.15, 0.0)
        }
        player.world.playSound(player.location, Sound.BLOCK_FIRE_AMBIENT, 1f, 1.4f)
        context.services.messages.actionBar(player, "classes.magicians_red.detected", "count" to found.size.toString())
        return CastResult.Ok
    }
}
