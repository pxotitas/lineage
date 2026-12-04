package lineage.px.core.menu

import org.bukkit.Material
import org.bukkit.entity.Player

class MainMenu(viewer: Player, private val kit: MenuKit) : Menu(viewer, 3, kit.messages.text(viewer, "menu.main.title")) {
    override fun draw() {
        val m = kit.messages
        val entry = kit.data[viewer]
        val lineage = kit.classes.current(viewer)
        val info = if (lineage == null) {
            listOf(m.text(viewer, "menu.main.no-class"))
        } else {
            listOf(
                m.text(viewer, "menu.main.level", "level" to entry.level.toString()),
                m.text(viewer, "menu.main.xp", "xp" to entry.xp.toString(), "needed" to kit.needed(entry.level).toString()),
                m.text(viewer, "menu.main.points", "points" to kit.tree.pointsLeft(viewer).toString()),
            )
        }
        set(4, Items.icon(lineage?.icon ?: Material.BOOK, m.text(viewer, "menu.main.class", "class" to (lineage?.let { m.className(viewer, it.id) } ?: "—")), info))
        set(10, Items.icon(Material.ARMOR_STAND, m.text(viewer, "menu.main.choose"))) { ClassMenu(viewer, kit).open() }
        if (lineage != null) set(12, Items.icon(Material.OAK_SAPLING, m.text(viewer, "menu.main.tree"))) { TreeMenu(viewer, kit, lineage.id, 0).open() }
        set(14, Items.icon(Material.TRIPWIRE_HOOK, m.text(viewer, "menu.main.binds"))) { BindMenu(viewer, kit).open() }
        set(16, Items.icon(Material.WRITABLE_BOOK, m.text(viewer, "menu.main.language"))) { LanguageMenu(viewer, kit).open() }
        fill()
    }
}
