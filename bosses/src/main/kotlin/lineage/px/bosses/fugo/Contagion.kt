package lineage.px.bosses.fugo

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import org.bukkit.Color
import org.bukkit.entity.Player

// Anyone carrying two charges passes the virus to everyone within six blocks.
class Contagion(private val infection: Infection) : Move("contagion", 300, range = 30.0, phase = 1) {
    override fun use(boss: Boss, target: Player) {
        val players = boss.nearby(30.0)
        val carriers = players.filter { infection.count(boss, it) >= 2 }
        if (carriers.isEmpty()) return
        boss.busy(24)
        boss.shout("contagion", 30.0)
        val links = carriers.flatMap { from -> players.filter { it != from && it.location.distance(from.location) <= 6.0 }.map { from to it } }
        links.forEach { (from, to) -> Fx.dust(Fx.line(from.eyeLocation, to.eyeLocation), Color.fromRGB(150, 60, 190), 1.2f) }
        boss.later(20) {
            links.filter { (from, to) -> boss.fair(from) && boss.fair(to) && from.location.distance(to.location) <= 6.0 }.forEach { (_, to) ->
                if (boss.hit(to, 5.0)) infection.add(boss, to)
            }
        }
    }
}
