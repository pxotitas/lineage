package lineage.px.core.ability

import org.bukkit.Bukkit
import java.util.UUID

class Cooldowns {
    private val until = HashMap<UUID, HashMap<String, Int>>()

    fun remaining(player: UUID, ability: String): Int =
        ((until[player]?.get(ability) ?: 0) - Bukkit.getCurrentTick()).coerceAtLeast(0)

    fun start(player: UUID, ability: String, ticks: Int) {
        if (ticks <= 0) {
            until[player]?.remove(ability)
            return
        }
        until.getOrPut(player) { HashMap() }[ability] = Bukkit.getCurrentTick() + ticks
    }

    fun reduce(player: UUID, ability: String, ticks: Int) {
        val map = until[player] ?: return
        map[ability]?.let { map[ability] = it - ticks }
    }

    fun clear(player: UUID) {
        until.remove(player)
    }
}
