package lineage.px.core.tree

import org.bukkit.attribute.Attribute
import org.bukkit.attribute.AttributeModifier

// Stats a tree node or class base can raise. Some are attributes; the rest are read by Lineage itself.
// Attributes are registry-backed, so they are looked up lazily (tests load this enum without a server).
enum class StatKind(val key: String, private val lookup: () -> Attribute?, val operation: AttributeModifier.Operation, val scale: Double) {
    MAX_HEALTH("max-health", { Attribute.MAX_HEALTH }, AttributeModifier.Operation.ADD_NUMBER, 1.0),
    MOVEMENT_SPEED("movement-speed", { Attribute.MOVEMENT_SPEED }, AttributeModifier.Operation.ADD_SCALAR, 0.01),
    ATTACK_SPEED("attack-speed", { Attribute.ATTACK_SPEED }, AttributeModifier.Operation.ADD_NUMBER, 1.0),
    ATTACK_DAMAGE("attack-damage", { Attribute.ATTACK_DAMAGE }, AttributeModifier.Operation.ADD_NUMBER, 1.0),
    ARMOR("armor", { Attribute.ARMOR }, AttributeModifier.Operation.ADD_NUMBER, 1.0),
    KNOCKBACK_RESISTANCE("knockback-resistance", { Attribute.KNOCKBACK_RESISTANCE }, AttributeModifier.Operation.ADD_NUMBER, 1.0),
    TENACITY("tenacity", { null }, AttributeModifier.Operation.ADD_NUMBER, 1.0),
    HUNT("hunt", { null }, AttributeModifier.Operation.ADD_NUMBER, 1.0),
    COOLDOWN_REDUCTION("cooldown-reduction", { null }, AttributeModifier.Operation.ADD_NUMBER, 1.0);

    val attribute: Attribute? get() = lookup()

    companion object {
        fun byKey(key: String): StatKind? = entries.firstOrNull { it.key == key }
    }
}
