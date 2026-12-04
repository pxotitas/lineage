package lineage.px.core.tree

// Everything a player's tree adds up to: ability numbers, owned ranks and stats.
class ResolvedModifiers(
    private val adds: Map<String, Double>,
    private val percents: Map<String, Double>,
    private val ranks: Map<String, Int>,
    private val stats: Map<StatKind, Double>,
) {
    fun param(ability: String, key: String, base: Double): Double {
        val id = "$ability.$key"
        return (base + (adds[id] ?: 0.0)) * (1 + (percents[id] ?: 0.0) / 100.0)
    }

    fun rank(node: String): Int = ranks[node] ?: 0

    fun stat(kind: StatKind): Double = stats[kind] ?: 0.0

    companion object {
        val EMPTY = ResolvedModifiers(emptyMap(), emptyMap(), emptyMap(), emptyMap())

        fun of(def: TreeDef, ranks: Map<String, Int>): ResolvedModifiers {
            val adds = HashMap<String, Double>()
            val percents = HashMap<String, Double>()
            val stats = HashMap<StatKind, Double>()
            def.baseStats.forEach { stats.merge(it.kind, it.add, Double::plus) }
            ranks.forEach { (id, rank) ->
                val node = def.nodes[id] ?: return@forEach
                node.modifiers.forEach { modifier ->
                    when (modifier) {
                        is Modifier.AbilityParam -> {
                            val key = "${modifier.ability}.${modifier.param}"
                            if (modifier.add != 0.0) adds.merge(key, modifier.add * rank, Double::plus)
                            if (modifier.percent != 0.0) percents.merge(key, modifier.percent * rank, Double::plus)
                        }
                        is Modifier.Stat -> stats.merge(modifier.kind, modifier.add * rank, Double::plus)
                    }
                }
            }
            return ResolvedModifiers(adds, percents, ranks.filterValues { it > 0 }, stats)
        }
    }
}
