package lineage.px.classes.magmaborn

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.util.Vector

// Lobs a ball of magma in an arc. It bursts where it lands: damage around it and a Magma Pool.
class MagmaSpit(private val owner: MagmabornClass) : Ability("magma_spit", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val velocity = player.eyeLocation.direction.multiply(context.param("speed", 1.1)).add(Vector(0.0, 0.2, 0.0))
        val gravity = Vector(0.0, -context.param("gravity", 0.05), 0.0)
        val shot = context.services.shots.fire(player, player.eyeLocation, velocity, Material.MAGMA_BLOCK, 60, 0.4, 0.5f) { hit ->
            burst(context, hit.location)
        }
        shot.trail = {
            shot.velocity = shot.velocity.add(gravity)
            it.world.spawnParticle(Particle.FLAME, it, 1, 0.05, 0.05, 0.05, 0.0)
            it.world.spawnParticle(Particle.SMOKE, it, 1, 0.05, 0.05, 0.05, 0.0)
        }
        shot.onEnd = { at, _ -> burst(context, at) }
        player.world.playSound(player.location, Sound.ENTITY_MAGMA_CUBE_JUMP, 1f, 1.4f)
        return CastResult.Ok
    }

    private fun burst(context: CastContext, at: Location) {
        val player = context.player
        val radius = context.param("radius", 2.0)
        Friends.foes(player, at, radius).forEach {
            context.services.damage.deal(player, it, context.param("damage", 5.0))
            it.fireTicks = maxOf(it.fireTicks, context.ticks("burn", 2.0))
        }
        at.world.spawnParticle(Particle.LAVA, at, 8, radius / 3, 0.2, radius / 3, 0.0)
        at.world.playSound(at, Sound.ENTITY_MAGMA_CUBE_SQUISH, 1f, 0.8f)
        Props.ground(at.clone().add(0.0, 0.5, 0.0))?.let { owner.pool(player, it, radius, context.ticks("pool-seconds", 3.0)) }
    }
}
