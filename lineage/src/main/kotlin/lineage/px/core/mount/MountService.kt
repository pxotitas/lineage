package lineage.px.core.mount

import lineage.px.core.lineage.Summons
import lineage.px.core.locale.Messages
import org.bukkit.Bukkit
import org.bukkit.attribute.Attribute
import org.bukkit.entity.Entity
import org.bukkit.entity.Horse
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.event.entity.EntityDeathEvent
import org.bukkit.event.entity.EntityMountEvent
import org.bukkit.event.entity.PlayerDeathEvent
import org.bukkit.event.inventory.InventoryOpenEvent
import org.bukkit.event.player.PlayerInteractEntityEvent
import org.bukkit.event.player.PlayerQuitEvent
import org.bukkit.inventory.ItemStack
import org.bukkit.plugin.Plugin
import java.util.UUID

// One summoned horse per player. Only its owner can ride it; if it dies, it can't come back for a while.
class MountService(plugin: Plugin, private val messages: Messages) : Listener {
    sealed interface Summon {
        data object Spawned : Summon
        data object Dismissed : Summon
        data class Locked(val ticks: Int) : Summon
    }

    private class Active(val spec: MountSpec, val horse: Horse)

    private val active = HashMap<UUID, Active>()
    private val owners = HashMap<UUID, UUID>()
    private val lockedUntil = HashMap<Pair<UUID, String>, Int>()
    private val respawn = HashMap<UUID, Int>()

    init {
        plugin.server.scheduler.runTaskTimer(plugin, Runnable {
            active.entries.removeIf { (id, entry) -> (!entry.horse.isValid).also { gone -> if (gone) owners.remove(entry.horse.uniqueId) } || Bukkit.getPlayer(id) == null }
        }, 20L, 20L)
    }

    // Summons the horse and seats the player; pressing again while it exists sends it away.
    fun summon(player: Player, spec: MountSpec, stats: MountStats): Summon {
        active[player.uniqueId]?.let {
            dismiss(player)
            return Summon.Dismissed
        }
        val left = lockRemaining(player, spec.id)
        if (left > 0) return Summon.Locked(left)
        val horse = player.world.spawn(player.location, Horse::class.java) { horse ->
            horse.isPersistent = false
            horse.isTamed = true
            horse.owner = player
            horse.color = spec.color
            horse.style = spec.style
            horse.setAdult()
            horse.inventory.saddle = ItemStack(org.bukkit.Material.SADDLE)
            horse.customName(messages.text(player, spec.nameKey, "player" to player.name))
            horse.getAttribute(Attribute.MOVEMENT_SPEED)?.baseValue = stats.speed
            horse.getAttribute(Attribute.JUMP_STRENGTH)?.baseValue = stats.jump
            horse.getAttribute(Attribute.MAX_HEALTH)?.baseValue = stats.health
            horse.health = stats.health
            Summons.mark(horse)
        }
        active[player.uniqueId] = Active(spec, horse)
        owners[horse.uniqueId] = player.uniqueId
        respawn[player.uniqueId] = (stats.respawnSeconds * 20).toInt()
        horse.addPassenger(player)
        return Summon.Spawned
    }

    fun mount(player: Player): Horse? = active[player.uniqueId]?.horse?.takeIf { it.isValid }

    fun riding(player: Player): MountSpec? = active[player.uniqueId]?.takeIf { player.vehicle == it.horse }?.spec

    fun ownerOf(entity: Entity): Player? = owners[entity.uniqueId]?.let(Bukkit::getPlayer)

    fun lockRemaining(player: Player, specId: String): Int =
        ((lockedUntil[player.uniqueId to specId] ?: 0) - Bukkit.getCurrentTick()).coerceAtLeast(0)

    fun dismiss(player: Player) {
        active.remove(player.uniqueId)?.let {
            owners.remove(it.horse.uniqueId)
            it.horse.remove()
        }
    }

    fun dismissAll() = active.keys.toList().forEach { id -> Bukkit.getPlayer(id)?.let(::dismiss) ?: active.remove(id)?.horse?.remove() }

    @EventHandler
    fun onDeath(event: EntityDeathEvent) {
        val ownerId = owners.remove(event.entity.uniqueId) ?: return
        val entry = active.remove(ownerId) ?: return
        event.drops.clear()
        event.droppedExp = 0
        lockedUntil[ownerId to entry.spec.id] = Bukkit.getCurrentTick() + (respawn[ownerId] ?: 1200)
        Bukkit.getPlayer(ownerId)?.let { messages.actionBar(it, "mount.died") }
    }

    // The horse doesn't take fall damage and can't be hurt by its own rider.
    @EventHandler(ignoreCancelled = true)
    fun onDamage(event: EntityDamageEvent) {
        val owner = owners[event.entity.uniqueId] ?: return
        if (event.cause == EntityDamageEvent.DamageCause.FALL || event.damageSource.causingEntity?.uniqueId == owner) event.isCancelled = true
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    fun onInteract(event: PlayerInteractEntityEvent) {
        val owner = owners[event.rightClicked.uniqueId] ?: return
        if (owner != event.player.uniqueId) event.isCancelled = true
    }

    @EventHandler(ignoreCancelled = true)
    fun onMount(event: EntityMountEvent) {
        val owner = owners[event.mount.uniqueId] ?: return
        if (event.entity.uniqueId != owner) event.isCancelled = true
    }

    @EventHandler(ignoreCancelled = true)
    fun onInventory(event: InventoryOpenEvent) {
        val holder = event.inventory.holder as? Horse ?: return
        if (holder.uniqueId in owners) event.isCancelled = true
    }

    @EventHandler
    fun onQuit(event: PlayerQuitEvent) = dismiss(event.player)

    @EventHandler
    fun onPlayerDeath(event: PlayerDeathEvent) = dismiss(event.player)
}
