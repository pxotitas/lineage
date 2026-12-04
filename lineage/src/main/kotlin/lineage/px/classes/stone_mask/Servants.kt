package lineage.px.classes.stone_mask

import lineage.px.core.lineage.Summons
import org.bukkit.Location
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Zombie
import java.util.UUID

// Zombies made by the vampire's blood. They attack whatever their master hits and never their master or his allies.
class Servants {
    private val owned = HashMap<UUID, MutableList<Zombie>>()
    private val masters = HashMap<UUID, UUID>()

    fun spawn(owner: Player, at: Location): Zombie {
        val zombie = at.world.spawn(at, Zombie::class.java) {
            it.isPersistent = false
            it.setShouldBurnInDay(false)
            it.canPickupItems = false
            it.equipment.clear()
            Summons.mark(it)
        }
        owned.getOrPut(owner.uniqueId) { mutableListOf() } += zombie
        masters[zombie.uniqueId] = owner.uniqueId
        return zombie
    }

    fun masterOf(entity: LivingEntity): UUID? = masters[entity.uniqueId]

    fun of(owner: Player): List<Zombie> = owned[owner.uniqueId]?.filter { it.isValid }.orEmpty()

    fun command(owner: Player, target: LivingEntity) {
        if (masters[target.uniqueId] == owner.uniqueId) return
        of(owner).forEach { it.target = target }
    }

    fun remove(zombie: Zombie) {
        masters.remove(zombie.uniqueId)?.let { owned[it]?.remove(zombie) }
        zombie.remove()
    }

    fun dismiss(owner: Player) {
        owned.remove(owner.uniqueId)?.forEach {
            masters.remove(it.uniqueId)
            it.remove()
        }
    }
}
