package lineage.px.classes.world

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.combat.Targeting
import lineage.px.core.status.StatusType
import org.bukkit.Particle
import org.bukkit.Sound

// DIO grabs the target by the neck and drinks: damage over a moment, all of it back as health.
class VampireDrain : Ability("vampire_drain", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("reach", 3.0), 0.7) ?: return CastResult.Fail("cast.no-target")
        val hits = context.paramInt("hits", 4)
        context.services.status.apply(target, StatusType.GRAB, hits * 10, player)
        var done = 0
        context.services.vfx.particles.animate(hits * 10) { _ ->
            if (done++ % 10 != 0 || !target.isValid || target.isDead) return@animate
            val amount = context.param("damage", 1.5)
            if (context.services.damage.deal(player, target, amount, DamageKind.MAGIC, ignoreInvulnerability = true)) player.heal(amount * context.param("lifesteal", 1.0))
            target.world.spawnParticle(Particle.DAMAGE_INDICATOR, target.location.add(0.0, 1.4, 0.0), 4, 0.2, 0.2, 0.2, 0.0)
        }
        player.world.playSound(player.location, Sound.ENTITY_GENERIC_DRINK, 1f, 0.6f)
        return CastResult.Ok
    }
}
