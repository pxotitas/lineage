package lineage.px.classes.catch_the_rainbow

import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.combat.Targeting
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Sound

// Drops frozen around whoever stands there: they can't move until the rain lets go.
class BindingDrops(private val owner: CatchTheRainbowClass) : Ability("binding_drops", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val at = Zones.aimed(context, context.param("range", 12.0))
        val radius = context.param("radius", 2.5)
        val power = owner.power(player)
        owner.drops(Shapes.sphere(at.clone().add(0.0, 1.0, 0.0), radius, 60))
        owner.foes(player, Targeting.radius(at, radius, player)).forEach {
            context.services.status.apply(it, StatusType.ROOT, (context.ticks("root", 1.5) * power).toInt(), player)
            context.services.damage.deal(player, it, context.param("damage", 1.0) * power, DamageKind.MAGIC)
        }
        at.world.playSound(at, Sound.BLOCK_AMETHYST_BLOCK_CHIME, 1f, 1.4f)
        return CastResult.Ok
    }
}
