package lineage.px.classes.d4c

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import org.bukkit.Particle
import org.bukkit.Sound

// D4C's chop. The first one on someone (the first napkin) hits harder.
class D4cStrike(private val owner: D4cClass) : Ability("d4c_strike", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        context.services.stands.show(player, D4cClass.STAND, 15, StandFollower.Anchor.FRONT, "punch")
        val target = Targeting.look(player, context.param("reach", 3.5), 0.7) ?: return CastResult.Fail("cast.no-target")
        context.services.damage.deal(player, target, context.param("damage", 5.0) * owner.napkin(player, target))
        target.world.spawnParticle(Particle.CRIT, target.location.add(0.0, 1.0, 0.0), 8, 0.3, 0.3, 0.3, 0.2)
        player.world.playSound(player.location, Sound.ENTITY_PLAYER_ATTACK_STRONG, 1f, 0.9f)
        return CastResult.Ok
    }
}
