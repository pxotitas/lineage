package lineage.px.classes.iceologer

import lineage.px.classes.common.Friends
import lineage.px.core.lineage.Summons
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.NamespacedKey
import org.bukkit.entity.Entity
import org.bukkit.entity.EvokerFangs
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Vex
import org.bukkit.persistence.PersistentDataType
import java.util.UUID

// The iceologer's vexes and her visual-only evoker fangs.
object Conclave {
    private class Summon(val vex: Vex, val until: Int)

    private val FANG = NamespacedKey("lineage", "iceologer_fang")
    private val owned = HashMap<UUID, MutableList<Summon>>()
    private val owners = HashMap<UUID, UUID>()

    fun vex(owner: Player, at: Location, ticks: Int, damage: Double, target: LivingEntity?): Vex {
        val vex = at.world.spawn(at, Vex::class.java) {
            it.isPersistent = false
            it.limitedLifetimeTicks = ticks + 20
            it.getAttribute(org.bukkit.attribute.Attribute.ATTACK_DAMAGE)?.baseValue = damage
            it.target = target
            Summons.mark(it)
        }
        owned.getOrPut(owner.uniqueId) { ArrayList() } += Summon(vex, Bukkit.getCurrentTick() + ticks)
        owners[vex.uniqueId] = owner.uniqueId
        return vex
    }

    fun ownerOf(entity: Entity): Player? = owners[entity.uniqueId]?.let(Bukkit::getPlayer)

    fun fang(at: Location, delay: Int): EvokerFangs = at.world.spawn(at, EvokerFangs::class.java) {
        it.attackDelay = delay
        it.persistentDataContainer.set(FANG, PersistentDataType.BYTE, 1)
    }

    fun isFang(entity: Entity): Boolean = entity.persistentDataContainer.has(FANG)

    fun tick(owner: Player) {
        val list = owned[owner.uniqueId] ?: return
        val now = Bukkit.getCurrentTick()
        list.removeIf {
            val gone = !it.vex.isValid || it.vex.isDead || it.until <= now
            if (gone) {
                it.vex.remove()
                owners.remove(it.vex.uniqueId)
            }
            gone
        }
        if (owner.ticksLived % 10 != 0) return
        list.forEach { summon ->
            val current = summon.vex.target
            if (current == null || current.isDead || current == owner) {
                summon.vex.target = Friends.foes(owner, summon.vex.location, 16.0).filter { it !is Vex || ownerOf(it) == null }
                    .minByOrNull { it.location.distanceSquared(summon.vex.location) }
            }
        }
    }

    fun dismiss(owner: Player) {
        owned.remove(owner.uniqueId)?.forEach {
            owners.remove(it.vex.uniqueId)
            it.vex.remove()
        }
    }
}
