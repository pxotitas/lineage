package lineage.px.classes.bard

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A marching song: the bard and her allies get Strength I and Speed I.
class WarHymn(private val owner: BardClass) : Ability("war_hymn", AbilitySlot.PRIMARY_2) {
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
        val ticks = (context.ticks("duration", 6.0) * scale * power).toInt()
        owner.crew(player, center, radius).forEach {
            it.addPotionEffect(PotionEffect(PotionEffectType.STRENGTH, ticks, 0, true, false, true))
            it.addPotionEffect(PotionEffect(PotionEffectType.SPEED, ticks, 0, true, false, true))
            if (owner.has(player, "band")) {
                it.addPotionEffect(PotionEffect(PotionEffectType.RESISTANCE, ticks, 0, true, false, true))
                it.addPotionEffect(PotionEffect(PotionEffectType.REGENERATION, ticks, 0, true, false, true))
            }
        }
        context.services.vfx.particles.dust(Shapes.ring(center.clone().add(0.0, 0.2, 0.0), radius, 40), Color.fromRGB(240, 200, 70), 1.3f)
        center.world.spawnParticle(Particle.NOTE, center.clone().add(0.0, 1.5, 0.0), 20, radius / 3, 0.5, radius / 3, 1.0)
        center.world.playSound(center, Sound.EVENT_RAID_HORN, 1f, 1.2f)
    }
}
