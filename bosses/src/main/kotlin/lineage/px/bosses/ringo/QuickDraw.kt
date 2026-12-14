package lineage.px.bosses.ringo

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Move
import org.bukkit.entity.Player

class QuickDraw : Move("quick_draw", 50, range = 20.0, weight = 3) {
    override fun use(boss: Boss, target: Player) {
        boss.busy(10)
        Shot.line(boss, target, 8, 7.0)
    }
}
