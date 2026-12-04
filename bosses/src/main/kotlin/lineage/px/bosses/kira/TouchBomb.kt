package lineage.px.bosses.kira

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import lineage.px.bosses.core.Steering
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.Player

// Killer Queen has touched the ground under the target: the click comes soon after the warning.
class TouchBomb : Move("touch_bomb", 90, range = 16.0) {
    override fun use(boss: Boss, target: Player) {
        val spot = Steering.ground(target.location)
        boss.busy(10)
        boss.stand?.front(10, "punch")
        spot.world.playSound(spot, Sound.BLOCK_STONE_BUTTON_CLICK_ON, 1.2f, 1.5f)
        boss.circle(spot, 2.5, 32, Color.fromRGB(230, 120, 200)) {
            Fx.blast(spot, 2.5)
            boss.around(spot, 2.5).forEach { boss.hit(it, 10.0) }
        }
    }
}
