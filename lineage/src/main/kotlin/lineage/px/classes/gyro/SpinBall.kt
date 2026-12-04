package lineage.px.classes.gyro

import lineage.px.core.ability.CastContext
import lineage.px.core.combat.DamageKind
import lineage.px.core.status.StatusType
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity

// A spinning steel ball. Whatever it hits spins with it: dizzy, slowed, turned around.
// The golden version (a full Golden Rotation) hits much harder and stuns.
object SpinBall {
    fun throwBall(context: CastContext, damage: Double, golden: Boolean, onHit: (LivingEntity) -> Unit = {}) {
        val player = context.player
        val direction = player.eyeLocation.direction
        val shot = context.services.shots.fire(player, player.eyeLocation.add(direction.clone().multiply(0.6)), direction.multiply(context.param("speed", 1.4)),
            if (golden) Material.GOLD_BLOCK else Material.SLIME_BALL, 40, 0.4, 0.4f, if (golden) "steel_ball_golden" else "steel_ball") { target ->
            val total = if (golden) damage * context.param("golden-multiplier", 2.0) else damage
            context.services.damage.deal(player, target, total, if (golden) DamageKind.MAGIC else DamageKind.PROJECTILE)
            spin(context, target, golden)
            onHit(target)
        }
        shot.trail = { context.services.vfx.particles.dust(listOf(it), if (golden) Color.fromRGB(255, 210, 60) else Color.fromRGB(90, 200, 90), 0.7f) }
        player.world.playSound(player.location, Sound.ENTITY_SNOWBALL_THROW, 1f, if (golden) 0.6f else 1.0f)
    }

    fun spin(context: CastContext, target: LivingEntity, golden: Boolean) {
        val ticks = context.ticks("spin", 1.5)
        context.services.status.apply(target, StatusType.SLOW, ticks, context.player, context.param("slow", 0.3))
        if (golden) context.services.status.apply(target, StatusType.STUN, context.ticks("golden-stun", 1.0), context.player)
        var age = 0
        context.services.vfx.particles.animate(ticks) { _ ->
            if (!target.isValid) return@animate
            if (age++ % 2 == 0) target.setRotation(target.location.yaw + 40f, target.location.pitch)
            target.world.spawnParticle(Particle.SWEEP_ATTACK, target.location.add(0.0, 1.0, 0.0), 1, 0.2, 0.2, 0.2, 0.0)
        }
    }
}
