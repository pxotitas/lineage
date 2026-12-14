package lineage.px.classes.bard

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A soft song: allies mend, enemy players grow heavy, and mobs simply fall asleep.
class Lullaby(private val owner: BardClass) : Ability("lullaby", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val scale = owner.scale(player)
        owner.addRhythm(player)
        owner.encore(player) { power -> play(context, scale, power) }
        return CastResult.Ok
    }

    private fun play(context: CastContext, scale: Double, power: Double) {
        val player = context.player
        val center = player.location
        val radius = context.param("radius", 8.0) * scale
        val ticks = (context.ticks("duration", 3.0) * scale * power).toInt()
        owner.crew(player, center, radius).forEach {
            it.addPotionEffect(PotionEffect(PotionEffectType.REGENERATION, (context.ticks("regen", 4.0) * power).toInt(), 0, true, false, true))
        }
        owner.foes(player, center, radius).forEach {
            if (it is Player) context.services.status.apply(it, StatusType.SLOW, ticks, player, context.param("slow", 0.5))
            else context.services.status.apply(it, StatusType.STUN, ticks, player)
            it.world.spawnParticle(Particle.NOTE, it.eyeLocation.add(0.0, 0.5, 0.0), 3, 0.2, 0.2, 0.2, 0.0)
        }
        context.services.vfx.particles.dust(Shapes.ring(center.clone().add(0.0, 0.2, 0.0), radius, 40), Color.fromRGB(110, 150, 255), 1.3f)
        center.world.playSound(center, Sound.BLOCK_NOTE_BLOCK_HARP, 1.3f, 0.8f)
        center.world.playSound(center, Sound.BLOCK_NOTE_BLOCK_CHIME, 1.3f, 0.6f)
    }
}
