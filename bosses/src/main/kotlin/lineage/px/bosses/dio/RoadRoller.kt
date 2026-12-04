package lineage.px.bosses.dio

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import lineage.px.bosses.core.Move
import lineage.px.bosses.core.Steering
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.entity.BlockDisplay
import org.bukkit.entity.Player
import org.bukkit.util.Transformation
import org.joml.AxisAngle4f
import org.joml.Vector3f

// "ROAD ROLLER DA!" A big block falls on the marked circle.
class RoadRoller : Move("road_roller", 300, range = 20.0, phase = 2, weight = 2) {
    override fun use(boss: Boss, target: Player) {
        val spot = Steering.ground(target.location)
        boss.busy(36)
        boss.shout("road_roller")
        val roller = spot.world.spawn(spot.clone().add(-1.5, 12.0, -1.5), BlockDisplay::class.java) {
            it.block = Material.YELLOW_CONCRETE.createBlockData()
            it.transformation = Transformation(Vector3f(), AxisAngle4f(), Vector3f(3f, 2f, 3f), AxisAngle4f())
            it.isPersistent = false
        }
        val start = roller.location
        repeat(30) { i ->
            boss.ctx.later(i.toLong() + 1) { if (roller.isValid) roller.teleport(start.clone().subtract(0.0, 12.0 * (i + 1) / 30, 0.0)) }
        }
        boss.circle(spot, 4.0, 30, Color.fromRGB(255, 200, 0)) {
            Fx.blast(spot, 4.0)
            spot.world.playSound(spot, Sound.BLOCK_ANVIL_LAND, 2f, 0.5f)
            boss.around(spot, 4.0).forEach {
                boss.hit(it, 14.0)
                boss.status(it, "STUN", 20)
            }
        }
        boss.ctx.later(60) { roller.remove() }
    }
}
