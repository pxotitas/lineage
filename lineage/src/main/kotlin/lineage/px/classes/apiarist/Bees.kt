package lineage.px.classes.apiarist

import lineage.px.classes.common.Friends
import lineage.px.core.lineage.Summons
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.entity.Bee
import org.bukkit.entity.Entity
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import java.util.UUID

// The apiarist's bees: each one has an expiry tick and hunts the hive-mind mark first, then the nearest enemy.
object Bees {
    private class Worker(val bee: Bee, val until: Int?)

    private val owned = HashMap<UUID, MutableList<Worker>>()
    private val owners = HashMap<UUID, UUID>()
    private val marks = HashMap<UUID, Pair<UUID, Int>>()

    fun spawn(owner: Player, at: Location, ticks: Int?, damage: Double): Bee {
        val bee = at.world.spawn(at, Bee::class.java) {
            it.isPersistent = false
            it.setCannotEnterHiveTicks(Int.MAX_VALUE)
            it.getAttribute(org.bukkit.attribute.Attribute.ATTACK_DAMAGE)?.baseValue = damage
            Summons.mark(it)
        }
        owned.getOrPut(owner.uniqueId) { ArrayList() } += Worker(bee, ticks?.let { Bukkit.getCurrentTick() + it })
        owners[bee.uniqueId] = owner.uniqueId
        return bee
    }

    fun of(owner: Player): List<Bee> = owned[owner.uniqueId]?.map { it.bee }?.filter { it.isValid && !it.isDead }.orEmpty()

    fun ownerOf(entity: Entity): Player? = owners[entity.uniqueId]?.let(Bukkit::getPlayer)

    fun mark(owner: Player, target: LivingEntity, ticks: Int) {
        marks[owner.uniqueId] = target.uniqueId to Bukkit.getCurrentTick() + ticks
        of(owner).forEach { it.target = target }
    }

    fun marked(owner: Player): LivingEntity? {
        val (id, until) = marks[owner.uniqueId] ?: return null
        if (until <= Bukkit.getCurrentTick()) return null.also { marks.remove(owner.uniqueId) }
        return (Bukkit.getEntity(id) as? LivingEntity)?.takeIf { it.isValid && !it.isDead }
    }

    fun tick(owner: Player, leash: Double, eternal: Boolean) {
        val workers = owned[owner.uniqueId] ?: return
        val now = Bukkit.getCurrentTick()
        val held = eternal && marked(owner) != null
        workers.removeIf { worker ->
            val gone = !worker.bee.isValid || worker.bee.isDead || (!held && worker.until != null && worker.until <= now) || worker.bee.world != owner.world
            if (gone) {
                worker.bee.remove()
                owners.remove(worker.bee.uniqueId)
            }
            gone
        }
        val prey = marked(owner) ?: Friends.foes(owner, owner.location, leash).filter { it !is Bee }.minByOrNull { it.location.distanceSquared(owner.location) }
        workers.forEach { worker ->
            val bee = worker.bee
            bee.setHasStung(false)
            if (bee.location.distanceSquared(owner.location) > leash * leash * 4) bee.teleport(owner.location.add(0.0, 2.0, 0.0))
            if (prey != null) {
                if (bee.target != prey) bee.target = prey
                bee.anger = 200
            } else {
                bee.target = null
                bee.anger = 0
            }
        }
    }

    fun dismiss(owner: Player) {
        owned.remove(owner.uniqueId)?.forEach {
            owners.remove(it.bee.uniqueId)
            it.bee.remove()
        }
        marks.remove(owner.uniqueId)
    }
}
