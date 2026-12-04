package lineage.px.core.tree

import org.bukkit.NamespacedKey
import org.bukkit.attribute.AttributeModifier
import org.bukkit.entity.Player
import org.bukkit.inventory.EquipmentSlotGroup
import org.bukkit.plugin.Plugin

// Writes attribute stats as transient modifiers, one key per stat, replaced whenever the tree changes.
class StatApplier(private val plugin: Plugin) {
    fun apply(player: Player, value: (StatKind) -> Double) {
        StatKind.entries.forEach { kind ->
            val attribute = kind.attribute ?: return@forEach
            val instance = player.getAttribute(attribute) ?: return@forEach
            val key = NamespacedKey(plugin, "stat_${kind.name.lowercase()}")
            instance.getModifier(key)?.let(instance::removeModifier)
            val amount = value(kind) * kind.scale
            if (amount != 0.0) instance.addTransientModifier(AttributeModifier(key, amount, kind.operation, EquipmentSlotGroup.ANY))
        }
        val max = player.getAttribute(org.bukkit.attribute.Attribute.MAX_HEALTH)?.value ?: 20.0
        if (player.health > max) player.health = max
    }
}
