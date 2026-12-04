package lineage.px.classes.november_rain

import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Sound

// A storm over a wide area: everything inside is weighed down and swept outward by the flood.
// With November Rain (keystone) the storm follows Jodio.
class NovemberStorm(private val owner: NovemberRainClass) : Ability("november_storm", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val fixed = player.location
        val follow = context.has("storm_follows")
        val interval = 10
        Zones.run(context, { if (follow) player.location else fixed }, context.param("radius", 10.0), context.ticks("duration", 6.0), interval,
            draw = { center, r -> owner.rain(center, r, 30) }) { inside, center ->
            owner.foes(player, inside).forEach {
                owner.drops(context, it, context.param("damage", 2.0))
                context.services.status.apply(it, StatusType.HEAVY, interval + 5, player)
                context.services.status.apply(it, StatusType.SLOW, interval + 5, player, context.param("slow", 0.4))
                val away = it.location.toVector().subtract(center.toVector()).setY(0)
                if (away.lengthSquared() > 0.01) it.velocity = it.velocity.add(away.normalize().multiply(context.param("flow", 0.3)))
            }
        }
        player.world.playSound(player.location, Sound.ENTITY_LIGHTNING_BOLT_THUNDER, 0.8f, 0.6f)
        context.services.messages.actionBar(player, "classes.november_rain.shout.storm")
        return CastResult.Ok
    }
}
