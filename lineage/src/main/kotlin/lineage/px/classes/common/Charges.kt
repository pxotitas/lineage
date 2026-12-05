package lineage.px.classes.common

import org.bukkit.entity.Player

// Lets an ability be cast a few times in a row before its full cooldown starts.
object Charges {
    private val used = HashMap<String, Int>()

    fun cooldown(player: Player, ability: String, charges: Int, full: Int, gap: Int = 10): Int {
        if (charges <= 1) return full
        val key = "${player.uniqueId}:$ability"
        val next = (used[key] ?: 0) + 1
        if (next < charges) {
            used[key] = next
            return gap
        }
        used.remove(key)
        return full
    }

    fun reset(player: Player) {
        used.keys.removeIf { it.startsWith(player.uniqueId.toString()) }
    }
}
