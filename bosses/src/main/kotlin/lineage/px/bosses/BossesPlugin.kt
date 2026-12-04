package lineage.px.bosses

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents
import lineage.px.api.LineageApi
import lineage.px.bosses.core.BossCommand
import lineage.px.bosses.core.BossContext
import lineage.px.bosses.core.BossManager
import lineage.px.bosses.core.BossSettings
import lineage.px.bosses.core.Lang
import lineage.px.bosses.core.NaturalSpawner
import org.bukkit.configuration.file.YamlConfiguration
import org.bukkit.plugin.java.JavaPlugin
import java.io.File

class BossesPlugin : JavaPlugin() {
    lateinit var lineage: LineageApi
        private set
    private lateinit var settings: BossSettings
    private var manager: BossManager? = null

    override fun onEnable() {
        lineage = server.servicesManager.load(LineageApi::class.java) ?: run {
            logger.severe("Lineage API not found; disabling.")
            server.pluginManager.disablePlugin(this)
            return
        }
        val file = File(dataFolder, "bosses.yml")
        if (!file.exists()) saveResource("bosses.yml", false)
        settings = BossSettings.from(YamlConfiguration.loadConfiguration(file))
        val ctx = BossContext(this, lineage, Lang(this, lineage)) { settings }
        val manager = BossManager(ctx, BossRoster.create().associateBy { it.id }).also { this.manager = it }
        server.pluginManager.registerEvents(manager, this)
        NaturalSpawner(ctx, manager)
        lifecycleManager.registerEventHandler(LifecycleEvents.COMMANDS) { event ->
            event.registrar().register("lboss", "Lineage Bosses (admin)", BossCommand(manager))
        }
    }

    override fun onDisable() {
        manager?.clear()
    }
}
