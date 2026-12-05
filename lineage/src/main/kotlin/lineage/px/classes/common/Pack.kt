package lineage.px.classes.common

import lineage.px.core.lineage.Summons
import net.kyori.adventure.text.Component
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.attribute.Attribute
import org.bukkit.entity.Entity
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Wolf
import org.bukkit.plugin.Plugin
import java.util.UUID

// Tamed wolves that fight for a player (Ranger's and Beastmaster's packs). No lifetime means the wolf stays until dismissed.
object Pack {
    private val owned = HashMap<UUID, MutableSet<Wolf>>()
    private val owners = HashMap<UUID, UUID>()

    fun spawn(plugin: Plugin, owner: Player, at: Location, seconds: Double?, damage: Double, health: Double, name: Component? = null): Wolf {
        val wolf = at.world.spawn(at, Wolf::class.java) {
            it.isPersistent = false
            it.isTamed = true
            it.owner = owner
            it.isSitting = false
            name?.let(it::customName)
            it.getAttribute(Attribute.ATTACK_DAMAGE)?.baseValue = damage
            it.getAttribute(Attribute.MAX_HEALTH)?.baseValue = health
            it.health = health
            Summons.mark(it)
        }
        owned.getOrPut(owner.uniqueId) { HashSet() } += wolf
        owners[wolf.uniqueId] = owner.uniqueId
        if (seconds != null) plugin.server.scheduler.runTaskLater(plugin, Runnable { remove(wolf) }, (seconds * 20).toLong())
        return wolf
    }

    fun of(owner: Player): List<Wolf> = owned[owner.uniqueId]?.filter { it.isValid && !it.isDead }.orEmpty()

    fun ownerOf(entity: Entity): Player? = owners[entity.uniqueId]?.let(Bukkit::getPlayer)

    fun attack(owner: Player, target: LivingEntity, radius: Double) {
        if (target == owner) return
        of(owner).filter { it.world == owner.world && it.location.distanceSquared(owner.location) <= radius * radius }.forEach { it.target = target }
    }

    fun remove(wolf: Wolf) {
        wolf.remove()
        owners.remove(wolf.uniqueId)?.let { owned[it]?.remove(wolf) }
    }

    fun dismiss(owner: Player) {
        owned.remove(owner.uniqueId)?.forEach {
            owners.remove(it.uniqueId)
            it.remove()
        }
    }
}
