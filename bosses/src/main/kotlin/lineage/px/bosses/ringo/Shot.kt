package lineage.px.bosses.ringo

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.Player

object Shot {
    fun line(boss: Boss, target: Player, ticks: Int, damage: Double, length: Double = 20.0, width: Double = 0.9) {
        val from = boss.body.eyeLocation.subtract(0.0, 0.3, 0.0)
        val direction = target.location.toVector().subtract(from.toVector()).setY(0)
        if (direction.lengthSquared() < 1.0E-4) return
        direction.normalize()
        boss.line(from, direction, length, ticks, Color.fromRGB(220, 170, 60)) {
            boss.around(from, length + 1).filter { Fx.onLine(it, from, direction, length, width) }
                .minByOrNull { it.location.distanceSquared(from) }?.let { boss.hit(it, damage) }
            from.world.playSound(from, Sound.ENTITY_GENERIC_EXPLODE, 0.5f, 2f)
        }
    }
}
