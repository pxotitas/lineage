package lineage.px.core.progression

import org.bukkit.Bukkit
import java.util.UUID

// Who hurt each player in the last `window` ticks, and how much.
class DamageLedger(private val window: Int = 600) {
    private class Hit(val attacker: UUID, val amount: Double, val tick: Int)

    private val hits = HashMap<UUID, ArrayDeque<Hit>>()

    fun record(victim: UUID, attacker: UUID, amount: Double) {
        val now = Bukkit.getCurrentTick()
        val queue = hits.getOrPut(victim) { ArrayDeque() }
        while (queue.firstOrNull()?.let { it.tick <= now - window } == true) queue.removeFirst()
        queue.addLast(Hit(attacker, amount, now))
    }

    fun share(victim: UUID, attacker: UUID): Double {
        val now = Bukkit.getCurrentTick()
        val recent = hits[victim]?.filter { it.tick > now - window }.orEmpty()
        val total = recent.sumOf { it.amount }
        if (total <= 0) return 0.0
        return recent.filter { it.attacker == attacker }.sumOf { it.amount } / total
    }

    fun forget(victim: UUID) {
        hits.remove(victim)
    }
}
