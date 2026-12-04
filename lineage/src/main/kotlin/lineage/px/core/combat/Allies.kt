package lineage.px.core.combat

import org.bukkit.Bukkit
import org.bukkit.entity.Entity
import org.bukkit.entity.Player

// Two players are allies when they share a team on the main scoreboard. No team means no allies.
object Allies {
    fun allied(player: Player, other: Entity): Boolean {
        if (other !is Player || other == player) return false
        val team = Bukkit.getScoreboardManager().mainScoreboard.getEntryTeam(player.name) ?: return false
        return team.hasEntry(other.name)
    }
}
