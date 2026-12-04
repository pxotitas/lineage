package lineage.px.core.menu

import lineage.px.core.tree.Modifier
import lineage.px.core.tree.NodeDef
import lineage.px.core.tree.TreeLogic
import net.kyori.adventure.text.Component
import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.entity.Player

// One branch at a time: tiers as rows 1-5, the node's column as the column. Click buys a rank.
class TreeMenu(viewer: Player, private val kit: MenuKit, private val classId: String, private var branchIndex: Int) :
    Menu(viewer, 6, kit.messages.text(viewer, "menu.tree.title", "class" to kit.messages.className(viewer, classId))) {

    override fun draw() {
        val m = kit.messages
        val def = kit.tree.def(classId)
        val entry = kit.data[viewer]
        val branch = def.branches.getOrNull(branchIndex) ?: return
        set(0, Items.icon(Material.EXPERIENCE_BOTTLE, m.text(viewer, "menu.tree.points", "points" to kit.tree.pointsLeft(viewer).toString())))
        def.branches.forEachIndexed { index, id ->
            val slot = 2 + index * 2
            set(slot, Items.icon(def.branchIcons[id] ?: Material.BOOK, m.text(viewer, "classes.$classId.tree.branches.$id"), glow = index == branchIndex)) {
                branchIndex = index
                redraw()
            }
        }
        set(8, Items.icon(Material.ARROW, m.text(viewer, "menu.back"))) { MainMenu(viewer, kit).open() }
        def.branch(branch).forEach { node ->
            val rank = entry.ranks[node.id] ?: 0
            val refusal = TreeLogic.refusal(def, kit.tree.rules(), entry.ranks, entry.level, node)
            val material = if (rank == 0 && refusal != null) Material.GRAY_DYE else node.icon
            set(node.tier * 9 + node.column, Items.icon(material, name(node), lore(node, rank, refusal), glow = rank > 0, amount = rank.coerceAtLeast(1))) {
                val reason = kit.tree.buy(viewer, node.id)
                if (reason == null) viewer.playSound(viewer.location, Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.6f, 1.3f)
                else m.actionBar(viewer, reason)
                redraw()
            }
        }
        fill()
    }

    private fun name(node: NodeDef): Component {
        val locale = kit.messages.locale(viewer)
        val label = node.names[locale] ?: node.names["en-US"] ?: node.id
        return kit.messages.text(viewer, if (node.group != null) "menu.tree.keystone" else "menu.tree.node", "name" to label)
    }

    private fun lore(node: NodeDef, rank: Int, refusal: String?): List<Component> {
        val m = kit.messages
        val locale = m.locale(viewer)
        return buildList {
            add(m.text(viewer, "menu.tree.rank", "rank" to rank.toString(), "max" to node.maxRank.toString(), "cost" to node.cost.toString()))
            node.modifiers.forEach { modifier ->
                add(when (modifier) {
                    is Modifier.AbilityParam -> m.text(viewer, "menu.tree.param",
                        "value" to signed(if (modifier.add != 0.0) modifier.add else modifier.percent) + if (modifier.add == 0.0) "%" else "",
                        "param" to (m.raw(locale, "params.${modifier.param}") ?: modifier.param),
                        "ability" to if (modifier.ability == "passive") m.plain(viewer, "menu.tree.passive") else m.abilityName(viewer, classId, modifier.ability))
                    is Modifier.Stat -> m.text(viewer, "menu.tree.stat", "value" to signed(modifier.add), "stat" to (m.raw(locale, "stats.${modifier.kind.key}") ?: modifier.kind.key))
                })
            }
            m.raw(locale, "classes.$classId.tree.nodes.${node.id}.description")?.let { add(m.render(locale, "classes.$classId.tree.nodes.${node.id}.description")) }
            add(Component.empty())
            add(when {
                rank >= node.maxRank -> m.text(viewer, "menu.tree.owned")
                refusal == null -> m.text(viewer, "menu.tree.buy")
                else -> m.text(viewer, refusal)
            })
        }
    }

    private fun signed(value: Double): String {
        val text = if (value == value.toLong().toDouble()) value.toLong().toString() else "%.2f".format(value).trimEnd('0').trimEnd('.')
        return if (value > 0) "+$text" else text
    }
}
