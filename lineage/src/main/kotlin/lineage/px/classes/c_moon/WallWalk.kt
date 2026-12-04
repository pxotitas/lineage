package lineage.px.classes.c_moon

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.util.Vector

// Gravity points into whatever wall Pucci faces: walk straight up it, and hang under ceilings while looking up.
// New Moon (keystone): lasts longer and cancels fall damage while active.
class WallWalk(private val owner: CMoonClass) : Ability("wall_walk", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 6.0)
        val climb = context.param("climb", 0.32)
        owner.startWalk(player, ticks)
        player.world.playSound(player.location, Sound.ENTITY_ENDERMAN_TELEPORT, 0.6f, 0.6f)
        context.services.vfx.particles.animate(ticks) { _ ->
            if (!player.isOnline || player.isDead) return@animate
            val facing = player.location.direction.setY(0)
            if (facing.lengthSquared() < 1.0E-4) return@animate
            val ahead = player.location.add(facing.normalize().multiply(0.7))
            val wall = ahead.block.type.isSolid || ahead.clone().add(0.0, 1.0, 0.0).block.type.isSolid
            val ceiling = player.eyeLocation.add(0.0, 0.6, 0.0).block.type.isSolid
            when {
                ceiling && player.location.pitch < -45f -> player.velocity = Vector(player.velocity.x, 0.08, player.velocity.z)
                wall -> player.velocity = Vector(player.velocity.x, climb, player.velocity.z)
                else -> return@animate
            }
            player.fallDistance = 0f
            player.world.spawnParticle(Particle.REVERSE_PORTAL, player.location, 2, 0.2, 0.1, 0.2, 0.0)
        }
        return CastResult.Ok
    }
}
