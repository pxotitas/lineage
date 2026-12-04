package lineage.px.classes.gyro

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Projectile

// A ball spinning in front of Gyro knocks incoming projectiles away.
class SpinShield : Ability("spin_shield", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 3.5)
        context.services.vfx.particles.animate(context.ticks("duration", 3.0)) { _ ->
            if (!player.isOnline) return@animate
            player.world.spawnParticle(Particle.SWEEP_ATTACK, player.eyeLocation.add(player.eyeLocation.direction.multiply(1.0)), 1, 0.1, 0.1, 0.1, 0.0)
            player.location.getNearbyEntities(radius, radius, radius).filterIsInstance<Projectile>().filter { it.shooter != player }.forEach {
                it.velocity = it.velocity.multiply(-0.6)
            }
        }
        player.world.playSound(player.location, Sound.ITEM_TRIDENT_RIPTIDE_2, 0.8f, 1.6f)
        return CastResult.Ok
    }
}
