package lineage.px.classes.spin

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.combat.Targeting
import lineage.px.core.status.StatusType
import org.bukkit.Color
import org.bukkit.Sound

// Act 4: a nail with the Golden Rotation from horseback. The infinite rotation follows the target and never lets up.
class InfiniteRotation(private val owner: SpinClass) : Ability("infinite_rotation", AbilitySlot.ULTIMATE) {
    override fun check(context: CastContext): CastResult = when {
        owner.act(context.player) < 4 -> CastResult.Fail("classes.spin.need-act")
        !context.services.rotation.full(context.player) -> CastResult.Fail("classes.spin.need-rotation")
        context.services.mounts.riding(context.player) == null -> CastResult.Fail("classes.spin.need-horse")
        else -> CastResult.Ok
    }

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 30.0), 1.0) ?: return CastResult.Fail("cast.no-target")
        context.services.rotation.spend(player)
        val ticks = context.ticks("duration", 6.0)
        context.services.status.apply(target, StatusType.ANTI_HEAL, ticks, player)
        var age = 0
        context.services.vfx.particles.animate(ticks) { _ ->
            if (!target.isValid || target.isDead) return@animate
            context.services.vfx.particles.dust(lineage.px.core.vfx.Shapes.helix(target.location, 0.6, target.height, 2.0, 12), Color.fromRGB(255, 210, 60), 0.7f)
            if (age++ % 10 == 0) context.services.damage.deal(player, target, context.param("damage", 2.5), DamageKind.MAGIC, ignoreInvulnerability = true)
        }
        player.world.playSound(player.location, Sound.BLOCK_BEACON_POWER_SELECT, 1f, 0.6f)
        context.services.messages.actionBar(player, "classes.spin.shout.act4")
        return CastResult.Ok
    }
}
