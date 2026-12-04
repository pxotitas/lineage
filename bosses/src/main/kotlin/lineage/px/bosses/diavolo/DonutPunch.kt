package lineage.px.bosses.diavolo

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.Player

// From half health: a straight punch that goes right through. Hard to heal from afterwards.
class DonutPunch : Move("donut_punch", 240, range = 6.0, phase = 1, weight = 2) {
    override fun use(boss: Boss, target: Player) {
        val from = boss.body.location
        val direction = target.location.toVector().subtract(from.toVector()).setY(0).normalize()
        boss.busy(26)
        boss.line(from.clone().add(0.0, 0.2, 0.0), direction, 5.5, 20, Color.fromRGB(150, 0, 20)) {
            boss.stand?.front(12, "punch")
            boss.around(from, 6.0).filter { Fx.onLine(it, from, direction, 5.5, 1.2) }.forEach {
                boss.hit(it, 16.0)
                boss.status(it, "ANTI_HEAL", 100)
            }
            from.world.playSound(from, Sound.ENTITY_PLAYER_ATTACK_CRIT, 1.5f, 0.5f)
        }
    }
}
