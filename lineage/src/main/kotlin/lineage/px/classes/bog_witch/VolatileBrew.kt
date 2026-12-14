package lineage.px.classes.bog_witch

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.util.Vector

// A flask lobbed in an arc. It bursts where it lands: damage and the Weak curse on everyone close.
class VolatileBrew(private val owner: BogWitchClass) : Ability("volatile_brew", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val velocity = player.eyeLocation.direction.multiply(context.param("speed", 1.1)).add(Vector(0.0, 0.2, 0.0))
        val gravity = Vector(0.0, -context.param("gravity", 0.05), 0.0)
        var burst = false
        val shot = context.services.shots.fire(player, player.eyeLocation, velocity, Material.SPLASH_POTION, 60, 0.4, 0.6f) { hit ->
            if (!burst) {
                burst = true
                burst(context, hit.location)
            }
        }
        shot.trail = {
            shot.velocity = shot.velocity.add(gravity)
            it.world.spawnParticle(Particle.DUST, it, 2, 0.05, 0.05, 0.05, Particle.DustOptions(Color.fromRGB(90, 160, 60), 1.1f))
        }
        shot.onEnd = { at, _ ->
            if (!burst) {
                burst = true
                burst(context, at)
            }
        }
        player.world.playSound(player.location, Sound.ENTITY_WITCH_THROW, 1f, 1f)
        return CastResult.Ok
    }

    private fun burst(context: CastContext, at: Location) {
        val player = context.player
        val radius = context.param("radius", 3.0)
        owner.foes(player, at, radius).forEach {
            context.services.damage.deal(player, it, context.param("damage", 5.0))
            owner.curse(player, it, BogWitchClass.Curse.WEAK, context.ticks("curse-seconds", 6.0), context.param("reduction", 0.2))
            owner.struck(player, it)
        }
        at.world.spawnParticle(Particle.DUST, at, 25, radius / 2, 0.4, radius / 2, Particle.DustOptions(Color.fromRGB(110, 170, 70), 1.4f))
        at.world.playSound(at, Sound.ENTITY_SPLASH_POTION_BREAK, 1f, 0.9f)
    }
}
