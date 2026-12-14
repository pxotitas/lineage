package lineage.px.bosses.fugo

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Move
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player

// Six capsules split open around Fugo. The cloud is huge, and he suffers inside it too.
class ViralOutbreak(private val infection: Infection) : Move("viral_outbreak", 700, range = 16.0, phase = 2) {
    override fun use(boss: Boss, target: Player) {
        val spot = boss.body.location
        boss.busy(34)
        boss.shout("outbreak", 40.0)
        repeat(6) { i ->
            val angle = Math.PI * 2 * i / 6
            val at = spot.clone().add(Math.cos(angle) * 4.0, 1.5, Math.sin(angle) * 4.0)
            spot.world.spawnParticle(Particle.WITCH, at, 25, 0.3, 0.3, 0.3, 0.02)
        }
        boss.circle(spot, 12.0, 30, Color.fromRGB(150, 60, 190)) {
            spot.world.playSound(spot, Sound.ENTITY_GENERIC_EXPLODE, 0.8f, 0.5f)
            Cloud.spawn(boss, infection, spot, 12.0, 160, 3.0, charge = true, drain = 0.015)
        }
    }
}
