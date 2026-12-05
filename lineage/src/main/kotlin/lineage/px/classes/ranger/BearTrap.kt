package lineage.px.classes.ranger

import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.combat.Targeting
import lineage.px.core.status.StatusType
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.BlockDisplay
import org.bukkit.util.Transformation
import org.joml.Quaternionf
import org.joml.Vector3f
import java.util.ArrayDeque

// A visible trap thrown on the ground. The first enemy to step on it is rooted and hurt. One at a time, three with Trapper.
class BearTrap(private val owner: RangerClass) : Ability("bear_trap", AbilitySlot.PRIMARY_2) {
    class Trap(val display: BlockDisplay) {
        var done = false

        fun close() {
            done = true
            display.remove()
        }
    }

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val at = ground(Zones.aimed(context, context.param("range", 8.0))) ?: return CastResult.Fail("cast.no-target")
        val trap = Trap(at.world.spawn(at, BlockDisplay::class.java) {
            it.isPersistent = false
            it.block = Material.HEAVY_WEIGHTED_PRESSURE_PLATE.createBlockData()
            it.transformation = Transformation(Vector3f(-0.5f, 0f, -0.5f), Quaternionf(), Vector3f(1f, 1f, 1f), Quaternionf())
        })
        val queue = owner.traps.getOrPut(player.uniqueId) { ArrayDeque() }
        queue.removeIf { it.done }
        queue.addLast(trap)
        val max = if (context.has("trapper")) context.paramInt("trapper-max", 3) else 1
        while (queue.size > max) queue.removeFirst().close()
        val radius = context.param("radius", 1.2)
        context.services.vfx.particles.animate(context.ticks("lifetime", 30.0)) { progress ->
            if (trap.done) return@animate
            if (progress >= 1.0 || !player.isOnline) {
                trap.close()
                return@animate
            }
            val foes = Targeting.radius(at, radius, player).filter { !Allies.allied(player, it) }
            if (foes.isEmpty()) return@animate
            trap.close()
            foes.forEach {
                context.services.damage.deal(player, it, context.param("damage", 4.0))
                context.services.status.apply(it, StatusType.ROOT, context.ticks("root", 2.0), player)
            }
            at.world.spawnParticle(Particle.BLOCK, at.clone().add(0.0, 0.2, 0.0), 20, 0.3, 0.1, 0.3, 0.0, Material.IRON_BLOCK.createBlockData())
            at.world.playSound(at, Sound.BLOCK_IRON_TRAPDOOR_CLOSE, 1.2f, 0.6f)
        }
        player.world.playSound(player.location, Sound.BLOCK_CHAIN_PLACE, 1f, 1f)
        return CastResult.Ok
    }

    private fun ground(from: Location): Location? {
        val at = from.clone()
        repeat(12) {
            if (!at.block.isPassable) return at.block.location.add(0.5, 1.0, 0.5)
            at.subtract(0.0, 1.0, 0.0)
        }
        return null
    }
}
