package lineage.px.classes.weather_report

import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.model.StandFollower
import lineage.px.core.status.StatusType
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.Sound
import java.util.UUID

// Rainbows everywhere. Whoever looks at them starts to believe they're a snail: crawling, unable to fight back.
// Total Heavy Weather (keystone): huge area, longer.
class HeavyWeather(private val owner: WeatherReportClass) : Ability("heavy_weather", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 14.0)
        val ticks = context.ticks("duration", 8.0)
        val snail = context.ticks("snail", 2.0)
        val turned = HashSet<UUID>()
        context.services.stands.show(player, WeatherReportClass.STAND, ticks, StandFollower.Anchor.SHOULDER, "summon")
        context.services.messages.actionBar(player, "classes.weather_report.shout.heavy")
        player.world.playSound(player.location, Sound.WEATHER_RAIN_ABOVE, 1.5f, 0.5f)
        Zones.run(context, { player.location }, radius, ticks, interval = 10, draw = { at, r -> rainbow(context, at, r) }) { inside, _ ->
            owner.foes(player, inside).forEach {
                context.services.status.apply(it, StatusType.SLOW, 15, player, context.param("slow", 0.5))
                context.services.damage.deal(player, it, context.param("damage", 0.5), DamageKind.MAGIC)
                if (turned.add(it.uniqueId)) context.services.status.apply(it, StatusType.SNAIL, snail, player)
                it.world.spawnParticle(Particle.ITEM_SLIME, it.location.add(0.0, 0.3, 0.0), 4, 0.3, 0.1, 0.3, 0.0)
            }
        }
        return CastResult.Ok
    }

    private fun rainbow(context: CastContext, at: Location, radius: Double) {
        COLORS.forEachIndexed { i, color ->
            val ring = (0..24).map { step ->
                val angle = Math.PI * step / 24
                at.clone().add(Math.cos(angle) * (radius - i * 0.4), 3 + Math.sin(angle) * (radius / 2 - i * 0.4), 0.0)
            }
            context.services.vfx.particles.dust(ring, color, 1.4f)
        }
    }

    private companion object {
        val COLORS = listOf(Color.RED, Color.ORANGE, Color.YELLOW, Color.LIME, Color.AQUA, Color.BLUE, Color.PURPLE)
    }
}
