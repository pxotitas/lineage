package lineage.px.bosses.valentine

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.Player

// A revolver shot along a marked line.
class Revolver : Move("revolver", 70, range = 20.0) {
    override fun use(boss: Boss, target: Player) {
        val from = boss.body.eyeLocation.subtract(0.0, 0.3, 0.0)
        val direction = target.location.toVector().subtract(from.toVector()).setY(0).normalize()
        boss.busy(14)
        boss.line(from, direction, 18.0, 12, Color.fromRGB(80, 110, 200)) {
            boss.around(from, 19.0).filter { Fx.onLine(it, from, direction, 18.0, 0.9) }.minByOrNull { it.location.distanceSquared(from) }?.let { boss.hit(it, 8.0) }
            from.world.playSound(from, Sound.ENTITY_GENERIC_EXPLODE, 0.5f, 2f)
        }
    }
}
