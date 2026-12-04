package lineage.px.classes.dinosaur

import lineage.px.core.lineage.Summons
import org.bukkit.Location
import org.bukkit.NamespacedKey
import org.bukkit.attribute.Attribute
import org.bukkit.entity.Player
import org.bukkit.entity.Wolf
import org.bukkit.persistence.PersistentDataType
import org.bukkit.plugin.Plugin
import java.util.UUID

// Raptors are temporary tamed wolves tagged as summons: they fight for Diego and vanish after a while.
object Raptors {
    private val KEY = NamespacedKey("lineage", "raptor_owner")
    private val owned = HashMap<UUID, MutableSet<Wolf>>()

    fun spawn(plugin: Plugin, owner: Player, at: Location, seconds: Double, damage: Double): Wolf {
        val wolf = at.world.spawn(at, Wolf::class.java) {
            it.isPersistent = false
            it.isTamed = true
            it.owner = owner
            it.isSitting = false
            it.customName(net.kyori.adventure.text.Component.text("Raptor"))
            it.getAttribute(Attribute.ATTACK_DAMAGE)?.baseValue = damage
            it.getAttribute(Attribute.SCALE)?.baseValue = 1.3
            it.persistentDataContainer.set(KEY, PersistentDataType.STRING, owner.uniqueId.toString())
            Summons.mark(it)
        }
        owned.getOrPut(owner.uniqueId) { HashSet() } += wolf
        plugin.server.scheduler.runTaskLater(plugin, Runnable {
            wolf.remove()
            owned[owner.uniqueId]?.remove(wolf)
        }, (seconds * 20).toLong())
        return wolf
    }

    fun of(owner: Player): Set<Wolf> = owned[owner.uniqueId]?.filter { it.isValid }?.toSet().orEmpty()

    fun dismiss(owner: Player) {
        owned.remove(owner.uniqueId)?.forEach { it.remove() }
    }
}
