package lineage.px.classes.spin

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.combat.Targeting
import org.bukkit.Material
import org.bukkit.Particle

// Act 2: the nail's hole keeps moving. It chases the target, tearing at them for a few seconds.
class GoldenHole(private val owner: SpinClass) : Ability("golden_hole", AbilitySlot.PRIMARY_2) {
    override fun check(context: CastContext): CastResult = when {
        owner.act(context.player) < 2 -> CastResult.Fail("classes.spin.need-act")
        owner.nails(context.player) < 2 -> CastResult.Fail("classes.spin.no-nails")
        else -> CastResult.Ok
    }

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 20.0), 0.8) ?: return CastResult.Fail("cast.no-target")
        owner.spend(player, 2)
        var age = 0
        context.services.vfx.particles.animate(context.ticks("duration", 4.0)) { _ ->
            if (!target.isValid || target.isDead) return@animate
            target.world.spawnParticle(Particle.BLOCK, target.location.add(0.0, 0.05, 0.0), 6, 0.2, 0.0, 0.2, 0.0, Material.BLACK_CONCRETE.createBlockData())
            if (age++ % 10 == 0) context.services.damage.deal(player, target, context.param("damage", 1.5), DamageKind.MAGIC, ignoreInvulnerability = true)
        }
        return CastResult.Ok
    }
}
