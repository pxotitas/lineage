package lineage.px.core.progression

import lineage.px.core.config.Settings
import lineage.px.core.data.PlayerDataStore
import lineage.px.core.lineage.ClassService
import lineage.px.core.locale.Messages
import org.bukkit.Sound
import org.bukkit.entity.Player

// Levels and XP of the current lineage. Every level gives tree points (see TreeRules).
class Progression(
    private val data: PlayerDataStore,
    private val classes: ClassService,
    private val settings: () -> Settings,
    private val messages: Messages,
) {
    // Extra XP from outside (Saint's Corpse); wired by the plugin.
    var multiplier: (Player) -> Double = { 1.0 }

    var onLevel: ((Player, Int) -> Unit)? = null

    fun needed(level: Int): Int = (100 + 35 * (level - 1) + 4 * (level - 1) * (level - 1))

    fun give(player: Player, amount: Int) {
        val entry = data[player]
        val lineage = classes.current(player) ?: return
        if (amount <= 0 || entry.level >= settings().maxLevel) return
        entry.xp += (amount * multiplier(player)).toInt().coerceAtLeast(1)
        while (entry.level < settings().maxLevel && entry.xp >= needed(entry.level)) {
            entry.xp -= needed(entry.level)
            entry.level++
            lineage.onLevelUp(player, entry.level)
            onLevel?.invoke(player, entry.level)
            player.playSound(player.location, Sound.ENTITY_PLAYER_LEVELUP, 0.7f, 1.2f)
            messages.send(player, "progression.level-up", "level" to entry.level.toString())
        }
        if (entry.level >= settings().maxLevel) entry.xp = 0
    }

    fun setLevel(player: Player, level: Int) {
        val entry = data[player]
        entry.level = level.coerceIn(1, settings().maxLevel)
        entry.xp = 0
    }
}
