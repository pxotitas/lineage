package lineage.px.core.binds

import lineage.px.core.data.PlayerDataStore
import lineage.px.core.locale.Messages
import org.bukkit.Sound
import org.bukkit.entity.Player

// Combat mode turns hotbar keys 1-6 into ability keys. The held slot moves to the last one so weapons stay in hand.
class CombatMode(private val data: PlayerDataStore, private val messages: Messages) {
    fun active(player: Player): Boolean = data[player].combatMode

    fun toggle(player: Player) {
        val entry = data[player]
        entry.combatMode = !entry.combatMode
        if (entry.combatMode && player.inventory.heldItemSlot < FIRST_FREE_SLOT) player.inventory.heldItemSlot = 8
        player.playSound(player.location, Sound.UI_BUTTON_CLICK, 0.6f, if (entry.combatMode) 1.4f else 0.8f)
        messages.actionBar(player, if (entry.combatMode) "binds.combat-on" else "binds.combat-off")
    }

    companion object {
        const val FIRST_FREE_SLOT = 6
    }
}
