package lineage.px.core.ability

import lineage.px.core.Services
import lineage.px.core.lineage.ClassParams
import lineage.px.core.lineage.LineageClass
import lineage.px.core.tree.ResolvedModifiers
import org.bukkit.entity.Player

class CastContext(
    val player: Player,
    val lineage: LineageClass,
    val ability: Ability,
    private val params: ClassParams,
    val services: Services,
    val modifiers: ResolvedModifiers = ResolvedModifiers.EMPTY,
) {
    // YAML value for this ability, then the player's tree modifiers on top.
    fun param(key: String, default: Double): Double = modifiers.param(ability.id, key, params.ability(ability.id, key, default))

    fun rank(node: String): Int = modifiers.rank(node)

    fun has(node: String): Boolean = rank(node) > 0

    // The same caster and tree, reading another ability's numbers.
    fun with(other: Ability): CastContext = CastContext(player, lineage, other, params, services, modifiers)

    fun paramInt(key: String, default: Int): Int = param(key, default.toDouble()).toInt()

    fun ticks(key: String, defaultSeconds: Double): Int = (param(key, defaultSeconds) * 20).toInt()
}
