package lineage.px.classes.common

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity

// A single close hit on whatever the player looks at: damage, optional push, a Stand punch, then the class's own extra.
// Numbers: reach, damage, knockback. `kind` is a lambda so DamageKind (registry-backed) isn't touched at class load.
open class Strike(
    id: String,
    slot: AbilitySlot,
    private val stand: String? = null,
    private val kind: (() -> DamageKind)? = null,
    private val onHit: (CastContext, LivingEntity) -> Unit = { _, _ -> },
) : Ability(id, slot) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        stand?.let { context.services.stands.show(player, it, 15, StandFollower.Anchor.FRONT, "punch") }
        val target = Targeting.look(player, context.param("reach", 3.5), 0.7) ?: return CastResult.Fail("cast.no-target")
        context.services.damage.deal(player, target, context.param("damage", 4.0), kind?.invoke() ?: DamageKind.PHYSICAL)
        val push = context.param("knockback", 0.0)
        if (push > 0) target.velocity = target.velocity.add(player.location.direction.setY(0).normalize().multiply(push).setY(0.2))
        target.world.spawnParticle(Particle.CRIT, target.location.add(0.0, target.height / 2, 0.0), 8, 0.3, 0.3, 0.3, 0.2)
        player.world.playSound(player.location, Sound.ENTITY_PLAYER_ATTACK_STRONG, 1f, 1f)
        onHit(context, target)
        return CastResult.Ok
    }
}
