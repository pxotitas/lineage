package lineage.px.core.tree

// Pure rules for buying a node, so the menu and the tests agree. Returns a message key when the node can't be bought.
object TreeLogic {
    fun spent(def: TreeDef, ranks: Map<String, Int>): Int = ranks.entries.sumOf { (id, rank) -> (def.nodes[id]?.cost ?: 0) * rank }

    fun branchSpentBelow(def: TreeDef, ranks: Map<String, Int>, branch: String, tier: Int): Int =
        def.branch(branch).filter { it.tier < tier && it.group == null }.sumOf { it.cost * (ranks[it.id] ?: 0) }

    fun refusal(def: TreeDef, rules: TreeRules, ranks: Map<String, Int>, level: Int, node: NodeDef): String? {
        val rank = ranks[node.id] ?: 0
        if (rank >= node.maxRank) return "tree.maxed"
        if (rules.points(level) - spent(def, ranks) < node.cost) return "tree.no-points"
        if (node.requires.any { (ranks[it] ?: 0) <= 0 }) return "tree.requires"
        if (branchSpentBelow(def, ranks, node.branch, node.tier) < (node.tier - 1) * rules.tierGate) return "tree.tier-locked"
        if (node.group != null && def.nodes.values.any { it.group == node.group && it.id != node.id && (ranks[it.id] ?: 0) > 0 }) return "tree.group-taken"
        return null
    }
}
