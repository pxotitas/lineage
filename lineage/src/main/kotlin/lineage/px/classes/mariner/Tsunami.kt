package lineage.px.classes.mariner

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A water column bursts from the aimed spot and throws enemies up. The area stays flooded (particles only):
// allies swim through it, enemies wade.
class Tsunami : Ability("tsunami", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val center = Props.ground(Zones.aimed(context, context.param("range", 20.0)).add(0.0, 1.0, 0.0)) ?: return CastResult.Fail("cast.no-target")
        val radius = context.param("radius", 7.0)
        context.services.messages.actionBar(player, "classes.mariner.shout.tsunami")
        context.services.vfx.telegraph.circle(center, radius, context.paramInt("windup-ticks", 20), Color.fromRGB(230, 245, 255)) {
            if (!player.isOnline) return@circle
            Friends.foes(player, center, radius).forEach {
                context.services.damage.deal(player, it, context.param("damage", 8.0))
                it.velocity = it.velocity.setY(context.param("launch", 1.1))
            }
            context.services.vfx.particles.animate(12) { progress ->
                center.world.spawnParticle(Particle.SPLASH, center.clone().add(0.0, 6.0 * progress, 0.0), 60, radius / 2, 0.5, radius / 2, 0.0)
                center.world.spawnParticle(Particle.BUBBLE_COLUMN_UP, center.clone().add(0.0, 4.0 * progress, 0.0), 20, radius / 3, 0.5, radius / 3, 0.0)
            }
            center.world.playSound(center, Sound.ENTITY_GENERIC_SPLASH, 2f, 0.5f)
            center.world.playSound(center, Sound.AMBIENT_UNDERWATER_ENTER, 1.5f, 0.6f)
            Zones.run(context, { center }, radius, context.ticks("flood", 8.0), 10, draw = { at, r ->
                at.world.spawnParticle(Particle.FALLING_WATER, at.clone().add(0.0, 1.5, 0.0), 20, r / 2, 0.6, r / 2, 0.0)
                at.world.spawnParticle(Particle.BUBBLE_POP, at.clone().add(0.0, 0.3, 0.0), 10, r / 2, 0.1, r / 2, 0.0)
            }) { _, at ->
                Friends.around(player, at, radius).forEach {
                    it.addPotionEffect(PotionEffect(PotionEffectType.DOLPHINS_GRACE, 15, 0, true, false, true))
                    it.addPotionEffect(PotionEffect(PotionEffectType.SPEED, 15, 0, true, false, true))
                }
                Friends.foes(player, at, radius).forEach { context.services.status.apply(it, StatusType.SLOW, 15, player, context.param("slow", 0.3)) }
            }
        }
        return CastResult.Ok
    }
}
