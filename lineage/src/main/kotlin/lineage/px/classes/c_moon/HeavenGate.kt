package lineage.px.classes.c_moon

import org.bukkit.World
import org.bukkit.entity.Player

// Made in Heaven's conditions: enough levels, high enough, outdoors at night under a new moon.
object HeavenGate {
    private const val NEW_MOON = 4L

    fun open(player: Player, level: Int, height: Double, current: Int): Boolean {
        val world = player.world
        if (current < level || world.environment != World.Environment.NORMAL) return false
        if (player.location.y < height) return false
        if (world.time !in 13000L..23000L) return false
        if ((world.fullTime / 24000L) % 8L != NEW_MOON) return false
        return world.getHighestBlockYAt(player.location) <= player.location.blockY
    }
}
