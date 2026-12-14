package lineage.px.bosses.fugo

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import org.bukkit.Color
import org.bukkit.Location
import kotlin.random.Random

// A virus cloud. Under open sky in daytime it only lasts half as long.
object Cloud {
    fun spawn(boss: Boss, infection: Infection, center: Location, radius: Double, ticks: Int, damage: Double, charge: Boolean, drain: Double = 0.0) {
        val life = if (sunny(center)) ticks / 2 else ticks
        var age = 0
        fun step() {
            if (age >= life || !boss.alive) return
            Fx.dust(List((radius * 5).toInt().coerceAtLeast(8)) { point(center, radius) }, Color.fromRGB(150, 60, 190), 1.6f)
            if (age % 20 == 0) {
                boss.around(center, radius).forEach {
                    boss.hit(it, damage)
                    if (charge) infection.add(boss, it)
                }
                if (drain > 0 && boss.body.world == center.world && boss.body.location.distance(center) <= radius) {
                    boss.body.health = (boss.body.health - boss.maxHealth * drain).coerceAtLeast(1.0)
                }
            }
            age += 4
            boss.ctx.later(4) { step() }
        }
        step()
    }

    private fun sunny(at: Location): Boolean =
        at.world.time in 0..12000 && !at.world.hasStorm() && at.world.getHighestBlockYAt(at) <= at.blockY + 1

    private fun point(center: Location, radius: Double): Location {
        val angle = Random.nextDouble(0.0, Math.PI * 2)
        val distance = radius * Math.sqrt(Random.nextDouble())
        return center.clone().add(Math.cos(angle) * distance, Random.nextDouble(0.1, 1.6), Math.sin(angle) * distance)
    }
}
