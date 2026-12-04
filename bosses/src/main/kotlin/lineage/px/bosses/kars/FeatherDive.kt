package lineage.px.bosses.kars

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import lineage.px.bosses.core.Steering
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player
import org.bukkit.util.Vector

// Ultimate Lifeform only: he flies up and dives onto the marked spot.
class FeatherDive : Move("feather_dive", 180, range = 20.0, phase = 1, weight = 2) {
    override fun use(boss: Boss, target: Player) {
        val spot = Steering.ground(target.location)
        boss.busy(34)
        boss.body.velocity = Vector(0.0, 1.4, 0.0)
        boss.body.world.spawnParticle(Particle.CLOUD, boss.body.location, 30, 0.6, 0.2, 0.6, 0.05)
        boss.circle(spot, 3.5, 28, Color.fromRGB(255, 250, 220)) {
            boss.teleport(spot)
            Fx.blast(spot, 3.5)
            boss.around(spot, 3.5).forEach {
                boss.hit(it, 12.0)
                it.velocity = it.location.toVector().subtract(spot.toVector()).setY(0).normalize().multiply(0.8).setY(0.7)
            }
            spot.world.playSound(spot, Sound.ENTITY_PHANTOM_SWOOP, 1.2f, 0.8f)
        }
    }
}
