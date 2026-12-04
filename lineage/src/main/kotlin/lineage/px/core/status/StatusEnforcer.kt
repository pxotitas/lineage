package lineage.px.core.status

import org.bukkit.Bukkit
import org.bukkit.NamespacedKey
import org.bukkit.attribute.Attribute
import org.bukkit.attribute.AttributeModifier
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Mob
import org.bukkit.inventory.EquipmentSlotGroup
import org.bukkit.plugin.Plugin
import java.util.UUID

// Turns active statuses into attribute changes every tick: slows, roots, no jumping, frozen mob AI.
class StatusEnforcer(plugin: Plugin, private val status: StatusManager) {
    private val speedKey = NamespacedKey(plugin, "status_speed")
    private val jumpKey = NamespacedKey(plugin, "status_jump")
    private val touched = HashSet<UUID>()
    private val frozenMobs = HashSet<UUID>()

    init {
        plugin.server.scheduler.runTaskTimer(plugin, Runnable { tick() }, 1L, 1L)
    }

    private fun tick() {
        status.tick()
        val now = status.tracked().toSet()
        (touched - now).forEach { id -> (Bukkit.getEntity(id) as? LivingEntity)?.let(::reset) }
        touched.retainAll(now)
        (frozenMobs - now).forEach { id -> (Bukkit.getEntity(id) as? Mob)?.isAware = true }
        frozenMobs.retainAll(now)
        now.forEach { id ->
            val entity = Bukkit.getEntity(id) as? LivingEntity ?: return@forEach
            val active = status.active(entity)
            val rooted = active.any { it.type.blocksMove }
            val slow = status.magnitude(entity, StatusType.SLOW).coerceIn(0.0, 0.95)
            set(entity, Attribute.MOVEMENT_SPEED, speedKey, if (rooted) -1.0 else -slow)
            set(entity, Attribute.JUMP_STRENGTH, jumpKey, if (active.any { it.type.blocksJump }) -1.0 else 0.0)
            touched += id
            if (entity is Mob) {
                val frozen = active.any { it.type.blocksMove && it.type != StatusType.ROOT }
                entity.isAware = !frozen
                if (frozen) frozenMobs += id
            }
        }
    }

    private fun set(entity: LivingEntity, attribute: Attribute, key: NamespacedKey, amount: Double) {
        val instance = entity.getAttribute(attribute) ?: return
        val current = instance.getModifier(key)
        if (current?.amount == amount) return
        current?.let { instance.removeModifier(it) }
        if (amount != 0.0) instance.addTransientModifier(AttributeModifier(key, amount, AttributeModifier.Operation.MULTIPLY_SCALAR_1, EquipmentSlotGroup.ANY))
    }

    private fun reset(entity: LivingEntity) {
        listOf(Attribute.MOVEMENT_SPEED to speedKey, Attribute.JUMP_STRENGTH to jumpKey).forEach { (attribute, key) ->
            entity.getAttribute(attribute)?.let { instance -> instance.getModifier(key)?.let(instance::removeModifier) }
        }
    }
}
