package lineage.px.bosses.diavolo

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.Player

// A heavy King Crimson chop in front of Diavolo.
class Chop : Move("chop", 80, range = 4.5) {
    override fun use(boss: Boss, target: Player) {
        val origin = boss.body.location
        val direction = target.location.toVector().subtract(origin.toVector()).setY(0).normalize()
        boss.busy(16)
        boss.cone(origin, direction, 3.8, 80.0, 12, Color.fromRGB(200, 30, 50)) {
            boss.stand?.front(10, "punch")
            boss.around(origin, 4.2).filter { Fx.inCone(it, origin, direction, 3.8, 80.0) }.forEach { boss.hit(it, 10.0) }
            origin.world.playSound(origin, Sound.ENTITY_IRON_GOLEM_ATTACK, 1.2f, 0.8f)
        }
    }
}
