package lineage.px.classes.d4c

import io.papermc.paper.datacomponent.item.ResolvableProfile
import lineage.px.core.lineage.Summons
import org.bukkit.Location
import org.bukkit.entity.Mannequin
import org.bukkit.entity.Player
import java.util.UUID

// Valentine's other selves: mannequins wearing his skin. They give no XP and never outlive him.
class Copies {
    private val owned = HashMap<UUID, MutableList<Mannequin>>()

    fun spawn(owner: Player, at: Location): Mannequin {
        val copy = at.world.spawn(at, Mannequin::class.java) {
            it.isPersistent = false
            it.profile = ResolvableProfile.resolvableProfile(owner.playerProfile)
            it.customName(owner.displayName())
            it.isCustomNameVisible = false
            Summons.mark(it)
        }
        owned.getOrPut(owner.uniqueId) { mutableListOf() } += copy
        return copy
    }

    fun of(owner: Player): List<Mannequin> = owned[owner.uniqueId]?.filter { it.isValid }.orEmpty()

    fun latest(owner: Player): Mannequin? = of(owner).lastOrNull()

    fun remove(owner: Player, copy: Mannequin) {
        copy.remove()
        owned[owner.uniqueId]?.remove(copy)
    }

    fun clear(owner: Player) {
        owned.remove(owner.uniqueId)?.forEach { it.remove() }
    }
}
