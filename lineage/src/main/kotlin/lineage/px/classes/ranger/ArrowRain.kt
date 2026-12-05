package lineage.px.classes.ranger

import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import kotlin.random.Random

// The circle shows first, then arrows keep falling inside it for a few seconds: damage and slow.
class ArrowRain : Ability("arrow_rain", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val center = Zones.aimed(context, context.param("range", 30.0))
        val radius = context.param("radius", 6.0)
        player.world.playSound(player.location, Sound.ENTITY_ARROW_SHOOT, 1f, 0.6f)
        context.services.messages.actionBar(player, "classes.ranger.shout.arrow_rain")
        context.services.vfx.telegraph.circle(center, radius, context.paramInt("windup-ticks", 20), Color.fromRGB(230, 210, 150)) {
            Zones.run(context, { center }, radius, context.ticks("duration", 4.0), context.paramInt("interval-ticks", 5), draw = { at, r -> fall(context, at, r) }) { inside, at ->
                inside.forEach {
                    context.services.damage.deal(player, it, context.param("damage", 2.0), DamageKind.PROJECTILE, ignoreInvulnerability = true)
                    context.services.status.apply(it, StatusType.SLOW, context.paramInt("interval-ticks", 5) + 5, player, context.param("slow", 0.3))
                }
                at.world.playSound(at, Sound.ENTITY_ARROW_HIT, 1f, 1f)
            }
        }
        return CastResult.Ok
    }

    private fun fall(context: CastContext, at: org.bukkit.Location, radius: Double) {
        repeat(3) {
            val angle = Random.nextDouble(Math.PI * 2)
            val distance = radius * Math.sqrt(Random.nextDouble())
            val ground = at.clone().add(Math.cos(angle) * distance, 0.1, Math.sin(angle) * distance)
            context.services.vfx.particles.dust(Shapes.line(ground.clone().add(0.0, 2.5, 0.0), ground, 0.5), Color.fromRGB(170, 160, 150), 0.5f)
            ground.world.spawnParticle(Particle.CRIT, ground, 2, 0.1, 0.0, 0.1, 0.05)
        }
    }
}
