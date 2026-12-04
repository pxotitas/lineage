package lineage.px.core.tree

import lineage.px.core.data.PlayerDataStore
import org.bukkit.entity.Player
import java.util.UUID

class TreeService(
    private val data: PlayerDataStore,
    private val applier: StatApplier,
    val rules: () -> TreeRules,
) {
    private val defs = HashMap<String, TreeDef>()
    private val cache = HashMap<UUID, ResolvedModifiers>()

    // Extra stats from outside the tree (Saint's Corpse); wired by the plugin.
    var bonus: (Player, StatKind) -> Double = { _, _ -> 0.0 }

    fun register(classId: String, def: TreeDef) {
        defs[classId] = def
        cache.clear()
    }

    fun def(classId: String): TreeDef = defs[classId] ?: TreeDef.EMPTY

    fun defOf(player: Player): TreeDef = data[player].lineageId?.let(::def) ?: TreeDef.EMPTY

    fun resolved(player: Player): ResolvedModifiers = cache.getOrPut(player.uniqueId) {
        val entry = data[player]
        entry.lineageId?.let { ResolvedModifiers.of(def(it), entry.ranks) } ?: ResolvedModifiers.EMPTY
    }

    fun stat(player: Player, kind: StatKind): Double = resolved(player).stat(kind) + bonus(player, kind)

    fun pointsLeft(player: Player): Int {
        val entry = data[player]
        return rules().points(entry.level) - TreeLogic.spent(defOf(player), entry.ranks)
    }

    // Buys one rank; returns null on success or the message key explaining why not.
    fun buy(player: Player, nodeId: String): String? {
        val def = defOf(player)
        val node = def.nodes[nodeId] ?: return "tree.unknown"
        val entry = data[player]
        TreeLogic.refusal(def, rules(), entry.ranks, entry.level, node)?.let { return it }
        entry.ranks[nodeId] = (entry.ranks[nodeId] ?: 0) + 1
        refresh(player)
        return null
    }

    fun reset(player: Player) {
        data[player].ranks.clear()
        refresh(player)
    }

    fun refresh(player: Player) {
        cache.remove(player.uniqueId)
        applier.apply(player) { stat(player, it) }
    }

    fun forget(player: Player) {
        cache.remove(player.uniqueId)
    }
}
