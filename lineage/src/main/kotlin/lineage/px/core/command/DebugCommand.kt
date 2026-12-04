package lineage.px.core.command

import io.papermc.paper.command.brigadier.CommandSourceStack
import lineage.px.core.ability.Cooldowns
import lineage.px.core.data.PlayerDataStore
import lineage.px.core.lineage.ClassRegistry
import lineage.px.core.lineage.ClassService
import lineage.px.core.progression.Progression
import lineage.px.core.tree.TreeService
import net.kyori.adventure.text.Component
import org.bukkit.entity.Player

// Admin tools for testing classes. Extra subcommands (Saint's Corpse...) are added through `extra`.
class DebugCommand(
    private val data: PlayerDataStore,
    private val registry: ClassRegistry,
    private val classes: ClassService,
    private val tree: TreeService,
    private val progression: Progression,
    private val cooldowns: Cooldowns,
) {
    val extra = LinkedHashMap<String, (Player, List<String>) -> Unit>()

    val subcommands: List<String> get() = listOf("level", "xp", "class", "unlock", "lock", "cooldowns", "points") + extra.keys

    fun suggest(args: List<String>): List<String> = when (args.firstOrNull()) {
        "class" -> registry.ids().toList()
        "unlock", "lock" -> UNLOCKS
        else -> emptyList()
    }

    fun execute(source: CommandSourceStack, args: List<String>) {
        val player = source.executor as? Player ?: source.sender as? Player ?: return
        val value = args.getOrNull(1)
        when (args.firstOrNull()) {
            "level" -> value?.toIntOrNull()?.let { progression.setLevel(player, it); tree.refresh(player) }
            "xp" -> value?.toIntOrNull()?.let { progression.give(player, it) }
            "class" -> value?.let { id ->
                registry[id]?.requiresUnlock?.let { data[player].unlocks += it }
                classes.select(player, id)
            }
            "unlock" -> value?.let { data[player].unlocks += it }
            "lock" -> value?.let { data[player].unlocks -= it }
            "cooldowns" -> cooldowns.clear(player.uniqueId)
            "points" -> player.sendMessage(Component.text("points left: ${tree.pointsLeft(player)}"))
            else -> extra[args.firstOrNull()]?.invoke(player, args.drop(1)) ?: player.sendMessage(Component.text("debug: ${subcommands.joinToString()}"))
        }
    }

    private companion object {
        val UNLOCKS = listOf("love_train", "made_in_heaven", "giorno_requiem", "corpse_chosen")
    }
}
