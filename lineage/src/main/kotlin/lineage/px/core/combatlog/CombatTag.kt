package lineage.px.core.combatlog

import lineage.px.core.config.Settings
import lineage.px.core.hud.HudSegment
import lineage.px.core.locale.Messages
import net.kyori.adventure.text.Component
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import java.util.UUID

// Players who hit or were hit by another player recently. Logging out while tagged is punished.
class CombatTag(private val settings: () -> Settings, private val messages: Messages) : HudSegment {
    private val until = HashMap<UUID, Int>()

    fun tag(vararg players: Player) {
        val end = Bukkit.getCurrentTick() + settings().combatTagSeconds * 20
        players.forEach { until[it.uniqueId] = end }
    }

    fun tagged(player: Player): Boolean = remaining(player) > 0

    fun remaining(player: Player): Int = ((until[player.uniqueId] ?: 0) - Bukkit.getCurrentTick()).coerceAtLeast(0)

    fun clear(player: Player) {
        until.remove(player.uniqueId)
    }

    override fun render(player: Player): Component? {
        val left = remaining(player)
        if (left <= 0) return null
        return messages.text(player, "combat.hud", "seconds" to ((left + 19) / 20).toString())
    }
}
