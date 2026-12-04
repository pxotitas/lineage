package lineage.px.classes.november_rain

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.status.StatusType
import org.bukkit.Sound

// Concentrated drops on one target. Crushing Drops (keystone) also pins them down for a moment.
class HeavyDrop(private val owner: NovemberRainClass) : Ability("heavy_drop", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 14.0), 0.8) ?: return CastResult.Fail("cast.no-target")
        owner.rain(target.location, 0.6, 8)
        owner.drops(context, target, context.param("damage", 4.0))
        context.services.status.apply(target, StatusType.SLOW, context.ticks("slow-duration", 1.0), player, context.param("slow", 0.3))
        if (context.has("crushing_drops")) context.services.status.apply(target, StatusType.HEAVY, context.ticks("heavy", 1.0), player)
        target.world.playSound(target.location, Sound.WEATHER_RAIN_ABOVE, 1f, 1.6f)
        return CastResult.Ok
    }
}
