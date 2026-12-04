package lineage.px.core.tree

import org.bukkit.Material

class NodeDef(
    val id: String,
    val branch: String,
    val tier: Int,
    val column: Int,
    val maxRank: Int,
    val cost: Int,
    val requires: List<String>,
    val group: String?,
    val icon: Material,
    val names: Map<String, String>,
    val modifiers: List<Modifier>,
)
