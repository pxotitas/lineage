package lineage.px.bosses.ringo

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Move
import org.bukkit.entity.Player
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// The farthest player lights up for a second, then takes a heavy shot along that line.
class PreciseShot : Move("precise_shot", 160, range = 24.0) {
    override fun use(boss: Boss, target: Player) {
        val marked = boss.nearby(24.0).maxByOrNull { it.location.distanceSquared(boss.body.location) } ?: target
        boss.busy(24)
        marked.addPotionEffect(PotionEffect(PotionEffectType.GLOWING, 20, 0, false, false))
        Shot.line(boss, marked, 20, 12.0, 26.0, 0.8)
    }
}
