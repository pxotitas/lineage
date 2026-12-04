package lineage.px.core.tree

import org.bukkit.Material
import org.bukkit.configuration.ConfigurationSection

class TreeDef(
    val branches: List<String>,
    val branchIcons: Map<String, Material>,
    val nodes: Map<String, NodeDef>,
    val baseStats: List<Modifier.Stat>,
) {
    fun branch(branch: String): List<NodeDef> = nodes.values.filter { it.branch == branch }

    companion object {
        val EMPTY = TreeDef(emptyList(), emptyMap(), emptyMap(), emptyList())

        fun parse(yaml: ConfigurationSection, problems: MutableList<String>): TreeDef {
            val stats = yaml.getMapList("stats").mapNotNull { Modifier.parse(it, problems, "stats") as? Modifier.Stat }
            val tree = yaml.getConfigurationSection("tree") ?: return TreeDef(emptyList(), emptyMap(), emptyMap(), stats)
            val branches = tree.getStringList("branches")
            val icons = tree.getConfigurationSection("branch-icons")?.let { section ->
                section.getKeys(false).associateWith { material(section.getString(it), problems, "branch-icons.$it") }
            }.orEmpty()
            val nodes = LinkedHashMap<String, NodeDef>()
            tree.getConfigurationSection("nodes")?.let { section ->
                section.getKeys(false).forEach { id ->
                    val node = section.getConfigurationSection(id) ?: return@forEach
                    nodes[id] = node(id, node, branches, problems)
                }
            }
            nodes.values.forEach { node ->
                node.requires.filter { it !in nodes }.forEach { problems += "${node.id}: requires unknown node $it" }
            }
            return TreeDef(branches, icons, nodes, stats)
        }

        private fun node(id: String, node: ConfigurationSection, branches: List<String>, problems: MutableList<String>): NodeDef {
            val branch = node.getString("branch").orEmpty()
            if (branch !in branches) problems += "$id: unknown branch $branch"
            val tier = node.getInt("tier", 1)
            if (tier !in 1..5) problems += "$id: tier $tier outside 1..5"
            val column = node.getInt("column", 4)
            if (column !in 0..8) problems += "$id: column $column outside 0..8"
            val names = node.getConfigurationSection("name")?.let { names -> names.getKeys(false).associateWith { names.getString(it).orEmpty() } }.orEmpty()
            val modifiers = node.getMapList("modifiers").mapNotNull { Modifier.parse(it, problems, id) }
            return NodeDef(
                id = id,
                branch = branch,
                tier = tier,
                column = column,
                maxRank = node.getInt("max", 1),
                cost = node.getInt("cost", 1),
                requires = node.getStringList("requires"),
                group = node.getString("group"),
                icon = material(node.getString("icon"), problems, id),
                names = names,
                modifiers = modifiers,
            )
        }

        private fun material(name: String?, problems: MutableList<String>, where: String): Material {
            val material = name?.let { Material.matchMaterial(it) }
            if (material == null) {
                problems += "$where: unknown item $name"
                return Material.BARRIER
            }
            return material
        }
    }
}
