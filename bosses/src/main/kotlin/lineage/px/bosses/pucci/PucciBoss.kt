package lineage.px.bosses.pucci

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.BossDef
import lineage.px.bosses.core.Move
import net.kyori.adventure.bossbar.BossBar
import org.bukkit.Bukkit
import org.bukkit.Particle
import java.util.UUID

// Enrico Pucci. C-Moon bends gravity; at half health it becomes Made in Heaven: Pucci speeds up,
// his attacks come back twice as fast, everyone around is slowed and the sky spins overhead.
class PucciBoss : BossDef("pucci") {
    override val stand = "stand_c_moon"
    override val color = BossBar.Color.GREEN
    override val special = "stand_arrow"
    override val melee = 7.0

    private val sky = HashSet<UUID>()

    override fun moves(): List<Move> = listOf(GravityFlip(), GravityPull(), AfterimageRush())

    override fun speed(boss: Boss): Double = if (boss.phase >= 1) 0.42 else speed

    override fun cooldownScale(boss: Boss): Double = if (boss.phase >= 1) 0.5 else 1.0

    override fun onSpawn(boss: Boss) = boss.shout("spawn")

    override fun onPhase(boss: Boss, phase: Int) {
        boss.shout("heaven", 64.0)
        boss.swapStand("stand_made_in_heaven")
        boss.body.world.spawnParticle(Particle.END_ROD, boss.body.location.add(0.0, 1.0, 0.0), 150, 1.5, 2.0, 1.5, 0.2)
    }

    override fun onTick(boss: Boss) {
        if (boss.phase < 1) return
        val inside = boss.nearby(24.0)
        sky.removeAll { id -> inside.none { it.uniqueId == id }.also { left -> if (left) Bukkit.getPlayer(id)?.resetPlayerTime() } }
        inside.forEach { player ->
            sky += player.uniqueId
            player.setPlayerTime(player.playerTime + 300, false)
            if (boss.now % 10 == 0) boss.status(player, "SLOW", 15, 0.35)
        }
    }

    override fun onRemove(boss: Boss) {
        sky.forEach { Bukkit.getPlayer(it)?.resetPlayerTime() }
        sky.clear()
    }
}
