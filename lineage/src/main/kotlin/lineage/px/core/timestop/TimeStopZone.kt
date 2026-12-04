package lineage.px.core.timestop

import org.bukkit.Location
import org.bukkit.entity.Player
import java.util.UUID

// One stopped-time bubble. It follows its owner; inside it only the owner (and those who resist for a moment) can act.
class TimeStopZone(val id: Int, val owner: Player, val radius: Double, var until: Int) {
    val frozen = HashSet<UUID>()
    val resisting = HashMap<UUID, Int>()
    val pending = HashMap<UUID, MutableList<Pair<UUID, Double>>>()
    val rollerUsed = HashSet<UUID>()

    val center: Location get() = owner.location

    fun contains(at: Location): Boolean = at.world == owner.world && at.distanceSquared(owner.location) <= radius * radius
}
