package lineage.px.bosses.core

import lineage.px.api.LineageApi
import org.bukkit.plugin.Plugin

class BossContext(val plugin: Plugin, val api: LineageApi, val lang: Lang, private val current: () -> BossSettings) {
    val settings: BossSettings get() = current()

    fun later(ticks: Long, action: () -> Unit) {
        plugin.server.scheduler.runTaskLater(plugin, Runnable(action), ticks.coerceAtLeast(1))
    }
}
