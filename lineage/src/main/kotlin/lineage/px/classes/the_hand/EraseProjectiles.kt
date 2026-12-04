package lineage.px.classes.the_hand

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Projectile

// The Hand swipes in front of Okuyasu over and over: anything flying at him from the front simply vanishes.
class EraseProjectiles : Ability("erase_projectiles", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 4.0)
        context.services.vfx.particles.animate(context.ticks("duration", 1.0)) { _ ->
            if (!player.isOnline) return@animate
            val facing = player.location.direction.setY(0).normalize()
            player.location.getNearbyEntities(radius, radius, radius).filterIsInstance<Projectile>()
                .filter { it.shooter != player && it.location.toVector().subtract(player.location.toVector()).setY(0).normalize().dot(facing) > 0.2 }
                .forEach {
                    it.world.spawnParticle(Particle.REVERSE_PORTAL, it.location, 8, 0.1, 0.1, 0.1, 0.02)
                    it.remove()
                }
        }
        player.world.playSound(player.location, Sound.ITEM_TRIDENT_RIPTIDE_1, 1f, 1.5f)
        return CastResult.Ok
    }
}
