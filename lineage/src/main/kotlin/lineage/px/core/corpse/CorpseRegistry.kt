package lineage.px.core.corpse

import org.bukkit.configuration.file.YamlConfiguration
import java.io.File
import java.util.UUID

// Which parts exist in the world right now (one of each per server). Saved in corpse-state.yml.
class CorpseRegistry(private val file: File) {
    private val issued = HashMap<CorpsePart, UUID>()

    init {
        if (file.exists()) {
            val yaml = YamlConfiguration.loadConfiguration(file)
            yaml.getKeys(false).forEach { key ->
                val part = CorpsePart.byKey(key) ?: return@forEach
                runCatching { UUID.fromString(yaml.getString(key)) }.getOrNull()?.let { issued[part] = it }
            }
        }
    }

    fun available(unique: Boolean): List<CorpsePart> = if (unique) CorpsePart.entries.filter { it !in issued } else CorpsePart.entries

    fun issue(part: CorpsePart): UUID = UUID.randomUUID().also {
        issued[part] = it
        save()
    }

    fun valid(part: CorpsePart, id: UUID, unique: Boolean): Boolean = !unique || issued[part] == id

    fun release(id: UUID) {
        if (issued.entries.removeIf { it.value == id }) save()
    }

    fun reset() {
        issued.clear()
        save()
    }

    private fun save() {
        val yaml = YamlConfiguration()
        issued.forEach { (part, id) -> yaml.set(part.key, id.toString()) }
        file.parentFile.mkdirs()
        yaml.save(file)
    }
}
