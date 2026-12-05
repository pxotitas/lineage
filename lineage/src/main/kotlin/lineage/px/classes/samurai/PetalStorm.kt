package lineage.px.classes.samurai

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Particle
import org.bukkit.Sound

// Petals gather around the samurai, then a full spin cuts and slows everyone close. Hanami heals a little per enemy hit.
class PetalStorm : Ability("petal_storm", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 4.0)
        val windup = context.paramInt("windup-ticks", 6).coerceAtLeast(1)
        var age = 0
        context.services.vfx.particles.animate(windup) { progress ->
            if (!player.isOnline || player.isDead) return@animate
            context.services.vfx.particles.draw(Shapes.ring(player.location.add(0.0, 0.3 + progress, 0.0), radius * (1 - progress * 0.5), 12), Particle.CHERRY_LEAVES)
            if (++age == windup) spin(context, radius)
        }
        player.world.playSound(player.location, Sound.BLOCK_CHERRY_LEAVES_BREAK, 1f, 0.8f)
        return CastResult.Ok
    }

    private fun spin(context: CastContext, radius: Double) {
        val player = context.player
        val heal = if (context.has("hanami")) context.param("hanami-heal", 1.0) else 0.0
        Targeting.radius(player.location, radius, player).forEach { target ->
            if (!context.services.damage.deal(player, target, context.param("damage", 5.0))) return@forEach
            context.services.status.apply(target, StatusType.SLOW, context.ticks("slow-duration", 1.5), player, context.param("slow", 0.4))
            if (heal > 0) player.heal(heal)
        }
        context.services.vfx.particles.draw(Shapes.ring(player.location.add(0.0, 1.0, 0.0), radius, 24), Particle.SWEEP_ATTACK)
        player.world.playSound(player.location, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 1f, 0.9f)
    }
}
