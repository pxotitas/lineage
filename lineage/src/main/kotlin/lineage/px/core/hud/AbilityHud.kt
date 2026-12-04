package lineage.px.core.hud

import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.Cooldowns
import lineage.px.core.lineage.ClassService
import lineage.px.core.locale.Messages
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.plugin.Plugin

// The action bar: each slot's cooldown (or a ready dot), then the class's own segment and any extra segments.
class AbilityHud(
    plugin: Plugin,
    private val classes: ClassService,
    private val cooldowns: Cooldowns,
    private val messages: Messages,
    private val segments: List<HudSegment>,
) {
    init {
        plugin.server.scheduler.runTaskTimer(plugin, Runnable {
            plugin.server.onlinePlayers.forEach { player ->
                if (messages.actionBarRecently(player, 30)) return@forEach
                val lineage = classes.current(player) ?: return@forEach
                val parts = mutableListOf<Component>()
                AbilitySlot.entries.forEach { slot ->
                    val ability = lineage.ability(player, slot) ?: return@forEach
                    val remaining = cooldowns.remaining(player.uniqueId, ability.id)
                    parts += if (remaining > 0) {
                        Component.text("%.0f".format(Math.ceil(remaining / 20.0)), NamedTextColor.GRAY)
                    } else {
                        Component.text("●", NamedTextColor.GREEN)
                    }
                }
                lineage.hud(player)?.let(parts::add)
                segments.forEach { segment -> segment.render(player)?.let(parts::add) }
                player.sendActionBar(Component.join(net.kyori.adventure.text.JoinConfiguration.separator(Component.text("  ")), parts))
            }
        }, 10L, 10L)
    }
}
