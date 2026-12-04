package lineage.px.bosses

import lineage.px.api.LineageApi
import org.bukkit.plugin.java.JavaPlugin

class BossesPlugin : JavaPlugin() {
    lateinit var lineage: LineageApi
        private set

    override fun onEnable() {
        lineage = server.servicesManager.load(LineageApi::class.java) ?: run {
            logger.severe("Lineage API not found; disabling.")
            server.pluginManager.disablePlugin(this)
            return
        }
    }
}
