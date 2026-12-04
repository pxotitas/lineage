package lineage.px.core.lineage

import lineage.px.core.ability.Cooldowns
import lineage.px.core.data.ClassSnapshot
import lineage.px.core.data.PlayerDataStore
import lineage.px.core.tree.TreeService
import org.bukkit.entity.Player

// Picking and dropping a lineage. Progress of the class being left is kept in a snapshot.
class ClassService(
    private val data: PlayerDataStore,
    private val classes: ClassRegistry,
    private val tree: TreeService,
    private val cooldowns: Cooldowns,
) {
    fun current(player: Player): LineageClass? = data[player].lineageId?.let(classes::get)

    fun select(player: Player, id: String): Boolean {
        val next = classes[id] ?: return false
        next.requiresUnlock?.let { if (it !in data[player].unlocks) return false }
        val entry = data[player]
        current(player)?.let { old ->
            old.onDeselect(player)
            entry.snapshots[old.id] = ClassSnapshot(entry.level, entry.xp, HashMap(entry.ranks))
        }
        val snapshot = entry.snapshots.remove(id)
        entry.lineageId = id
        entry.level = snapshot?.level ?: 1
        entry.xp = snapshot?.xp ?: 0
        entry.ranks.clear()
        snapshot?.ranks?.let(entry.ranks::putAll)
        cooldowns.clear(player.uniqueId)
        tree.refresh(player)
        next.onSelect(player)
        return true
    }

    fun clear(player: Player) {
        val entry = data[player]
        current(player)?.let { old ->
            old.onDeselect(player)
            entry.snapshots[old.id] = ClassSnapshot(entry.level, entry.xp, HashMap(entry.ranks))
        }
        entry.lineageId = null
        entry.ranks.clear()
        cooldowns.clear(player.uniqueId)
        tree.refresh(player)
    }
}
