package lineage.px.core.data

import lineage.px.core.binds.BindAction
import lineage.px.core.binds.Trigger
import org.bukkit.configuration.file.YamlConfiguration

object PlayerDataCodec {
    fun write(data: PlayerData): YamlConfiguration = YamlConfiguration().apply {
        set("lineage", data.lineageId)
        set("level", data.level)
        set("xp", data.xp)
        set("prestige", data.prestige)
        set("locale", data.locale)
        set("combat-mode", data.combatMode)
        set("unlocks", data.unlocks.sorted())
        data.ranks.forEach { (node, rank) -> set("ranks.$node", rank) }
        data.binds.forEach { (action, trigger) -> set("binds.${action.name.lowercase()}", trigger.name.lowercase()) }
        data.snapshots.forEach { (id, snapshot) ->
            set("snapshots.$id.level", snapshot.level)
            set("snapshots.$id.xp", snapshot.xp)
            snapshot.ranks.forEach { (node, rank) -> set("snapshots.$id.ranks.$node", rank) }
        }
    }

    fun read(yaml: YamlConfiguration): PlayerData {
        val data = PlayerData(
            lineageId = yaml.getString("lineage"),
            level = yaml.getInt("level", 1).coerceAtLeast(1),
            xp = yaml.getInt("xp"),
            prestige = yaml.getInt("prestige"),
            locale = yaml.getString("locale"),
            combatMode = yaml.getBoolean("combat-mode"),
        )
        data.unlocks += yaml.getStringList("unlocks")
        yaml.getConfigurationSection("ranks")?.let { section -> section.getKeys(false).forEach { data.ranks[it] = section.getInt(it) } }
        yaml.getConfigurationSection("binds")?.let { section ->
            section.getKeys(false).forEach { key ->
                val action = BindAction.entries.firstOrNull { it.name.equals(key, true) } ?: return@forEach
                val trigger = Trigger.entries.firstOrNull { it.name.equals(section.getString(key), true) } ?: return@forEach
                data.binds[action] = trigger
            }
        }
        yaml.getConfigurationSection("snapshots")?.let { section ->
            section.getKeys(false).forEach { id ->
                val ranks = section.getConfigurationSection("$id.ranks")?.let { r -> r.getKeys(false).associateWith { r.getInt(it) } }.orEmpty()
                data.snapshots[id] = ClassSnapshot(section.getInt("$id.level", 1), section.getInt("$id.xp"), ranks)
            }
        }
        return data
    }
}
