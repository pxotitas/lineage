package lineage.px.bosses.core

import io.papermc.paper.command.brigadier.BasicCommand
import io.papermc.paper.command.brigadier.CommandSourceStack
import net.kyori.adventure.text.Component
import org.bukkit.entity.Player

// /lboss spawn <id> | list | kill — admin only, for testing fights (bosses only spawn naturally otherwise).
class BossCommand(private val manager: BossManager) : BasicCommand {
    override fun execute(source: CommandSourceStack, args: Array<String>) {
        val sender = source.sender
        when (args.firstOrNull()) {
            "spawn" -> {
                val player = source.executor as? Player ?: sender as? Player ?: return
                val def = manager.defs[args.getOrNull(1)] ?: return sender.sendMessage(Component.text("bosses: ${manager.defs.keys.joinToString()}"))
                val at = player.location.add(player.location.direction.setY(0).normalize().multiply(6.0))
                if (manager.spawn(def, at) == null) sender.sendMessage(Component.text("${def.id} is missing from bosses.yml"))
            }
            "kill" -> manager.clear()
            else -> sender.sendMessage(Component.text(manager.alive.joinToString(prefix = "alive: ") { "${it.def.id} ${it.health.toInt()}hp" }))
        }
    }

    override fun suggest(source: CommandSourceStack, args: Array<String>): Collection<String> = when (args.size) {
        0, 1 -> listOf("spawn", "list", "kill")
        2 -> if (args[0] == "spawn") manager.defs.keys else emptyList()
        else -> emptyList()
    }

    override fun permission(): String = "lineage.bosses.admin"
}
