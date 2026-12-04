package lineage.px.core.progression

import java.util.UUID

// Hunting the same victim again only pays after a cooldown (real time, survives quick relogs).
class HuntLedger(private val cooldownMillis: Long = 30 * 60 * 1000L) {
    private val last = HashMap<Pair<UUID, UUID>, Long>()

    fun allowed(hunter: UUID, victim: UUID): Boolean {
        val now = System.currentTimeMillis()
        val key = hunter to victim
        if ((last[key] ?: 0L) + cooldownMillis > now) return false
        last[key] = now
        return true
    }
}
