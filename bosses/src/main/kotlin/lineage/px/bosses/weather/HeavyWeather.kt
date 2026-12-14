package lineage.px.bosses.weather

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Sound
import org.bukkit.entity.Player
import java.util.UUID

// A rainbow ring around him: whoever walks into it is slowed, burned by it and turned into a snail.
class HeavyWeather : Move("heavy_weather", 700, range = 14.0, phase = 2) {
    private val colors = listOf(
        Color.fromRGB(230, 60, 60), Color.fromRGB(240, 150, 50), Color.fromRGB(240, 220, 60),
        Color.fromRGB(70, 200, 90), Color.fromRGB(70, 130, 230), Color.fromRGB(150, 80, 210),
    )

    override fun use(boss: Boss, target: Player) {
        boss.busy(24)
        boss.shout("heavy_weather", 40.0)
        boss.body.world.playSound(boss.body.location, Sound.ENTITY_LIGHTNING_BOLT_THUNDER, 1f, 1.2f)
        run(boss, HashSet(), 0)
    }

    private fun run(boss: Boss, inside: MutableSet<UUID>, age: Int) {
        if (age >= 160 || !boss.alive) return
        val center = boss.body.location
        Fx.ring(center.clone().add(0.0, 0.2, 0.0), RADIUS, 48).withIndex().groupBy({ it.index % colors.size }, { it.value })
            .forEach { (i, points) -> Fx.dust(points, colors[i], 1.3f) }
        val now = boss.around(center, RADIUS)
        now.filter { it.uniqueId !in inside }.forEach {
            inside += it.uniqueId
            boss.status(it, "SNAIL", 40)
        }
        inside.retainAll(now.map { it.uniqueId }.toSet())
        if (age % 20 == 0) now.forEach {
            Sky.hit(boss, it, 4.0)
            boss.status(it, "SLOW", 40, 0.4)
        }
        boss.ctx.later(4) { run(boss, inside, age + 4) }
    }

    private companion object {
        const val RADIUS = 10.0
    }
}
