package lineage.px.core.progression

import org.bukkit.attribute.Attribute
import org.bukkit.configuration.ConfigurationSection
import org.bukkit.entity.Boss
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Monster

// XP for a kill: scales with the victim's max health, more for hostiles and bosses, overridable per entity type.
class XpRules(private val perHealth: Double, private val hostileBonus: Double, private val bossBonus: Double, private val overrides: Map<String, Int>) {
    fun xp(victim: LivingEntity): Int {
        overrides[victim.type.key.key]?.let { return it }
        val health = victim.getAttribute(Attribute.MAX_HEALTH)?.value ?: 10.0
        var xp = health * perHealth
        if (victim is Monster) xp *= hostileBonus
        if (victim is Boss) xp *= bossBonus
        return xp.toInt().coerceAtLeast(1)
    }

    companion object {
        fun from(section: ConfigurationSection?): XpRules = XpRules(
            perHealth = section?.getDouble("per-health", 1.0) ?: 1.0,
            hostileBonus = section?.getDouble("hostile-bonus", 1.5) ?: 1.5,
            bossBonus = section?.getDouble("boss-bonus", 4.0) ?: 4.0,
            overrides = section?.getConfigurationSection("overrides")?.let { o -> o.getKeys(false).associateWith { o.getInt(it) } }.orEmpty(),
        )
    }
}
