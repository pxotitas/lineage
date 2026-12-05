package lineage.px.core.data

import org.bukkit.configuration.file.YamlConfiguration
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.event.player.PlayerQuitEvent
import org.bukkit.plugin.Plugin
import java.io.File
import java.util.UUID

// One YAML file per player in players/. Loaded on join, saved on quit, every five minutes and on shutdown.
class PlayerDataStore(private val plugin: Plugin) : Listener {
    private val cache = HashMap<UUID, PlayerData>()
    private val folder = File(plugin.dataFolder, "players")

    init {
        plugin.server.scheduler.runTaskTimer(plugin, Runnable { saveAll(plugin.server.onlinePlayers) }, AUTOSAVE, AUTOSAVE)
    }

    operator fun get(player: Player): PlayerData = cache.getOrPut(player.uniqueId) { load(player.uniqueId) }

    fun save(player: Player) {
        val data = cache[player.uniqueId] ?: return
        folder.mkdirs()
        PlayerDataCodec.write(data).save(File(folder, "${player.uniqueId}.yml"))
    }

    fun saveAll(players: Collection<Player>) = players.forEach(::save)

    @EventHandler(priority = EventPriority.LOWEST)
    fun onJoin(event: PlayerJoinEvent) {
        cache[event.player.uniqueId] = load(event.player.uniqueId)
    }

    @EventHandler(priority = EventPriority.MONITOR)
    fun onQuit(event: PlayerQuitEvent) {
        save(event.player)
        plugin.server.scheduler.runTask(plugin, Runnable { if (!event.player.isOnline) cache.remove(event.player.uniqueId) })
    }

    private fun load(id: UUID): PlayerData {
        val file = File(folder, "$id.yml")
        return if (file.exists()) PlayerDataCodec.read(YamlConfiguration.loadConfiguration(file)) else PlayerData()
    }

    private companion object {
        const val AUTOSAVE = 20L * 60 * 5
    }
}
