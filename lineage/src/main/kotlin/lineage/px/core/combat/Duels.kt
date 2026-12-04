package lineage.px.core.combat

import org.bukkit.Bukkit
import org.bukkit.entity.Entity
import java.util.UUID

// Ringo's duels: the two duelists hit each other harder and everyone else softer, whatever their class.
object Duels {
    class Duel(val a: UUID, val b: UUID, val until: Int, val bonus: Double, val penalty: Double) {
        fun other(id: UUID): UUID = if (id == a) b else a
    }

    private val duels = HashMap<UUID, Duel>()

    fun start(a: Entity, b: Entity, ticks: Int, bonus: Double, penalty: Double) {
        listOf(a.uniqueId, b.uniqueId).forEach { id -> duels.remove(id)?.let(::end) }
        val duel = Duel(a.uniqueId, b.uniqueId, Bukkit.getCurrentTick() + ticks, bonus, penalty)
        duels[a.uniqueId] = duel
        duels[b.uniqueId] = duel
    }

    fun of(entity: Entity): Duel? {
        val duel = duels[entity.uniqueId] ?: return null
        if (duel.until > Bukkit.getCurrentTick()) return duel
        end(duel)
        return null
    }

    fun end(duel: Duel) {
        duels.remove(duel.a)
        duels.remove(duel.b)
    }

    fun multiplier(source: Entity, target: Entity): Double {
        val duel = of(source) ?: return 1.0
        return if (duel.other(source.uniqueId) == target.uniqueId) 1 + duel.bonus else 1 - duel.penalty
    }
}
