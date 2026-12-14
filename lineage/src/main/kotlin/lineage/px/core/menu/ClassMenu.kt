package lineage.px.core.menu

import lineage.px.core.lineage.ClassSwitcher
import org.bukkit.Sound
import org.bukkit.entity.Player

class ClassMenu(viewer: Player, private val kit: MenuKit) : Menu(viewer, 6, kit.messages.text(viewer, "menu.classes.title")) {
    override fun draw() {
        val m = kit.messages
        val entry = kit.data[viewer]
        kit.registry.all.filter { it.id != "training" || entry.lineageId == null }.sortedBy { m.className(viewer, it.id) }.take(45).forEachIndexed { index, lineage ->
            val locked = lineage.requiresUnlock?.let { it !in entry.unlocks } ?: false
            val current = entry.lineageId == lineage.id
            val snapshot = entry.snapshots[lineage.id]
            val lore = buildList {
                add(m.text(viewer, "classes.${lineage.id}.summary"))
                snapshot?.let { add(m.text(viewer, "menu.classes.saved", "level" to it.level.toString())) }
                add(m.text(viewer, when {
                    current -> "menu.classes.current"
                    locked -> "menu.classes.locked"
                    else -> "menu.classes.pick"
                }))
            }
            set(index, Items.icon(lineage.icon, m.text(viewer, "menu.classes.name", "class" to m.className(viewer, lineage.id)), lore, glow = current)) {
                if (current || locked) return@set
                when (kit.switcher.switch(viewer, lineage.id)) {
                    ClassSwitcher.Result.DONE -> {
                        viewer.playSound(viewer.location, Sound.BLOCK_BEACON_ACTIVATE, 0.6f, 1.4f)
                        m.send(viewer, "command.selected", "class" to m.className(viewer, lineage.id))
                        viewer.closeInventory()
                    }
                    ClassSwitcher.Result.NEEDS_STAR -> m.send(viewer, "command.needs-star")
                    else -> Unit
                }
            }
        }
        set(49, Items.icon(org.bukkit.Material.ARROW, m.text(viewer, "menu.back"))) { MainMenu(viewer, kit).open() }
        fill()
    }
}
