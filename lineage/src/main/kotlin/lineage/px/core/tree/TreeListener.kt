package lineage.px.core.tree

import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.event.player.PlayerQuitEvent
import org.bukkit.event.player.PlayerRespawnEvent
import org.bukkit.plugin.Plugin

class TreeListener(private val plugin: Plugin, private val tree: TreeService) : Listener {
    @EventHandler(priority = EventPriority.LOW)
    fun onJoin(event: PlayerJoinEvent) = tree.refresh(event.player)

    @EventHandler
    fun onRespawn(event: PlayerRespawnEvent) {
        plugin.server.scheduler.runTask(plugin, Runnable { if (event.player.isOnline) tree.refresh(event.player) })
    }

    @EventHandler(priority = EventPriority.MONITOR)
    fun onQuit(event: PlayerQuitEvent) = tree.forget(event.player)
}
