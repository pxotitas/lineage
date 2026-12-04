package lineage.px.bosses.kira

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import lineage.px.bosses.core.Steering
import org.bukkit.Color
import org.bukkit.entity.Player
import kotlin.math.cos
import kotlin.math.sin

// Bombs in a ring around Kira, for anyone who gets too close.
class BombField : Move("bomb_field", 200, range = 7.0) {
    override fun use(boss: Boss, target: Player) {
        val center = boss.body.location
        boss.busy(20)
        boss.shout("click", 24.0)
        repeat(5) { i ->
            val angle = Math.PI * 2 * i / 5
            val spot = Steering.ground(center.clone().add(cos(angle) * 4.0, 0.0, sin(angle) * 4.0))
            boss.circle(spot, 2.2, 26 + i * 3, Color.fromRGB(230, 120, 200)) {
                Fx.blast(spot, 2.2)
                boss.around(spot, 2.2).forEach { boss.hit(it, 7.0) }
            }
        }
    }
}
