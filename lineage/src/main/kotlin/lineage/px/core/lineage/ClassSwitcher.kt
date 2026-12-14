package lineage.px.core.lineage

import lineage.px.core.data.PlayerDataStore
import org.bukkit.entity.Player

class ClassSwitcher(
    private val classes: ClassService,
    private val registry: ClassRegistry,
    private val data: PlayerDataStore,
    private val star: RebirthStar,
) {
    enum class Result { DONE, UNKNOWN, LOCKED, NEEDS_STAR }

    fun switch(player: Player, id: String): Result {
        val next = registry[id] ?: return Result.UNKNOWN
        next.requiresUnlock?.let { if (it !in data[player].unlocks) return Result.LOCKED }
        val paid = classes.current(player)?.let { it.id != FREE && it.id != id } ?: false
        if (paid && !star.has(player)) return Result.NEEDS_STAR
        if (!classes.select(player, id)) return Result.LOCKED
        if (paid) star.consume(player)
        return Result.DONE
    }

    private companion object {
        const val FREE = "training"
    }
}
