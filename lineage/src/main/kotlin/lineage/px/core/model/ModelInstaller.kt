package lineage.px.core.model

import org.bukkit.plugin.Plugin
import java.io.File

// Copies the bundled .bbmodel files into BetterModel's folder. If anything changed, BetterModel is reloaded once.
class ModelInstaller(private val plugin: Plugin) {
    fun install(models: List<String>) {
        val better = plugin.server.pluginManager.getPlugin("BetterModel") ?: return
        val folder = File(better.dataFolder, "models/lineage").apply { mkdirs() }
        var changed = false
        models.forEach { name ->
            val bytes = plugin.getResource("models/$name.bbmodel")?.use { it.readBytes() } ?: return@forEach
            val target = File(folder, "$name.bbmodel")
            if (target.exists() && target.readBytes().contentEquals(bytes)) return@forEach
            target.writeBytes(bytes)
            changed = true
        }
        if (changed) {
            plugin.logger.info("Installed Lineage models into BetterModel; reloading it.")
            plugin.server.scheduler.runTask(plugin, Runnable { plugin.server.dispatchCommand(plugin.server.consoleSender, "bettermodel reload") })
        }
    }
}
