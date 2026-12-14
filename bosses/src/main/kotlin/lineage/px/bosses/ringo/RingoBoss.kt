package lineage.px.bosses.ringo

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.BossDef
import lineage.px.bosses.core.Move
import net.kyori.adventure.bossbar.BossBar
import org.bukkit.Location
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageEvent
import java.util.UUID

// Ringo Roadagain: fast revolver lines, and anyone who shoots him from afar pays for it.
class RingoBoss : BossDef("ringo") {
    override val stand = "stand_mandom"
    override val color = BossBar.Color.YELLOW
    override val phases = listOf(0.6, 0.25)
    override val special = "corpse_part"

    private val history = HashMap<UUID, ArrayDeque<Location>>()

    override fun moves(): List<Move> = listOf(QuickDraw(), PreciseShot(), Rewind(history), Ambush())

    override fun onSpawn(boss: Boss) = boss.shout("spawn")

    override fun onTick(boss: Boss) {
        if (boss.now % 20 != 0) return
        boss.nearby(40.0).forEach {
            val trail = history.getOrPut(it.uniqueId) { ArrayDeque() }
            trail.addLast(it.location)
            if (trail.size > 6) trail.removeFirst()
        }
    }

    override fun onHurt(boss: Boss, event: EntityDamageEvent, attacker: Player?) {
        Ambush.reveal(boss)
        if (attacker == null || attacker.world != boss.body.world) return
        if (attacker.location.distance(boss.body.location) <= DUEL_RANGE) return
        val key = "duel:${attacker.uniqueId}"
        if (boss.now < (boss.flags[key] as? Int ?: 0)) return
        boss.flags[key] = boss.now + 80
        boss.hit(attacker, 2.0)
    }

    override fun onRemove(boss: Boss) = history.clear()

    private companion object {
        const val DUEL_RANGE = 12.0
    }
}
