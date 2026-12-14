package lineage.px.classes.herobrine

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity

// Lightning that only finds the Haunted. It lands where each one is standing when the sky finishes charging.
class Punishment(private val owner: HerobrineClass) : Ability("punishment", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        owner.unvanish(player)
        val targets = owner.hauntedAround(player, context.param("range", 20.0))
            .sortedBy { it.location.distanceSquared(player.location) }
            .take(context.paramInt("targets", 3))
        if (targets.isEmpty()) return CastResult.Fail("cast.no-target")
        val windup = context.paramInt("windup-ticks", 16)
        targets.forEach { target ->
            context.services.vfx.particles.animate(windup) {
                target.world.spawnParticle(Particle.END_ROD, target.location.add(0.0, 4.0, 0.0), 3, 0.1, 1.5, 0.1, 0.0)
                target.world.spawnParticle(Particle.CLOUD, target.location.add(0.0, 0.1, 0.0), 2, 0.5, 0.0, 0.5, 0.0)
            }
            strike(context, target, windup.toLong())
            if (owner.has(player, "double_bolt")) strike(context, target, windup + 10L)
        }
        player.world.playSound(player.location, Sound.ENTITY_LIGHTNING_BOLT_THUNDER, 0.6f, 1.6f)
        return CastResult.Ok
    }

    private fun strike(context: CastContext, target: LivingEntity, delay: Long) {
        val player = context.player
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!target.isValid || !player.isOnline) return@Runnable
            val at: Location = target.location
            at.world.strikeLightningEffect(at)
            context.services.damage.deal(player, target, context.param("damage", 8.0))
            at.world.spawnParticle(Particle.ELECTRIC_SPARK, at.clone().add(0.0, 1.0, 0.0), 25, 0.4, 0.8, 0.4, 0.2)
        }, delay)
    }
}
