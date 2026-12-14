package lineage.px.bosses.weather

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import lineage.px.bosses.core.Steering
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.entity.Player
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import kotlin.random.Random

// A patch of ground where the air runs out: damage, nausea and no breath.
class PureOxygen : Move("pure_oxygen", 320, range = 20.0, phase = 1) {
    override fun use(boss: Boss, target: Player) {
        val spot = Steering.ground(target.location)
        boss.busy(16)
        boss.circle(spot, 5.0, 12, Color.fromRGB(150, 200, 240)) { zone(boss, spot, 0) }
    }

    private fun zone(boss: Boss, spot: org.bukkit.Location, age: Int) {
        if (age >= 100 || !boss.alive) return
        val bubbles = List(10) {
            val angle = Random.nextDouble(0.0, Math.PI * 2)
            val distance = 5.0 * Math.sqrt(Random.nextDouble())
            spot.clone().add(Math.cos(angle) * distance, Random.nextDouble(0.1, 1.8), Math.sin(angle) * distance)
        }
        Fx.dust(bubbles, Color.fromRGB(190, 225, 245), 1.4f)
        spot.world.spawnParticle(Particle.BUBBLE_POP, spot.clone().add(0.0, 1.0, 0.0), 8, 2.0, 0.8, 2.0, 0.0)
        if (age % 20 == 0) boss.around(spot, 5.0).forEach {
            Sky.hit(boss, it, 3.0)
            it.addPotionEffect(PotionEffect(PotionEffectType.NAUSEA, 80, 0, false, true))
            it.remainingAir = 0
        }
        boss.ctx.later(4) { zone(boss, spot, age + 4) }
    }
}
