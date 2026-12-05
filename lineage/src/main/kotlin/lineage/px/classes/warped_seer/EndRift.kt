package lineage.px.classes.warped_seer

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.random.Random

// Tears open a rift where she aims. Every second, enemies inside are thrown to a random spot of the rift,
// get hurt and dizzy.
class EndRift : Ability("end_rift", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val center = Props.ground(Zones.aimed(context, context.param("range", 20.0)).add(0.0, 0.5, 0.0)) ?: return CastResult.Fail("cast.no-target")
        val radius = context.param("radius", 6.0)
        context.services.messages.actionBar(player, "classes.warped_seer.shout.end_rift")
        player.world.playSound(center, Sound.BLOCK_END_PORTAL_SPAWN, 0.6f, 1.4f)
        context.services.vfx.telegraph.circle(center, radius, context.ticks("windup", 1.0), Color.fromRGB(130, 40, 200)) {
            if (!player.isOnline) return@circle
            Zones.run(context, { center }, radius, context.ticks("duration", 6.0), context.ticks("interval", 1.0).coerceAtLeast(1),
                draw = { at, r ->
                    context.services.vfx.particles.dust(Shapes.ring(at.clone().add(0.0, 0.1, 0.0), r, 40), Color.fromRGB(120, 30, 190), 1.2f)
                    at.world.spawnParticle(Particle.PORTAL, at.clone().add(0.0, 0.5, 0.0), 20, r / 2, 0.3, r / 2, 0.5)
                }) { _, at ->
                Friends.foes(player, at, radius).forEach { scatter(context, it, at, radius) }
            }
        }
        return CastResult.Ok
    }

    private fun scatter(context: CastContext, target: org.bukkit.entity.LivingEntity, center: Location, radius: Double) {
        val spot = spot(center, radius)
        if (spot != null) {
            target.world.spawnParticle(Particle.PORTAL, target.location.add(0.0, 1.0, 0.0), 15, 0.3, 0.6, 0.3, 0.4)
            target.teleport(spot.setDirection(target.location.direction))
            target.fallDistance = 0f
            target.world.playSound(spot, Sound.ENTITY_ENDERMAN_TELEPORT, 0.8f, 0.8f)
        }
        context.services.damage.deal(context.player, target, context.param("damage", 3.0), ignoreInvulnerability = true)
        target.addPotionEffect(PotionEffect(PotionEffectType.NAUSEA, context.ticks("nausea", 3.0), 0))
    }

    private fun spot(center: Location, radius: Double): Location? {
        repeat(6) {
            val angle = Random.nextDouble(0.0, Math.PI * 2)
            val distance = sqrt(Random.nextDouble()) * radius
            val probe = center.clone().add(cos(angle) * distance, 2.0, sin(angle) * distance)
            val ground = Props.ground(probe) ?: return@repeat
            if (ground.block.isPassable && ground.clone().add(0.0, 1.0, 0.0).block.isPassable && kotlin.math.abs(ground.y - center.y) < 3) return ground
        }
        return null
    }
}
