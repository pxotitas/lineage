package lineage.px.core.status

import java.util.UUID

// Hard crowd control on players gets shorter each time it lands within the window, down to immunity.
class DiminishingReturns(private val window: () -> Int, private val steps: () -> List<Double>) {
    private class Entry(var count: Int, var resetAt: Int)

    private val entries = HashMap<UUID, Entry>()

    fun scale(player: UUID, now: Int): Double {
        val entry = entries[player]?.takeIf { it.resetAt > now } ?: Entry(0, 0).also { entries[player] = it }
        val factor = steps().getOrElse(entry.count) { 0.0 }
        entry.count++
        entry.resetAt = now + window()
        return factor
    }

    fun forget(player: UUID) {
        entries.remove(player)
    }
}
