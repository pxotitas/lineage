package lineage.px.bosses.diego

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.Player

// A snap in front of Diego. Once he turns into a dinosaur the same bite reaches further.
class Bite(id: String = "bite", phase: Int = 0, private val length: Double = 3.0, range: Double = 3.6) :
    Move(id, if (phase > 0) 40 else 50, range = range, phase = phase, weight = 3) {
    override fun use(boss: Boss, target: Player) {
        val origin = boss.body.location
        val direction = target.location.toVector().subtract(origin.toVector()).setY(0).normalize()
        boss.busy(14)
        boss.cone(origin, direction, length, 60.0, 10, Color.fromRGB(200, 120, 40)) {
            boss.around(origin, length + 0.5).filter { Fx.inCone(it, origin, direction, length, 60.0) }.forEach { boss.hit(it, 9.0) }
            origin.world.playSound(origin, Sound.ENTITY_WOLF_GROWL, 1f, 0.7f)
        }
    }
}
