package lineage.px.core.binds

import lineage.px.core.ability.AbilityCaster
import lineage.px.core.data.PlayerDataStore
import org.bukkit.entity.Player

// Trigger → bound action → cast. Returns true when the input was used and the vanilla action should be cancelled.
class BindDispatcher(private val data: PlayerDataStore, private val caster: AbilityCaster, private val combat: CombatMode) {
    fun fire(player: Player, trigger: Trigger): Boolean {
        val entry = data[player]
        if (entry.lineageId == null) return false
        if (trigger.combatOnly && !entry.combatMode) return false
        val action = entry.action(trigger) ?: return false
        if (action == BindAction.COMBAT_MODE) {
            combat.toggle(player)
            return true
        }
        val slot = action.slot ?: return false
        return caster.cast(player, slot) || trigger.combatOnly
    }
}
