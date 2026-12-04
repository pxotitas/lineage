package lineage.px.core.status

import lineage.px.core.ability.CastBlocker
import lineage.px.core.config.Settings
import org.bukkit.Bukkit
import org.bukkit.entity.Entity
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import java.util.UUID

class StatusManager(private val settings: () -> Settings) : CastBlocker {
    private val effects = HashMap<UUID, MutableList<StatusEffect>>()
    private val returns = DiminishingReturns({ settings().drWindowTicks }, { settings().drSteps })

    // Tenacity (0..1) from the tree, wired by the plugin.
    var tenacity: (Player) -> Double = { 0.0 }

    // Applies a status and returns how many ticks it actually lasts after tenacity and diminishing returns.
    fun apply(target: LivingEntity, type: StatusType, ticks: Int, source: Entity? = null, magnitude: Double = 0.0): Int {
        if (ticks <= 0 || target.isDead) return 0
        val now = Bukkit.getCurrentTick()
        val actual = if (target is Player) scaleForPlayer(target, type, ticks, source, now) else ticks
        if (actual <= 0) return 0
        val list = effects.getOrPut(target.uniqueId) { mutableListOf() }
        val existing = list.firstOrNull { it.type == type }
        if (existing != null && existing.until >= now + actual && existing.magnitude >= magnitude) return actual
        list.removeIf { it.type == type }
        list += StatusEffect(type, now + actual, magnitude, source?.uniqueId)
        return actual
    }

    fun has(entity: Entity, type: StatusType): Boolean = active(entity).any { it.type == type }

    fun isControlled(entity: Entity): Boolean = active(entity).any { it.type.hard }

    fun remaining(entity: Entity, type: StatusType): Int =
        (active(entity).firstOrNull { it.type == type }?.until?.minus(Bukkit.getCurrentTick()) ?: 0).coerceAtLeast(0)

    fun active(entity: Entity): List<StatusEffect> = effects[entity.uniqueId].orEmpty()

    fun magnitude(entity: Entity, type: StatusType): Double = active(entity).filter { it.type == type }.maxOfOrNull { it.magnitude } ?: 0.0

    fun clear(entity: LivingEntity, type: StatusType? = null) {
        val list = effects[entity.uniqueId] ?: return
        if (type == null) list.clear() else list.removeIf { it.type == type }
        if (list.isEmpty()) effects.remove(entity.uniqueId)
    }

    fun forgetPlayer(player: Player) {
        forget(player.uniqueId)
        returns.forget(player.uniqueId)
    }

    fun forget(id: UUID) {
        effects.remove(id)
    }

    fun tracked(): Set<UUID> = effects.keys

    // Drops expired effects and pulls HEAVY targets down.
    fun tick() {
        val now = Bukkit.getCurrentTick()
        effects.entries.removeIf { (id, list) ->
            list.removeIf { it.until <= now }
            if (list.any { it.type == StatusType.HEAVY }) {
                (Bukkit.getEntity(id) as? LivingEntity)?.takeIf { !it.isOnGround }?.let { it.velocity = it.velocity.setY(minOf(it.velocity.y, -0.6)) }
            }
            list.isEmpty()
        }
    }

    override fun blocked(player: Player): String? =
        active(player).firstOrNull { it.type.blocksCast }?.let { "status.blocked.${it.type.name.lowercase()}" }

    private fun scaleForPlayer(target: Player, type: StatusType, ticks: Int, source: Entity?, now: Int): Int {
        if (source == target) return ticks
        var scaled = ticks.toDouble()
        if (type.hard) scaled *= returns.scale(target.uniqueId, now)
        if (type != StatusType.ANTI_HEAL) scaled *= 1 - tenacity(target).coerceIn(0.0, settings().maxTenacity)
        return scaled.toInt()
    }
}
