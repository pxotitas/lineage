package lineage.px.bosses.fugo

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.Player

class Fork(private val infection: Infection) : Move("fork", 50, range = 3.2, weight = 3) {
    override fun use(boss: Boss, target: Player) {
        val origin = boss.body.location
        val direction = target.location.toVector().subtract(origin.toVector()).setY(0).normalize()
        boss.busy(12)
        boss.cone(origin, direction, 2.5, 50.0, 8, Color.fromRGB(150, 60, 190)) {
            boss.around(origin, 3.0).filter { Fx.inCone(it, origin, direction, 2.5, 50.0) }.forEach {
                if (boss.hit(it, 6.0)) infection.add(boss, it)
            }
            origin.world.playSound(origin, Sound.ENTITY_SPIDER_HURT, 1f, 0.6f)
        }
    }
}
