package lineage.px.bosses.pucci

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import lineage.px.bosses.core.Steering
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.Player

// Made in Heaven only: three dashes through the target, each one marked an instant before.
class AfterimageRush : Move("afterimage_rush", 200, range = 14.0, phase = 1, weight = 2) {
    override fun use(boss: Boss, target: Player) {
        boss.busy(3 * GAP + 6)
        repeat(3) { i ->
            boss.later(i * GAP + 1) {
                val from = boss.body.location
                val direction = target.location.toVector().subtract(from.toVector()).setY(0)
                if (direction.lengthSquared() < 1.0E-4) return@later
                direction.normalize()
                boss.line(from.clone().add(0.0, 0.2, 0.0), direction, 9.0, 8, Color.fromRGB(240, 250, 255)) {
                    val end = Steering.ground(from.clone().add(direction.clone().multiply(9.0)))
                    boss.around(from, 10.0).filter { Fx.onLine(it, from, direction, 9.0, 1.2) }.forEach {
                        it.noDamageTicks = 0
                        boss.hit(it, 7.0)
                    }
                    Fx.dust(Fx.line(from.clone().add(0.0, 1.0, 0.0), end.clone().add(0.0, 1.0, 0.0)), Color.fromRGB(240, 250, 255), 1.1f)
                    boss.teleport(end)
                    from.world.playSound(from, Sound.ENTITY_BREEZE_WIND_BURST, 1f, 1.6f)
                }
            }
        }
    }

    private companion object {
        const val GAP = 14
    }
}
