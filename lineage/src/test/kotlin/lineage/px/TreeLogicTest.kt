package lineage.px

import lineage.px.core.tree.NodeDef
import lineage.px.core.tree.ResolvedModifiers
import lineage.px.core.tree.Modifier
import lineage.px.core.tree.TreeDef
import lineage.px.core.tree.TreeLogic
import lineage.px.core.tree.TreeRules
import org.bukkit.Material
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class TreeLogicTest {
    private fun node(id: String, tier: Int, column: Int, max: Int = 2, group: String? = null, modifiers: List<Modifier> = emptyList()) =
        NodeDef(id, "a", tier, column, max, 1, emptyList(), group, Material.STONE, emptyMap(), modifiers)

    private val def = TreeDef(listOf("a"), emptyMap(), listOf(
        node("t1", 1, 2, max = 3, modifiers = listOf(Modifier.AbilityParam("x", "damage", 1.0, 0.0))),
        node("t2", 2, 2, modifiers = listOf(Modifier.AbilityParam("x", "damage", 0.0, 50.0))),
        node("k1", 5, 3, max = 1, group = "keystone"),
        node("k2", 5, 5, max = 1, group = "keystone"),
    ).associateBy { it.id }, emptyList())

    private val rules = TreeRules(3, 1, 1, 0)

    @Test
    fun `tiers open after enough points below`() {
        assertEquals("tree.tier-locked", TreeLogic.refusal(def, rules, mapOf("t1" to 2), 10, def.nodes.getValue("t2")))
        assertNull(TreeLogic.refusal(def, rules, mapOf("t1" to 3), 10, def.nodes.getValue("t2")))
    }

    @Test
    fun `only one keystone per group`() {
        assertEquals("tree.group-taken", TreeLogic.refusal(def, TreeRules(0, 1, 1, 0), mapOf("k1" to 1), 10, def.nodes.getValue("k2")))
    }

    @Test
    fun `adds come before percents`() {
        val resolved = ResolvedModifiers.of(def, mapOf("t1" to 2, "t2" to 1))
        assertEquals((4.0 + 2.0) * 1.5, resolved.param("x", "damage", 4.0))
    }
}
