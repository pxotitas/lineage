package lineage.px.bosses.pucci

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Move
import lineage.px.bosses.core.Steering
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.util.Vector
import org.bukkit.entity.Player

// Gravity turns upside down inside the circle: you fly up, then get slammed back to the ground.
class GravityFlip : Move("gravity_flip", 160, range = 16.0) {
    override fun use(boss: Boss, target: Player) {
        val spot = Steering.ground(target.location)
        boss.busy(24)
        boss.stand?.front(20, "punch")
        boss.circle(spot, 5.0, 22, Color.fromRGB(120, 220, 130)) {
            val caught = boss.around(spot, 5.0)
            caught.forEach { it.velocity = Vector(0.0, 1.3, 0.0) }
            spot.world.playSound(spot, Sound.ENTITY_SHULKER_BULLET_HIT, 1.2f, 0.6f)
            boss.later(16) {
                caught.forEach {
                    it.velocity = Vector(0.0, -2.0, 0.0)
                    boss.status(it, "HEAVY", 40)
                    boss.hit(it, 6.0)
                }
            }
        }
    }
}
