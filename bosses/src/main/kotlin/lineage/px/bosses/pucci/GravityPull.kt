package lineage.px.bosses.pucci

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.Player

// Pucci becomes the center of gravity: everyone close is dragged to him and crushed. Get out of the ring in time.
class GravityPull : Move("gravity_pull", 220, range = 12.0) {
    override fun use(boss: Boss, target: Player) {
        val center = boss.body.location
        boss.busy(40)
        boss.circle(center, 12.0, 24, Color.fromRGB(60, 160, 80)) {
            val caught = boss.around(center, 12.0)
            caught.forEach { it.velocity = center.toVector().subtract(it.location.toVector()).multiply(0.22).setY(0.3) }
            center.world.playSound(center, Sound.BLOCK_PORTAL_TRIGGER, 0.8f, 1.6f)
            boss.later(14) {
                Fx.blast(center, 3.0)
                boss.around(center, 3.5).forEach { boss.hit(it, 8.0) }
            }
        }
    }
}
