package lineage.px.core.ability

import lineage.px.core.Services
import lineage.px.core.data.PlayerDataStore
import lineage.px.core.lineage.ClassRegistry
import lineage.px.core.lineage.ParamStore
import lineage.px.core.locale.Messages
import lineage.px.core.tree.StatKind
import lineage.px.core.tree.TreeService
import org.bukkit.entity.Player

// Turns a bind press into a cast: class lookup, blockers, cooldown, check, cast, then the cooldown the result asks for.
class AbilityCaster(
    private val data: PlayerDataStore,
    private val classes: ClassRegistry,
    private val params: ParamStore,
    private val services: Services,
    private val tree: TreeService,
    private val cooldowns: Cooldowns,
    private val messages: Messages,
    private val blockers: List<CastBlocker>,
) {
    var onCast: ((Player, Ability) -> Unit)? = null

    fun cast(player: Player, slot: AbilitySlot): Boolean {
        val lineage = data[player].lineageId?.let(classes::get) ?: return false
        val ability = lineage.ability(player, slot) ?: return false
        blockers.firstNotNullOfOrNull { it.blocked(player) }?.let {
            messages.actionBar(player, it)
            return true
        }
        val context = CastContext(player, lineage, ability, params[lineage.id], services, tree.resolved(player))
        val remaining = cooldowns.remaining(player.uniqueId, ability.id)
        if (remaining > 0 && !ability.ignoresCooldown(context)) {
            messages.actionBar(player, "cast.cooldown",
                "ability" to messages.abilityName(player, lineage.id, ability.id),
                "seconds" to "%.1f".format(remaining / 20.0))
            return true
        }
        val checked = ability.check(context)
        when (val result = if (checked == CastResult.Ok) ability.cast(context) else checked) {
            CastResult.Ok -> {
                cooldowns.start(player.uniqueId, ability.id, reduced(player, ability.cooldownTicks(context)))
                onCast?.invoke(player, ability)
            }
            is CastResult.Cooldown -> {
                cooldowns.start(player.uniqueId, ability.id, reduced(player, result.ticks))
                onCast?.invoke(player, ability)
            }
            is CastResult.Fail -> messages.actionBar(player, result.messageKey)
            CastResult.Silent -> Unit
        }
        return true
    }

    // Cooldown reduction from the tree, capped so nothing becomes spammable.
    private fun reduced(player: Player, ticks: Int): Int {
        val scale = data[player].lineageId?.let(classes::get)?.cooldownScale(player) ?: 1.0
        return (ticks * scale * (1 - (tree.stat(player, StatKind.COOLDOWN_REDUCTION) / 100.0).coerceIn(0.0, MAX_REDUCTION))).toInt()
    }

    private companion object {
        const val MAX_REDUCTION = 0.4
    }
}
