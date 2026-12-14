package lineage.px.core.command

import io.papermc.paper.command.brigadier.BasicCommand
import io.papermc.paper.command.brigadier.CommandSourceStack
import lineage.px.core.lineage.ClassSwitcher
import lineage.px.core.locale.Messages
import lineage.px.core.menu.BindMenu
import lineage.px.core.menu.ClassMenu
import lineage.px.core.menu.MainMenu
import lineage.px.core.menu.MenuKit
import lineage.px.core.menu.TreeMenu
import org.bukkit.entity.Player

// /lineage [select <class> | tree | binds | lang <locale|auto> | reset | debug ...]
class LineageCommand(private val kit: MenuKit, private val debug: DebugCommand) : BasicCommand {
    override fun execute(source: CommandSourceStack, args: Array<String>) {
        if (args.firstOrNull() == "debug") {
            if (!source.sender.hasPermission("lineage.admin")) return
            debug.execute(source, args.drop(1))
            return
        }
        val player = source.executor as? Player ?: source.sender as? Player ?: return
        val m = kit.messages
        when (args.firstOrNull()) {
            null -> MainMenu(player, kit).open()
            "select" -> {
                val id = args.getOrNull(1) ?: return ClassMenu(player, kit).open()
                val lineage = kit.registry[id] ?: return m.send(player, "command.unknown-class", "class" to id)
                when (kit.switcher.switch(player, lineage.id)) {
                    ClassSwitcher.Result.DONE -> m.send(player, "command.selected", "class" to m.className(player, lineage.id))
                    ClassSwitcher.Result.NEEDS_STAR -> m.send(player, "command.needs-star")
                    else -> m.send(player, "command.locked", "class" to m.className(player, lineage.id))
                }
            }
            "tree" -> kit.classes.current(player)?.let { TreeMenu(player, kit, it.id, 0).open() } ?: m.send(player, "command.no-class")
            "binds" -> BindMenu(player, kit).open()
            "lang" -> {
                val locale = args.getOrNull(1)
                kit.data[player].locale = locale?.takeIf { it in Messages.LOCALES }
                m.send(player, "command.language")
            }
            "reset" -> {
                kit.tree.reset(player)
                m.send(player, "command.reset")
            }
            else -> m.send(player, "command.usage")
        }
    }

    override fun suggest(source: CommandSourceStack, args: Array<String>): Collection<String> = when (args.size) {
        0, 1 -> listOf("select", "tree", "binds", "lang", "reset") + if (source.sender.hasPermission("lineage.admin")) listOf("debug") else emptyList()
        2 -> when (args[0]) {
            "select" -> kit.registry.ids()
            "lang" -> Messages.LOCALES + "auto"
            "debug" -> debug.subcommands
            else -> emptyList()
        }
        else -> if (args[0] == "debug") debug.suggest(args.drop(1)) else emptyList()
    }.filter { it.startsWith(args.lastOrNull() ?: "", true) }
}
