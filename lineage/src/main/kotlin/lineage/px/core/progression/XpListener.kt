package lineage.px.core.progression

import lineage.px.core.lineage.Summons
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDeathEvent

class XpListener(private val progression: Progression, private val rules: () -> XpRules) : Listener {
    @EventHandler
    fun onDeath(event: EntityDeathEvent) {
        val victim = event.entity
        if (victim is Player || Summons.isSummon(victim) || FarmGuard.farmed(victim)) return
        val killer = victim.killer ?: return
        progression.give(killer, rules().xp(victim))
    }
}
