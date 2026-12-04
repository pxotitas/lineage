package lineage.px.classes.dinosaur

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Dinosaurs see movement. Everything that moves nearby lights up; what stands still stays hidden.
class DinoSense : Ability("dino_sense", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 24.0)
        val ticks = context.ticks("duration", 6.0)
        var age = 0
        context.services.vfx.particles.animate(ticks) { _ ->
            if (age++ % 10 != 0 || !player.isOnline) return@animate
            player.getNearbyEntities(radius, radius, radius).filterIsInstance<LivingEntity>()
                .filter { it.velocity.lengthSquared() > 0.01 }
                .forEach { it.addPotionEffect(PotionEffect(PotionEffectType.GLOWING, 12, 0, true, false, false)) }
        }
        player.playSound(player.location, Sound.ENTITY_PARROT_IMITATE_RAVAGER, 1f, 0.8f)
        return CastResult.Ok
    }
}
