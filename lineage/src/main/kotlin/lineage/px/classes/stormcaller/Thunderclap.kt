package lineage.px.classes.stormcaller

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Particle
import org.bukkit.Sound

// A thunder shockwave around her: damage and knockback. Anyone wet or in water is stunned for a moment.
class Thunderclap(private val owner: StormcallerClass) : Ability("thunderclap", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 4.0)
        val windup = context.paramInt("windup-ticks", 6)
        context.services.vfx.particles.animate(windup) { _ ->
            player.world.spawnParticle(Particle.ELECTRIC_SPARK, player.location.add(0.0, 1.0, 0.0), 8, radius / 3, 0.5, radius / 3, 0.05)
        }
        player.world.playSound(player.location, Sound.BLOCK_RESPAWN_ANCHOR_CHARGE, 1f, 1.6f)
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!player.isOnline || player.isDead) return@Runnable
            val center = player.location
            Friends.foes(player, center, radius).forEach {
                context.services.damage.deal(player, it, context.param("damage", 5.0))
                val away = it.location.toVector().subtract(center.toVector()).setY(0)
                if (away.lengthSquared() > 0.01) it.velocity = away.normalize().multiply(context.param("push", 1.0)).setY(0.4)
                if (it.isInWaterOrRain) context.services.status.apply(it, StatusType.STUN, context.ticks("wet-stun", 0.4), player)
            }
            context.services.vfx.particles.animate(6) { progress ->
                Shapes.ring(center.clone().add(0.0, 0.5, 0.0), radius * progress, 32).forEach { it.world.spawnParticle(Particle.END_ROD, it, 1, 0.0, 0.0, 0.0, 0.0) }
            }
            center.world.playSound(center, Sound.ENTITY_LIGHTNING_BOLT_THUNDER, 0.7f, 1.4f)
        }, windup.toLong())
        owner.charge(player)
        return CastResult.Ok
    }
}
