package lineage.px.classes.gunslinger

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import org.bukkit.FluidCollisionMode
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.util.Vector
import kotlin.math.tan
import kotlin.random.Random

// A sawed-off shotgun: pellets in a short cone, much stronger up close. The kick throws the gunslinger back.
// Double Barrel fires a second blast right after, without the kick.
class SawedOff : Ability("sawed_off", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        blast(context, true)
        if (context.has("double_barrel")) {
            context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
                if (context.player.isOnline && !context.player.isDead) blast(context, false)
            }, context.param("second-delay-ticks", 6.0).toLong())
        }
        return CastResult.Ok
    }

    private fun blast(context: CastContext, kick: Boolean) {
        val player = context.player
        val eye = player.eyeLocation
        val forward = eye.direction
        val range = context.param("range", 6.0)
        val spread = tan(Math.toRadians(context.param("spread", 35.0) / 2))
        val totals = HashMap<LivingEntity, Double>()
        repeat(context.paramInt("pellets", 8)) {
            val direction = forward.clone().add(Vector(jitter(spread), jitter(spread), jitter(spread))).normalize()
            val length = player.world.rayTraceBlocks(eye, direction, range, FluidCollisionMode.NEVER, true)?.hitPosition?.distance(eye.toVector()) ?: range
            val hit = player.world.rayTraceEntities(eye, direction, length, 0.25) { it != player && it is LivingEntity && !it.isDead && it != player.vehicle }
            val target = hit?.hitEntity as? LivingEntity
            val reach = hit?.hitPosition?.distance(eye.toVector()) ?: length
            if (target != null) totals[target] = (totals[target] ?: 0.0) + context.param("damage", 1.2) * (1 + context.param("close-bonus", 0.5) * (1 - reach / range))
            player.world.spawnParticle(Particle.SMOKE, eye.clone().add(direction.clone().multiply(reach)), 1, 0.0, 0.0, 0.0, 0.0)
        }
        val push = context.param("knockback", 0.6)
        totals.forEach { (target, damage) ->
            context.services.damage.deal(player, target, damage, DamageKind.PROJECTILE, ignoreInvulnerability = true)
            target.velocity = target.location.toVector().subtract(player.location.toVector()).setY(0).normalize().multiply(push).setY(0.25)
        }
        if (kick) player.velocity = forward.clone().setY(0).normalize().multiply(-context.param("recoil", 3.0) * 0.15).setY(0.25)
        player.world.spawnParticle(Particle.LARGE_SMOKE, eye.clone().add(forward.clone().multiply(1.0)), 6, 0.1, 0.1, 0.1, 0.02)
        player.world.playSound(player.location, Sound.ENTITY_GENERIC_EXPLODE, 0.7f, 1.6f)
    }

    private fun jitter(spread: Double) = Random.nextDouble(-spread, spread)
}
