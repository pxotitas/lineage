package lineage.px.classes.samurai

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.vfx.Shapes
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import java.util.UUID

// Swallow reversal: a short lunge and an arc cut, then the blade comes back along the same arc. Caught by both, you bleed.
class TsubameGaeshi : Ability("tsubame_gaeshi", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val back = context.paramInt("return-ticks", 8).coerceAtLeast(1)
        player.velocity = player.location.direction.setY(0).normalize().multiply(context.param("lunge", 2.5) / 2.2)
        val first = HashSet<UUID>()
        var age = 0
        context.services.vfx.particles.animate(LUNGE + back) { _ ->
            if (!player.isOnline || player.isDead) return@animate
            age++
            if (age == LUNGE) slash(context, context.param("damage", 5.0)) { first += it.uniqueId }
            if (age == LUNGE + back) slash(context, context.param("return-damage", 4.0)) { target ->
                if (target.uniqueId in first) context.services.bleed.apply(player, target, context.param("bleed", 1.0), context.paramInt("bleed-hits", 3))
            }
        }
        return CastResult.Ok
    }

    private fun slash(context: CastContext, damage: Double, onHit: (LivingEntity) -> Unit) {
        val player = context.player
        val range = context.param("range", 3.5)
        val arc = context.param("arc", 110.0)
        Targeting.cone(player, range, arc).forEach { if (context.services.damage.deal(player, it, damage)) onHit(it) }
        val origin = player.location.add(0.0, 1.1, 0.0)
        context.services.vfx.particles.draw(Shapes.arc(origin, player.location.direction, range * 0.8, arc, 14), Particle.CHERRY_LEAVES)
        player.world.spawnParticle(Particle.SWEEP_ATTACK, origin.clone().add(player.location.direction.setY(0).normalize().multiply(1.5)), 2, 0.4, 0.1, 0.4, 0.0)
        player.world.playSound(player.location, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 1f, 1.3f)
    }

    private companion object {
        const val LUNGE = 3
    }
}
