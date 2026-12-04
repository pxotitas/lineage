package lineage.px.core.corpse

import org.bukkit.configuration.ConfigurationSection

class CorpseConfig(
    val onePerServer: Boolean,
    val dropOnDeath: Boolean,
    val classes: Set<String>,
    val archaeologyChance: Double,
    val chestChance: Double,
    val chestTables: List<String>,
    val perPartHealth: Double,
    val perPartXp: Double,
    val perPartCooldown: Double,
    val spineTenacity: Double,
    val heartRegenLevel: Int,
    val legsMountSpeed: Double,
    val fullDamage: Double,
    val fullXp: Double,
    val fullRotation: Double,
) {
    companion object {
        fun from(yaml: ConfigurationSection) = CorpseConfig(
            onePerServer = yaml.getBoolean("one-per-server", true),
            dropOnDeath = yaml.getBoolean("drop-on-death", true),
            classes = yaml.getStringList("classes").toSet(),
            archaeologyChance = yaml.getDouble("sources.archaeology", 0.02),
            chestChance = yaml.getDouble("sources.chests.chance", 0.01),
            chestTables = yaml.getStringList("sources.chests.tables"),
            perPartHealth = yaml.getDouble("bonuses.per-part.max-health", 1.0),
            perPartXp = yaml.getDouble("bonuses.per-part.xp", 0.03),
            perPartCooldown = yaml.getDouble("bonuses.per-part.cooldown-reduction", 1.0),
            spineTenacity = yaml.getDouble("bonuses.spine.tenacity", 0.1),
            heartRegenLevel = yaml.getInt("bonuses.heart.regen-level", 0),
            legsMountSpeed = yaml.getDouble("bonuses.legs.mount-speed", 0.1),
            fullDamage = yaml.getDouble("bonuses.full.damage", 0.15),
            fullXp = yaml.getDouble("bonuses.full.xp", 0.2),
            fullRotation = yaml.getDouble("bonuses.full.rotation", 0.3),
        )
    }
}
