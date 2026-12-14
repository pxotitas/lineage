package lineage.px.bosses.weather

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player

class Gust : Move("gust", 70, range = 5.5, weight = 3) {
    override fun use(boss: Boss, target: Player) {
        val origin = boss.body.location
        val direction = target.location.toVector().subtract(origin.toVector()).setY(0).normalize()
        boss.busy(14)
        boss.cone(origin, direction, 5.0, 70.0, 10, Color.fromRGB(190, 220, 240)) {
            origin.world.spawnParticle(Particle.CLOUD, origin.clone().add(direction.clone().multiply(2.5)).add(0.0, 1.0, 0.0), 40, 1.2, 0.5, 1.2, 0.1)
            origin.world.playSound(origin, Sound.ENTITY_BREEZE_WIND_BURST, 1f, 1f)
            boss.around(origin, 5.5).filter { Fx.inCone(it, origin, direction, 5.0, 70.0) }.forEach {
                if (Sky.hit(boss, it, 5.0)) it.velocity = direction.clone().multiply(1.0).setY(0.5)
            }
        }
    }
}
