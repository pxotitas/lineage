package lineage.px.classes.common

import lineage.px.core.lineage.Summons
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Mob
import org.bukkit.entity.Player
import org.bukkit.plugin.Plugin
import java.util.UUID

// Temporary mobs that fight for a player (magma cubs, raised dead). They never turn on their master or his allies.
// Every class that summons them returns MinionListener from listeners(); handling an event twice is harmless.
object Minions {
    private val masters = HashMap<UUID, UUID>()
    private val owned = HashMap<UUID, MutableList<Mob>>()

    fun <T : Mob> spawn(plugin: Plugin, owner: Player, at: Location, type: Class<T>, ticks: Int, setup: (T) -> Unit = {}): T {
        val mob = at.world.spawn(at, type) {
            it.isPersistent = false
            it.removeWhenFarAway = false
            it.canPickupItems = false
            Summons.mark(it)
            setup(it)
        }
        masters[mob.uniqueId] = owner.uniqueId
        owned.getOrPut(owner.uniqueId) { mutableListOf() } += mob
        plugin.server.scheduler.runTaskLater(plugin, Runnable { remove(mob) }, ticks.toLong())
        return mob
    }

    fun masterOf(entity: LivingEntity): Player? = masters[entity.uniqueId]?.let(Bukkit::getPlayer)

    fun of(owner: Player): List<Mob> {
        val list = owned[owner.uniqueId] ?: return emptyList()
        list.removeIf { !it.isValid || it.isDead }
        return list.toList()
    }

    fun command(owner: Player, target: LivingEntity) {
        if (masters[target.uniqueId] == owner.uniqueId || target == owner) return
        of(owner).forEach { it.target = target }
    }

    fun remove(mob: Mob) {
        masters.remove(mob.uniqueId)?.let { owned[it]?.remove(mob) }
        mob.remove()
    }

    fun dismiss(owner: Player) {
        owned.remove(owner.uniqueId)?.forEach {
            masters.remove(it.uniqueId)
            it.remove()
        }
    }
}
