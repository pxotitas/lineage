package lineage.px.bosses.core

import net.kyori.adventure.bossbar.BossBar
import org.bukkit.entity.Mannequin
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageEvent

// One kind of boss: its Stand, phases, moves and reactions. The running fight lives in Boss.
abstract class BossDef(val id: String) {
    abstract val stand: String?
    abstract val color: BossBar.Color
    open val phases: List<Double> = listOf(0.5)
    open val speed: Double = 0.26
    open val reach: Double = 2.8
    open val melee: Double = 6.0
    open val meleeCooldown: Int = 20

    // The reward only the top damage dealer gets: "corpse_part", "stand_arrow", "rebirth_star", or null.
    open val special: String? = null

    abstract fun moves(): List<Move>

    open fun speed(boss: Boss): Double = speed

    open fun cooldownScale(boss: Boss): Double = 1.0

    open fun equip(body: Mannequin) {}

    open fun onSpawn(boss: Boss) {}

    open fun onPhase(boss: Boss, phase: Int) {}

    open fun onTick(boss: Boss) {}

    // Change event.damage to resist or weaken; cancel to dodge.
    open fun onHurt(boss: Boss, event: EntityDamageEvent, attacker: Player?) {}

    // Return true to survive this lethal hit (the boss handles its own health).
    open fun onLethal(boss: Boss, event: EntityDamageEvent): Boolean = false

    open fun onDeath(boss: Boss) {}

    // Runs whenever the fight ends (death, despawn, reload): undo anything done to players.
    open fun onRemove(boss: Boss) {}
}
