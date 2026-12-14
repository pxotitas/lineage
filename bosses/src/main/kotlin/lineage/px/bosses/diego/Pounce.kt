package lineage.px.bosses.diego

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import lineage.px.bosses.core.Steering
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.Player

// Diego leaps at the nearest player and lands on the marked circle.
class Pounce : Move("pounce", 120, range = 12.0, weight = 2) {
    override fun use(boss: Boss, target: Player) {
        val near = boss.nearby(12.0).minByOrNull { it.location.distanceSquared(boss.body.location) } ?: target
        val spot = Steering.ground(near.location)
        boss.busy(20)
        boss.face(spot)
        boss.body.velocity = spot.toVector().subtract(boss.body.location.toVector()).setY(0).normalize().multiply(0.5).setY(0.5)
        boss.circle(spot, 3.0, 16, Color.fromRGB(200, 120, 40)) {
            boss.teleport(spot)
            Fx.blast(spot, 3.0)
            boss.around(spot, 3.0).forEach {
                if (boss.hit(it, 8.0)) boss.status(it, "SLOW", 40, 0.4)
            }
            spot.world.playSound(spot, Sound.ENTITY_RAVAGER_ROAR, 1f, 1.4f)
        }
    }
}
