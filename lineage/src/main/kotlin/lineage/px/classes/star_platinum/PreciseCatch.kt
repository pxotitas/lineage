package lineage.px.classes.star_platinum

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.model.StandFollower
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Projectile
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Star Platinum's eyes and hands are fast enough to catch anything thrown at Jotaro for a moment.
class PreciseCatch : Ability("precise_catch", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 1.5)
        val radius = context.param("radius", 4.0)
        context.services.stands.show(player, StarPlatinumClass.STAND, ticks, StandFollower.Anchor.FRONT, "barrage", loop = true)
        player.addPotionEffect(PotionEffect(PotionEffectType.RESISTANCE, ticks, context.paramInt("resistance", 0), true, false, true))
        context.services.vfx.particles.animate(ticks) { _ ->
            if (!player.isOnline) return@animate
            player.location.getNearbyEntities(radius, radius, radius).filterIsInstance<Projectile>().filter { it.shooter != player }.forEach {
                it.world.spawnParticle(Particle.CRIT, it.location, 6, 0.1, 0.1, 0.1, 0.1)
                it.remove()
            }
        }
        player.world.playSound(player.location, Sound.ITEM_SHIELD_BLOCK, 1f, 1.4f)
        return CastResult.Ok
    }
}
