package lineage.px.bosses.fugo

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Move
import lineage.px.bosses.core.Steering
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player

// A purple capsule lobbed at the target: it bursts into a virus cloud that charges whoever stays inside.
class Capsule(private val infection: Infection) : Move("capsule", 140, range = 20.0, weight = 2) {
    override fun use(boss: Boss, target: Player) {
        val spot = Steering.ground(target.location)
        boss.busy(14)
        boss.stand?.front(10, "punch")
        spot.world.spawnParticle(Particle.WITCH, spot.clone().add(0.0, 3.0, 0.0), 20, 0.2, 0.2, 0.2, 0.0)
        boss.circle(spot, 4.0, 20, Color.fromRGB(150, 60, 190)) {
            spot.world.playSound(spot, Sound.BLOCK_GLASS_BREAK, 1f, 0.6f)
            Cloud.spawn(boss, infection, spot, 4.0, 100, 2.0, charge = true)
        }
    }
}
