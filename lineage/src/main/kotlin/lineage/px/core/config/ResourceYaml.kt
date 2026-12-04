package lineage.px.core.config

import org.bukkit.configuration.file.YamlConfiguration
import org.bukkit.plugin.Plugin
import java.io.File
import java.io.InputStreamReader

// A YAML file that ships inside the jar and can be overridden by a copy in the plugin folder.
object ResourceYaml {
    fun load(plugin: Plugin, path: String, copy: Boolean = true): YamlConfiguration {
        val file = File(plugin.dataFolder, path)
        if (copy && !file.exists() && plugin.getResource(path) != null) plugin.saveResource(path, false)
        val bundled = plugin.getResource(path)?.use { YamlConfiguration.loadConfiguration(InputStreamReader(it, Charsets.UTF_8)) }
        val yaml = if (file.exists()) YamlConfiguration.loadConfiguration(file) else YamlConfiguration()
        bundled?.let { yaml.setDefaults(it) }
        return yaml
    }
}
