package lineage.px.core.menu

import lineage.px.core.binds.BindAction
import lineage.px.core.binds.Trigger
import org.bukkit.Material
import org.bukkit.entity.Player
import org.bukkit.event.inventory.ClickType

// Each action shows its trigger; left click cycles forward, right click back, shift click resets to the default.
class BindMenu(viewer: Player, private val kit: MenuKit) : Menu(viewer, 3, kit.messages.text(viewer, "menu.binds.title")) {
    override fun draw() {
        val m = kit.messages
        val entry = kit.data[viewer]
        val lineage = kit.classes.current(viewer)
        BindAction.entries.forEachIndexed { index, action ->
            val trigger = entry.trigger(action)
            val label = action.slot?.let { slot -> lineage?.ability(viewer, slot)?.let { m.abilityName(viewer, lineage.id, it.id) } }
            val name = m.text(viewer, "binds.action.${action.name.lowercase()}", "ability" to (label ?: "—"))
            val lore = listOf(
                m.text(viewer, "menu.binds.trigger", "trigger" to m.plain(viewer, "binds.trigger.${trigger.name.lowercase()}")),
                m.text(viewer, "menu.binds.help"),
            )
            set(10 + index, Items.icon(if (action.slot == null) Material.SHIELD else Material.BLAZE_ROD, name, lore)) { click ->
                val options = Trigger.entries
                entry.binds[action] = when {
                    click.isShiftClick -> action.defaultTrigger
                    click == ClickType.RIGHT -> options[(options.indexOf(trigger) - 1 + options.size) % options.size]
                    else -> options[(options.indexOf(trigger) + 1) % options.size]
                }
                redraw()
            }
        }
        set(22, Items.icon(Material.ARROW, m.text(viewer, "menu.back"))) { MainMenu(viewer, kit).open() }
        fill()
    }
}
