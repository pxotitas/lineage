package lineage.px.bosses.diego

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import org.bukkit.Color
import org.bukkit.entity.Player

class Stomp : Move("stomp", 140, range = 7.0, phase = 2, weight = 2) {
    override fun use(boss: Boss, target: Player) {
        val spot = boss.body.location
        boss.busy(24)
        boss.circle(spot, 5.0, 20, Color.fromRGB(180, 60, 40)) {
            Fx.blast(spot, 5.0)
            boss.around(spot, 5.0).forEach {
                if (boss.hit(it, 10.0)) boss.status(it, "STUN", 20)
            }
        }
    }
}
