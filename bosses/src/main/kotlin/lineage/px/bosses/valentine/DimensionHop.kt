package lineage.px.bosses.valentine

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Move
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

// D4C: Valentine slips between two objects into another dimension and comes back somewhere else, bringing a copy.
// More copies from half health on.
class DimensionHop(private val clones: Clones) : Move("dimension_hop", 300, range = 20.0) {
    override fun use(boss: Boss, target: Player) {
        val body = boss.body
        boss.busy(HIDDEN + 6)
        boss.shout("dojyaaan", 32.0)
        body.world.spawnParticle(Particle.PORTAL, body.location.add(0.0, 1.0, 0.0), 80, 0.4, 0.8, 0.4, 0.6)
        body.world.playSound(body.location, Sound.BLOCK_PORTAL_TRAVEL, 0.4f, 1.8f)
        body.isInvisible = true
        body.isInvulnerable = true
        boss.later(HIDDEN) {
            val angle = Random.nextDouble(0.0, Math.PI * 2)
            boss.teleport(target.location.add(cos(angle) * 6, 0.0, sin(angle) * 6))
            body.isInvisible = false
            body.isInvulnerable = false
            repeat(if (boss.phase >= 1) 2 else 1) { i ->
                clones.spawn(boss, target.location.add(cos(angle + Math.PI + i) * 5, 0.0, sin(angle + Math.PI + i) * 5))
            }
            body.world.spawnParticle(Particle.PORTAL, body.location.add(0.0, 1.0, 0.0), 80, 0.4, 0.8, 0.4, 0.6)
        }
    }

    private companion object {
        const val HIDDEN = 30
    }
}
