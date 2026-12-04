package lineage.px.classes.november_rain

import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Sound
import org.bukkit.entity.Player
import java.util.UUID

// A heavy shower in one spot: steady damage, a strong slow, and anyone flying is brought down.
// The Mechanism (keystone) lets Jodio place a second shower before the cooldown starts.
class HeavyRain(private val owner: NovemberRainClass) : Ability("heavy_rain", AbilitySlot.PRIMARY_2) {
    private val armed = HashSet<UUID>()

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val at = Zones.aimed(context, context.param("range", 12.0))
        val interval = 10
        Zones.run(context, { at }, context.param("radius", 3.0), context.ticks("duration", 4.0), interval, draw = { center, r -> owner.rain(center, r) }) { inside, _ ->
            owner.foes(player, inside).forEach {
                owner.drops(context, it, context.param("damage", 1.5))
                context.services.status.apply(it, StatusType.SLOW, interval + 5, player, context.param("slow", 0.5))
                if (it is Player && it.isGliding) it.isGliding = false
                if (!it.isOnGround) it.velocity = it.velocity.setY(-0.8)
            }
        }
        at.world.playSound(at, Sound.WEATHER_RAIN, 1.2f, 0.7f)
        if (context.has("mechanism") && armed.add(player.uniqueId)) return CastResult.Cooldown(10)
        armed.remove(player.uniqueId)
        return CastResult.Ok
    }
}
