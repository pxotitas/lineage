package lineage.px.bosses.ringo

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Move
import org.bukkit.Particle
import org.bukkit.entity.Player

// Ringo vanishes in smoke and waits. A hit or someone getting close reveals him with two quick shots.
class Ambush : Move("ambush", 500, range = 30.0, phase = 2) {
    override fun use(boss: Boss, target: Player) {
        val end = boss.now + 100
        boss.flags[KEY] = end
        boss.busy(8)
        boss.body.isInvisible = true
        smoke(boss)
        watch(boss, end)
    }

    private fun watch(boss: Boss, end: Int) {
        boss.later(4) {
            if (!boss.flags.containsKey(KEY)) return@later
            if (boss.now >= end || boss.nearby(3.0).isNotEmpty()) reveal(boss) else {
                boss.busy(8)
                watch(boss, end)
            }
        }
    }

    private fun smoke(boss: Boss) =
        boss.body.world.spawnParticle(Particle.LARGE_SMOKE, boss.body.location.add(0.0, 1.0, 0.0), 40, 0.4, 0.8, 0.4, 0.02)

    companion object {
        const val KEY = "ambush"

        fun reveal(boss: Boss) {
            if (boss.flags.remove(KEY) == null) return
            boss.body.isInvisible = false
            boss.body.world.spawnParticle(Particle.LARGE_SMOKE, boss.body.location.add(0.0, 1.0, 0.0), 40, 0.4, 0.8, 0.4, 0.02)
            val target = boss.target ?: boss.nearby(30.0).firstOrNull() ?: return
            boss.busy(20)
            Shot.line(boss, target, 4, 7.0)
            boss.later(8) { if (boss.fair(target)) Shot.line(boss, target, 4, 7.0) }
        }
    }
}
