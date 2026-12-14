package lineage.px.bosses.weather

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Move
import lineage.px.bosses.core.Steering
import org.bukkit.Color
import org.bukkit.entity.Player

class Bolt : Move("bolt", 80, range = 24.0, weight = 3) {
    override fun use(boss: Boss, target: Player) {
        val spot = Steering.ground(target.location)
        boss.busy(12)
        boss.stand?.front(10, "punch")
        boss.circle(spot, 1.5, 20, Color.fromRGB(240, 230, 120)) {
            spot.world.strikeLightningEffect(spot)
            boss.around(spot, 1.5).forEach { Sky.hit(boss, it, 9.0) }
        }
    }
}
