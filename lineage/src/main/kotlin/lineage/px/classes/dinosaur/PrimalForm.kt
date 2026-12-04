package lineage.px.classes.dinosaur

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Bukkit
import org.bukkit.NamespacedKey
import org.bukkit.Sound
import org.bukkit.attribute.Attribute
import org.bukkit.attribute.AttributeModifier
import org.bukkit.entity.Player
import org.bukkit.inventory.EquipmentSlotGroup
import org.bukkit.plugin.Plugin

// Scary Monsters at full power: Diego becomes a bigger, faster, harder-hitting dinosaur for a while.
class PrimalForm(private val owner: DinosaurClass) : Ability("primal_form", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 15.0)
        owner.primal[player.uniqueId] = Bukkit.getCurrentTick() + ticks
        apply(context.services.plugin, player, Attribute.SCALE, context.param("scale", 0.25))
        apply(context.services.plugin, player, Attribute.MOVEMENT_SPEED, context.param("speed", 0.25))
        apply(context.services.plugin, player, Attribute.JUMP_STRENGTH, context.param("jump", 0.3))
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable { reset(context.services.plugin, player) }, ticks.toLong())
        player.world.playSound(player.location, Sound.ENTITY_RAVAGER_ROAR, 1.2f, 0.8f)
        context.services.messages.actionBar(player, "classes.dinosaur.shout.primal")
        return CastResult.Ok
    }

    companion object {
        private fun key(plugin: Plugin, attribute: Attribute) = NamespacedKey(plugin, "primal_${attribute.key.key.replace('.', '_')}")

        fun apply(plugin: Plugin, player: Player, attribute: Attribute, amount: Double) {
            val instance = player.getAttribute(attribute) ?: return
            val key = key(plugin, attribute)
            instance.getModifier(key)?.let(instance::removeModifier)
            instance.addTransientModifier(AttributeModifier(key, amount, AttributeModifier.Operation.ADD_SCALAR, EquipmentSlotGroup.ANY))
        }

        fun reset(plugin: Plugin, player: Player) {
            listOf(Attribute.SCALE, Attribute.MOVEMENT_SPEED, Attribute.JUMP_STRENGTH).forEach { attribute ->
                val instance = player.getAttribute(attribute) ?: return@forEach
                instance.getModifier(key(plugin, attribute))?.let(instance::removeModifier)
            }
        }
    }
}
