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
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A sour chord: every enemy around is weakened, silenced for a moment and outlined.
class Dissonance(private val owner: BardClass) : Ability("dissonance", AbilitySlot.PRIMARY_3) {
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
        val ticks = (context.ticks("duration", 4.0) * scale * power).toInt()
        owner.foes(player, center, radius).forEach {
            it.addPotionEffect(PotionEffect(PotionEffectType.WEAKNESS, ticks, 0, true, false, true))
            it.addPotionEffect(PotionEffect(PotionEffectType.GLOWING, ticks, 0, true, false, true))
            context.services.status.apply(it, StatusType.SILENCE, (context.ticks("silence", 1.5) * power).toInt(), player)
        }
        context.services.vfx.particles.dust(Shapes.ring(center.clone().add(0.0, 0.2, 0.0), radius, 40), Color.fromRGB(110, 110, 120), 1.3f)
        center.world.spawnParticle(Particle.NOTE, center.clone().add(0.0, 1.5, 0.0), 20, radius / 3, 0.5, radius / 3, 0.0)
        center.world.playSound(center, Sound.BLOCK_NOTE_BLOCK_BASS, 1.3f, 0.5f)
        center.world.playSound(center, Sound.BLOCK_NOTE_BLOCK_BIT, 1.3f, 0.53f)
    }
}
