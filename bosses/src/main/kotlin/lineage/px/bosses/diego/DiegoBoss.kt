package lineage.px.bosses.diego

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.BossDef
import lineage.px.bosses.core.Move
import net.kyori.adventure.bossbar.BossBar
import org.bukkit.Particle
import org.bukkit.attribute.Attribute

// Diego Brando: bites and leaps, faster against the wounded; later raptors and a dinosaur form.
class DiegoBoss : BossDef("diego") {
    override val stand = "stand_the_world"
    override val color = BossBar.Color.GREEN
    override val phases = listOf(0.6, 0.3)
    override val special = "corpse_part"
    override val melee = 7.0

    override fun moves(): List<Move> = listOf(Bite(), Bite("tyrant_bite", 2, 4.5, 4.8), Pounce(), Brood(), Stomp())

    override fun speed(boss: Boss): Double {
        val victim = boss.target ?: return speed
        val max = victim.getAttribute(Attribute.MAX_HEALTH)?.value ?: 20.0
        return if (victim.health < max * 0.3) speed * 1.3 else speed
    }

    override fun onSpawn(boss: Boss) = boss.shout("spawn")

    override fun onPhase(boss: Boss, phase: Int) {
        if (phase < 2) return
        boss.shout("dinosaur", 64.0)
        boss.body.getAttribute(Attribute.SCALE)?.baseValue = 1.5
        boss.body.world.spawnParticle(Particle.CAMPFIRE_COSY_SMOKE, boss.body.location.add(0.0, 1.0, 0.0), 40, 0.8, 1.0, 0.8, 0.02)
    }

    override fun onRemove(boss: Boss) = Brood.clear(boss)
}
