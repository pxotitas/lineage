package lineage.px.bosses.kars

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import lineage.px.bosses.core.Steering
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.Player

// Kars marks a straight line and cuts through it, hitting everyone on the way.
class BladeDash : Move("blade_dash", 160, range = 12.0) {
    override fun use(boss: Boss, target: Player) {
        val from = boss.body.location
        val direction = target.location.toVector().subtract(from.toVector()).setY(0).normalize()
        boss.busy(22)
        boss.line(from.clone().add(0.0, 0.2, 0.0), direction, 10.0, 16, Color.fromRGB(240, 240, 255)) {
            val end = Steering.ground(from.clone().add(direction.clone().multiply(10.0)))
            boss.around(from, 11.0).filter { Fx.onLine(it, from, direction, 10.0, 1.4) }.forEach { boss.hit(it, 8.0) }
            Fx.dust(Fx.line(from.clone().add(0.0, 1.0, 0.0), end.clone().add(0.0, 1.0, 0.0)), Color.WHITE, 1.2f)
            boss.teleport(end)
            from.world.playSound(from, Sound.ITEM_TRIDENT_RIPTIDE_1, 1f, 1.4f)
        }
    }
}
