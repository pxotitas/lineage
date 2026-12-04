package lineage.px.classes.common

import org.bukkit.Bukkit
import org.bukkit.entity.Entity
import java.util.UUID

// Who can't be touched by space-bending powers right now (Stone Free's Möbius strip against The Hand's erasing).
object Spatial {
    private val immune = HashMap<UUID, Int>()

    fun protect(entity: Entity, ticks: Int) {
        immune[entity.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    fun immune(entity: Entity): Boolean {
        val until = immune[entity.uniqueId] ?: return false
        if (until > Bukkit.getCurrentTick()) return true
        immune.remove(entity.uniqueId)
        return false
    }
}
