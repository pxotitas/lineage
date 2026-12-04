package lineage.px.classes.echoes

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.vfx.Shapes
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Echoes listens: a ping that outlines every heartbeat nearby, invisible ones included.
class Sonar : Ability("sonar", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 16.0)
        context.services.vfx.particles.draw(Shapes.ring(player.location.add(0.0, 0.3, 0.0), 3.0, 30), Particle.NOTE, spread = 0.1)
        val found = player.getNearbyEntities(radius, radius, radius).filterIsInstance<LivingEntity>()
        found.forEach { it.addPotionEffect(PotionEffect(PotionEffectType.GLOWING, context.ticks("duration", 5.0), 0, true, false, false)) }
        player.playSound(player.location, Sound.BLOCK_NOTE_BLOCK_CHIME, 1f, 0.8f)
        context.services.messages.actionBar(player, "classes.echoes.sonar", "count" to found.size.toString())
        return CastResult.Ok
    }
}
