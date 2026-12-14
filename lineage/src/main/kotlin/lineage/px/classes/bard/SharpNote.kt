package lineage.px.classes.bard

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound

// A single hard note flung straight ahead. A hit adds Rhythm. Solo makes it hit harder when she plays alone.
class SharpNote(private val owner: BardClass) : Ability("sharp_note", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val range = context.param("range", 16.0)
        val speed = context.param("speed", 1.5)
        val shot = context.services.shots.fire(player, player.eyeLocation, player.eyeLocation.direction.multiply(speed), Material.NOTE_BLOCK, (range / speed).toInt() + 1, 0.4, 0.5f) { target ->
            var damage = context.param("damage", 5.0)
            if (owner.solo(player)) damage *= 1 + context.param("solo-bonus", 0.5)
            context.services.damage.deal(player, target, damage)
            owner.addRhythm(player)
            target.world.spawnParticle(Particle.NOTE, target.eyeLocation, 8, 0.3, 0.3, 0.3, 1.0)
        }
        shot.trail = { it.world.spawnParticle(Particle.NOTE, it, 1, 0.05, 0.05, 0.05, Math.random()) }
        player.world.playSound(player.location, Sound.BLOCK_NOTE_BLOCK_BIT, 1f, 1.6f)
        return CastResult.Ok
    }
}
