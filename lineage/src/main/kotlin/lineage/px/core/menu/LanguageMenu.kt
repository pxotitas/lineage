package lineage.px.core.menu

import lineage.px.core.locale.Messages
import org.bukkit.Material
import org.bukkit.entity.Player

class LanguageMenu(viewer: Player, private val kit: MenuKit) : Menu(viewer, 3, kit.messages.text(viewer, "menu.language.title")) {
    override fun draw() {
        val m = kit.messages
        val chosen = kit.data[viewer].locale
        set(10, Items.icon(Material.COMPASS, m.text(viewer, "menu.language.auto"), glow = chosen == null)) {
            kit.data[viewer].locale = null
            MainMenu(viewer, kit).open()
        }
        Messages.LOCALES.forEachIndexed { index, locale ->
            set(12 + index * 2, Items.icon(Material.PAPER, m.render(locale, "menu.language.name"), glow = chosen == locale)) {
                kit.data[viewer].locale = locale
                MainMenu(viewer, kit).open()
            }
        }
        set(22, Items.icon(Material.ARROW, m.text(viewer, "menu.back"))) { MainMenu(viewer, kit).open() }
        fill()
    }
}
