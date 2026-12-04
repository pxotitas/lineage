package lineage.px.core.ability

import org.bukkit.entity.Player

// Anything that can stop a cast before it starts (stuns, silence, stopped time). Returns the message key to show.
fun interface CastBlocker {
    fun blocked(player: Player): String?
}
