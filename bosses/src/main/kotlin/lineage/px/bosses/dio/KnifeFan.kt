package lineage.px.bosses.dio

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.Player
import org.bukkit.util.Vector

// Three lines of knives fanned toward the target.
class KnifeFan : Move("knife_fan", 100, range = 18.0) {
    override fun use(boss: Boss, target: Player) {
        val from = boss.body.eyeLocation.subtract(0.0, 0.4, 0.0)
        val aim = target.location.toVector().subtract(from.toVector()).setY(0).normalize()
        boss.busy(16)
        listOf(-20.0, 0.0, 20.0).forEach { degrees ->
            val direction = aim.clone().rotateAroundY(Math.toRadians(degrees))
            boss.line(from, direction, 16.0, 12, Color.fromRGB(200, 200, 210)) {
                boss.around(from, 17.0).filter { Fx.onLine(it, from, direction, 16.0, 1.0) }.forEach { boss.hit(it, 5.0) }
                Fx.dust(Fx.line(from, from.clone().add(direction.clone().multiply(16.0)), 0.6), Color.fromRGB(220, 220, 230), 0.7f)
            }
        }
        from.world.playSound(from, Sound.ITEM_TRIDENT_THROW, 1f, 1.6f)
    }

    private fun Vector.rotateAroundY(angle: Double): Vector = rotateAroundAxis(Vector(0, 1, 0), angle)
}
