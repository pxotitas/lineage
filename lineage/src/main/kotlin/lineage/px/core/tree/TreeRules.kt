package lineage.px.core.tree

import org.bukkit.configuration.ConfigurationSection

class TreeRules(val tierGate: Int, val pointsPerLevel: Int, val startingPoints: Int, val resetCostLevels: Int) {
    fun points(level: Int): Int = startingPoints + (level - 1) * pointsPerLevel

    companion object {
        fun from(yaml: ConfigurationSection): TreeRules = TreeRules(
            tierGate = yaml.getInt("tier-gate", 3),
            pointsPerLevel = yaml.getInt("points-per-level", 1),
            startingPoints = yaml.getInt("starting-points", 1),
            resetCostLevels = yaml.getInt("reset-cost-levels", 0),
        )
    }
}
