package lineage.px.bosses.fugo

import lineage.px.bosses.core.Boss
import org.bukkit.entity.Player
import java.util.UUID

// Virus charges: each one wears off after ten seconds.
class Infection {
    private val charges = HashMap<UUID, ArrayDeque<Int>>()

    fun add(boss: Boss, player: Player) {
        val list = charges.getOrPut(player.uniqueId) { ArrayDeque() }
        list.addLast(boss.now + LIFE)
        notify(boss, player)
    }

    fun count(boss: Boss, player: Player): Int {
        val list = charges[player.uniqueId] ?: return 0
        while (list.isNotEmpty() && list.first() <= boss.now) list.removeFirst()
        return list.size
    }

    fun clear() = charges.clear()

    private fun notify(boss: Boss, player: Player) =
        player.sendActionBar(boss.ctx.lang.text(player, "bosses.fugo.virus", "charges" to count(boss, player)))

    private companion object {
        const val LIFE = 200
    }
}
