package lineage.px.bosses.weather

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.BossDef
import lineage.px.bosses.core.Move
import net.kyori.adventure.bossbar.BossBar
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageEvent

// Weather Report: lightning and gusts, a rain shield, and a rainbow that turns people into snails.
class WeatherBoss : BossDef("weather_report") {
    override val stand = "stand_weather_report"
    override val color = BossBar.Color.WHITE
    override val phases = listOf(0.5, 0.25)
    override val special = "rebirth_star"

    override fun moves(): List<Move> = listOf(Bolt(), Gust(), PureOxygen(), HeavyWeather())

    override fun onSpawn(boss: Boss) = boss.shout("spawn")

    override fun onHurt(boss: Boss, event: EntityDamageEvent, attacker: Player?) {
        if (Sky.raining(boss)) event.damage *= 0.7
    }
}
