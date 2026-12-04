package lineage.px.classes.gold_experience

import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.model.StandFollower
import org.bukkit.entity.EntityType

// Gold Experience punches life into the ground where Giorno aims: frogs that bounce back any damage they take.
// Ladybug Brooch (keystone): reflected damage also heals Giorno.
class LifeGiving(private val stand: String, private val life: LifeCreatures) : Ability("life_giving", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val spot = Zones.aimed(context, context.param("range", 12.0))
        if (!spot.block.type.isAir && spot.clone().add(0.0, 1.0, 0.0).block.type.isSolid) return CastResult.Fail("classes.gold_experience.no-spot")
        context.services.stands.show(player, stand, 15, StandFollower.Anchor.FRONT, "punch")
        val count = context.paramInt("count", 1).coerceAtLeast(1)
        repeat(count) { i ->
            val at = spot.clone().add((i - (count - 1) / 2.0) * 1.2, 0.2, 0.0)
            life.spawn(player, at, EntityType.FROG, context.ticks("lifetime", 12.0), context.param("reflect", 1.0), context.param("lifesteal", 0.0))
        }
        return CastResult.Ok
    }
}
