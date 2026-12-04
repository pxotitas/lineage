package lineage.px.classes.catch_the_rainbow

import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.status.StatusType
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.Sound
import java.util.UUID

// All the rain around Blackmore stops in midair. Moving through it cuts. If the rain stops, so does the storm.
class StillStorm(private val owner: CatchTheRainbowClass) : Ability("still_storm", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val center = player.location
        val radius = context.param("radius", 10.0)
        val rained = owner.raining(player)
        val power = owner.power(player)
        val last = HashMap<UUID, Location>()
        var stopped = false
        context.services.messages.actionBar(player, "classes.catch_the_rainbow.shout.storm")
        player.world.playSound(center, Sound.WEATHER_RAIN_ABOVE, 1.5f, 0.6f)
        Zones.run(context, { center.takeUnless { stopped } }, radius, context.ticks("duration", 7.0),
            draw = { at, r -> at.world.spawnParticle(Particle.DRIPPING_WATER, at.clone().add(0.0, 2.0, 0.0), 40, r / 2, 1.2, r / 2, 0.0) },
        ) { inside, _ ->
            if (rained && !player.world.hasStorm()) {
                stopped = true
                context.services.messages.actionBar(player, "classes.catch_the_rainbow.shout.dry")
                return@run
            }
            owner.foes(player, inside).forEach {
                val before = last.put(it.uniqueId, it.location)
                context.services.status.apply(it, StatusType.SLOW, 15, player, context.param("slow", 0.3))
                if (before != null && before.world == it.world && before.distanceSquared(it.location) > 0.25) {
                    context.services.damage.deal(player, it, context.param("damage", 1.0) * power, DamageKind.MAGIC)
                    context.services.bleed.apply(player, it, context.param("bleed", 0.5) * power, 2)
                }
            }
        }
        return CastResult.Ok
    }
}
