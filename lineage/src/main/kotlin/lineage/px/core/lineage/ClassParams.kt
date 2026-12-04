package lineage.px.core.lineage

import org.bukkit.configuration.ConfigurationSection

// Numbers from classes/<id>.yml under `abilities.<ability>.<key>`.
class ClassParams(private val values: Map<String, Map<String, Double>>) {
    fun ability(ability: String, key: String, default: Double): Double = values[ability]?.get(key) ?: default

    fun keys(ability: String): Set<String> = values[ability]?.keys.orEmpty()

    companion object {
        val EMPTY = ClassParams(emptyMap())

        fun from(section: ConfigurationSection?): ClassParams {
            if (section == null) return EMPTY
            return ClassParams(section.getKeys(false).associateWith { ability ->
                val inner = section.getConfigurationSection(ability) ?: return@associateWith emptyMap()
                inner.getKeys(false).filter { inner.isDouble(it) || inner.isInt(it) }.associateWith { inner.getDouble(it) }
            })
        }
    }
}
