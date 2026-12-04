package lineage.px

import lineage.px.classes.Roster
import lineage.px.core.locale.Messages
import lineage.px.core.tree.Modifier
import lineage.px.core.tree.TreeDef
import lineage.px.core.tree.TreeRules
import org.bukkit.configuration.file.YamlConfiguration
import java.io.InputStreamReader
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class ClassContentTest {
    private fun yaml(path: String): YamlConfiguration {
        val stream = assertNotNull(javaClass.classLoader.getResourceAsStream(path), "missing $path")
        return stream.use { YamlConfiguration.loadConfiguration(InputStreamReader(it, Charsets.UTF_8)) }
    }

    private val roster = Roster.create()

    @Test
    fun `every class has a clean yaml and tree`() {
        roster.forEach { lineage ->
            val problems = mutableListOf<String>()
            val def = TreeDef.parse(yaml("classes/${lineage.id}.yml"), problems)
            assertEquals(emptyList(), problems, lineage.id)
            def.nodes.values.forEach { node ->
                node.modifiers.filterIsInstance<Modifier.AbilityParam>().forEach { modifier ->
                    assertTrue(modifier.ability == "passive" || lineage.allAbilities.any { it.id == modifier.ability },
                        "${lineage.id}.${node.id} modifies unknown ability ${modifier.ability}")
                }
            }
        }
    }

    @Test
    fun `every class and ability has a name in every locale`() {
        Messages.LOCALES.forEach { locale ->
            val lang = yaml("lang/$locale.yml")
            roster.forEach { lineage ->
                assertTrue(lang.isString("classes.${lineage.id}.name"), "$locale: ${lineage.id} name")
                assertTrue(lang.isString("classes.${lineage.id}.summary"), "$locale: ${lineage.id} summary")
                lineage.allAbilities.forEach { ability ->
                    assertTrue(lang.isString("classes.${lineage.id}.abilities.${ability.id}.name"), "$locale: ${lineage.id}.${ability.id}")
                }
            }
        }
    }

    @Test
    fun `tree nodes have names in every locale`() {
        roster.filter { it.id != "training" }.forEach { lineage ->
            TreeDef.parse(yaml("classes/${lineage.id}.yml"), mutableListOf()).nodes.values.forEach { node ->
                Messages.LOCALES.forEach { locale -> assertTrue(node.names[locale]?.isNotBlank() == true, "${lineage.id}.${node.id} $locale") }
            }
        }
    }

    @Test
    fun `tree branches have names in every locale`() {
        Messages.LOCALES.forEach { locale ->
            val lang = yaml("lang/$locale.yml")
            roster.forEach { lineage ->
                TreeDef.parse(yaml("classes/${lineage.id}.yml"), mutableListOf()).branches.forEach { branch ->
                    assertTrue(lang.isString("classes.${lineage.id}.tree.branches.$branch"), "$locale: ${lineage.id}.$branch")
                }
            }
        }
    }

    @Test
    fun `active movesets never put two abilities in one slot`() {
        roster.forEach { lineage ->
            val slots = lineage.abilities.map { it.slot }
            assertEquals(slots.size, slots.toSet().size, "${lineage.id} base moveset")
        }
    }

    @Test
    fun `ability ids are unique inside a class`() {
        roster.forEach { lineage ->
            val ids = lineage.allAbilities.map { it.id }
            assertEquals(ids.size, ids.toSet().size, lineage.id)
        }
    }

    @Test
    fun `tree nodes never share a menu slot and every tier can be unlocked`() {
        val rules = TreeRules.from(yaml("tree.yml"))
        roster.forEach { lineage ->
            val def = TreeDef.parse(yaml("classes/${lineage.id}.yml"), mutableListOf())
            def.nodes.values.groupBy { Triple(it.branch, it.tier, it.column) }.forEach { (slot, nodes) ->
                assertEquals(1, nodes.size, "${lineage.id}: ${nodes.map { it.id }} share $slot")
            }
            def.branches.forEach { branch ->
                val nodes = def.branch(branch)
                (2..5).filter { tier -> nodes.any { it.tier == tier } }.forEach { tier ->
                    val below = nodes.filter { it.tier < tier && it.group == null }.sumOf { it.cost * it.maxRank }
                    assertTrue(below >= (tier - 1) * rules.tierGate, "${lineage.id}.$branch tier $tier is unreachable")
                }
            }
        }
    }

    @Test
    fun `non-training trees are full size`() {
        roster.filter { it.id != "training" }.forEach { lineage ->
            val size = TreeDef.parse(yaml("classes/${lineage.id}.yml"), mutableListOf()).nodes.size
            assertTrue(size in 35..45, "${lineage.id} has $size nodes")
        }
    }
}
