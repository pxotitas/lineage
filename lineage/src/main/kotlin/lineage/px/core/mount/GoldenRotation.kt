package lineage.px.core.mount

import org.bukkit.entity.Player
import java.util.UUID

// The Golden Rotation meter (0..100) shared by Gyro and Johnny: riding fills it, the golden shot spends it.
class GoldenRotation(private val mounts: MountService) {
    private val charge = HashMap<UUID, Double>()
    private val last = HashMap<UUID, org.bukkit.Location>()

    // Extra fill rate from outside (Saint's Corpse); wired by the plugin.
    var boost: (Player) -> Double = { 1.0 }

    fun charge(player: Player): Double = charge[player.uniqueId] ?: 0.0

    fun full(player: Player): Boolean = charge(player) >= 100.0

    fun spend(player: Player): Boolean {
        if (!full(player)) return false
        charge[player.uniqueId] = 0.0
        return true
    }

    fun add(player: Player, amount: Double) {
        charge[player.uniqueId] = (charge(player) + amount * boost(player)).coerceIn(0.0, 100.0)
    }

    // Called every tick by riding classes: distance travelled on the class horse fills the meter.
    fun ride(player: Player, perBlock: Double) {
        val now = player.location
        val before = last.put(player.uniqueId, now)
        if (mounts.riding(player) == null || before == null || before.world != now.world) return
        add(player, before.distance(now).coerceAtMost(2.0) * perBlock)
    }

    fun forget(player: Player) {
        charge.remove(player.uniqueId)
        last.remove(player.uniqueId)
    }
}
