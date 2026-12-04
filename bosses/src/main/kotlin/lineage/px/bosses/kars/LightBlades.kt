package lineage.px.bosses.kars

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player

// A wide sweep of the shining blades in front of him.
class LightBlades : Move("light_blades", 120, range = 6.0) {
    override fun use(boss: Boss, target: Player) {
        val origin = boss.body.location
        val direction = target.location.toVector().subtract(origin.toVector()).setY(0).normalize()
        boss.busy(26)
        boss.cone(origin, direction, 6.0, 100.0, 20, Color.fromRGB(240, 240, 255)) {
            boss.body.swingMainHand()
            boss.around(origin, 6.5).filter { Fx.inCone(it, origin, direction, 6.0, 100.0) }.forEach {
                boss.hit(it, 9.0)
                boss.status(it, "SLOW", 40, 0.4)
            }
            origin.world.spawnParticle(Particle.SWEEP_ATTACK, origin.clone().add(direction.clone().multiply(2.0)).add(0.0, 1.0, 0.0), 6, 1.2, 0.3, 1.2)
            origin.world.playSound(origin, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 1.2f, 1.4f)
        }
    }
}
