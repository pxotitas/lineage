package lineage.px.core.lineage

import org.bukkit.NamespacedKey
import org.bukkit.entity.Entity
import org.bukkit.persistence.PersistentDataType

// Anything a class brings into the world (copies, raptors, servants). Summons give no XP when killed.
object Summons {
    private val TAG = NamespacedKey("lineage", "summon")

    fun mark(entity: Entity) = entity.persistentDataContainer.set(TAG, PersistentDataType.BYTE, 1)

    fun isSummon(entity: Entity): Boolean = entity.persistentDataContainer.has(TAG)
}
