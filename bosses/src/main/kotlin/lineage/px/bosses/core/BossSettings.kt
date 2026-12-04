package lineage.px.bosses.core

import org.bukkit.Material
import org.bukkit.configuration.ConfigurationSection

class BossSettings(
    val checkMinutes: Int,
    val maxAlive: Int,
    val minDistance: Double,
    val maxDistance: Double,
    val arenaRadius: Double,
    val resetSeconds: Int,
    val despawnMinutes: Int,
    val minShare: Double,
    val damageMultiplier: Double,
    val healthPerExtraPlayer: Double,
    val bosses: Map<String, Entry>,
) {
    class Skin(val value: String, val signature: String, val patch: String)

    class Loot(val material: Material, val amount: Int, val chance: Double)

    class Entry(
        val enabled: Boolean,
        val health: Double,
        val xp: Int,
        val chance: Double,
        val biomes: Set<String>,
        val time: String,
        val skin: Skin,
        val loot: List<Loot>,
    )

    companion object {
        fun from(root: ConfigurationSection): BossSettings {
            val spawn = root.getConfigurationSection("spawn")
            val bosses = root.getConfigurationSection("bosses")
            return BossSettings(
                checkMinutes = spawn?.getInt("check-minutes", 5) ?: 5,
                maxAlive = spawn?.getInt("max-alive", 2) ?: 2,
                minDistance = spawn?.getDouble("min-distance", 24.0) ?: 24.0,
                maxDistance = spawn?.getDouble("max-distance", 40.0) ?: 40.0,
                arenaRadius = root.getDouble("arena-radius", 40.0),
                resetSeconds = root.getInt("reset-seconds", 30),
                despawnMinutes = root.getInt("despawn-minutes", 3),
                minShare = root.getDouble("min-share", 0.05),
                damageMultiplier = root.getDouble("damage-multiplier", 1.0),
                healthPerExtraPlayer = root.getDouble("health-per-extra-player", 0.5),
                bosses = bosses?.getKeys(false)?.associateWith { entry(bosses.getConfigurationSection(it)!!) }.orEmpty(),
            )
        }

        private fun entry(section: ConfigurationSection): Entry {
            val skin = section.getConfigurationSection("skin")
            return Entry(
                enabled = section.getBoolean("enabled", true),
                health = section.getDouble("health", 300.0),
                xp = section.getInt("xp", 1500),
                chance = section.getDouble("chance", 0.05),
                biomes = section.getStringList("biomes").map { it.lowercase().removePrefix("minecraft:") }.toSet(),
                time = section.getString("time", "any")!!.lowercase(),
                skin = Skin(skin?.getString("value").orEmpty(), skin?.getString("signature").orEmpty(), skin?.getString("patch").orEmpty()),
                loot = section.getMapList("loot").mapNotNull { map ->
                    val material = Material.matchMaterial(map["item"]?.toString().orEmpty()) ?: return@mapNotNull null
                    Loot(material, (map["amount"] as? Number)?.toInt() ?: 1, (map["chance"] as? Number)?.toDouble() ?: 1.0)
                },
            )
        }
    }
}
