package lineage.px.core.config

import org.bukkit.configuration.ConfigurationSection

class Settings(
    val pvpDamageMultiplier: Double,
    val vfxBudgetPerTick: Int,
    val drWindowTicks: Int,
    val drSteps: List<Double>,
    val maxTenacity: Double,
    val combatTagSeconds: Int,
    val maxLevel: Int,
    val defaultLocale: String,
    val huntXp: Int,
) {
    companion object {
        fun from(config: ConfigurationSection): Settings = Settings(
            pvpDamageMultiplier = config.getDouble("combat.pvp-damage-multiplier", 0.8),
            vfxBudgetPerTick = config.getInt("vfx.particle-budget-per-tick", 4000),
            drWindowTicks = config.getInt("status.diminishing-returns.window-seconds", 15) * 20,
            drSteps = config.getDoubleList("status.diminishing-returns.steps").ifEmpty { listOf(1.0, 0.6, 0.3, 0.0) },
            maxTenacity = config.getDouble("status.max-tenacity", 0.6),
            combatTagSeconds = config.getInt("combat.tag-seconds", 15),
            maxLevel = config.getInt("progression.max-level", 50),
            defaultLocale = config.getString("locale.default", "en-US") ?: "en-US",
            huntXp = config.getInt("progression.hunt-xp", 250),
        )
    }
}
