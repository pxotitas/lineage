package lineage.px.bosses.core

import org.bukkit.entity.Player

// A boss attack. `cooldown` in ticks; only picked from `phase` on, with the target within `range`.
abstract class Move(val id: String, val cooldown: Int, val range: Double = 16.0, val phase: Int = 0, val weight: Int = 1) {
    abstract fun use(boss: Boss, target: Player)
}
