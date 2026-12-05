package lineage.px.classes.jungle_shaman

import org.bukkit.NamespacedKey
import org.bukkit.entity.Entity
import org.bukkit.entity.Player
import org.bukkit.persistence.PersistentDataType

// The shaman's shoulder parrot. It never flies off; if it ever goes missing a new one lands.
@Suppress("DEPRECATION")
object Parrot {
    private val TAG = NamespacedKey("lineage", "shaman_parrot")

    fun tagged(entity: Entity): Boolean = entity.persistentDataContainer.has(TAG)

    fun keep(player: Player) {
        if (player.shoulderEntityLeft != null) return
        val parrot = player.world.spawn(player.location.add(0.0, 2.0, 0.0), org.bukkit.entity.Parrot::class.java) {
            it.isPersistent = false
            it.isTamed = true
            it.owner = player
            it.variant = org.bukkit.entity.Parrot.Variant.GREEN
            it.persistentDataContainer.set(TAG, PersistentDataType.BYTE, 1)
        }
        player.shoulderEntityLeft = parrot
    }

    fun clear(player: Player) {
        if (player.shoulderEntityLeft?.let(::tagged) == true) player.shoulderEntityLeft = null
    }
}
