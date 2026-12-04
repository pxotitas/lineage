package lineage.px.core.projectile

import lineage.px.core.model.ModelProp
import org.bukkit.FluidCollisionMode
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.entity.Display
import org.bukkit.entity.ItemDisplay
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack
import org.bukkit.plugin.Plugin
import org.bukkit.util.Transformation
import org.bukkit.util.Vector
import org.joml.Quaternionf
import org.joml.Vector3f

class Shots(plugin: Plugin) {
    private val active = mutableListOf<Shot>()

    // Whether a point is inside stopped time; wired once The World's time stop exists.
    var frozenAt: (Location) -> Boolean = { false }

    init {
        plugin.server.scheduler.runTaskTimer(plugin, Runnable { tick() }, 1L, 1L)
    }

    fun fire(
        owner: Player,
        from: Location,
        velocity: Vector,
        item: Material?,
        maxAge: Int = 40,
        radius: Double = 0.35,
        scale: Float = 0.6f,
        model: String? = null,
        onHit: (LivingEntity) -> Unit,
    ): Shot {
        val prop = model?.let { ModelProp.spawn(it, from.clone().setDirection(velocity)) }
        val display = item?.takeIf { prop == null }?.let {
            from.world.spawn(from, ItemDisplay::class.java) { display ->
                display.setItemStack(ItemStack(item))
                display.isPersistent = false
                display.teleportDuration = 1
                display.billboard = Display.Billboard.FIXED
                display.transformation = orientation(velocity, scale)
            }
        }
        return Shot(owner, from.clone(), velocity.clone(), display, maxAge, radius, onHit).also {
            it.prop = prop
            active += it
        }
    }

    fun clear() {
        active.forEach {
            it.display?.remove()
            it.prop?.remove()
        }
        active.clear()
    }

    private fun tick() {
        active.removeIf { shot ->
            if (shot.dead || !shot.owner.isOnline) return@removeIf remove(shot)
            if (frozenAt(shot.location)) {
                if (++shot.ticksInStoppedTime > shot.stopAfterTicksInStoppedTime) return@removeIf false
            }
            if (++shot.age > shot.maxAge) {
                shot.onEnd?.invoke(shot.location.clone(), null)
                return@removeIf remove(shot)
            }
            shot.homing?.takeIf { it.isValid && !it.isDead }?.let { target ->
                val desired = target.location.add(0.0, target.height / 2, 0.0).toVector().subtract(shot.location.toVector()).normalize()
                val speed = shot.velocity.length()
                shot.velocity = shot.velocity.normalize().multiply(1 - shot.homingStrength).add(desired.multiply(shot.homingStrength)).normalize().multiply(speed)
            }
            val world = shot.location.world
            val distance = shot.velocity.length()
            if (distance < 1.0E-4) return@removeIf false
            val hit = world.rayTrace(shot.location, shot.velocity, distance, FluidCollisionMode.NEVER, true, shot.radius) {
                it is LivingEntity && it != shot.owner && it != shot.owner.vehicle && !it.isDead
            }
            val entity = hit?.hitEntity as? LivingEntity
            if (entity != null) {
                shot.onHit(entity)
                return@removeIf remove(shot)
            }
            if (hit?.hitBlock != null) {
                val normal = hit.hitBlockFace?.direction
                shot.onEnd?.invoke(hit.hitPosition.toLocation(world), normal)
                return@removeIf remove(shot)
            }
            shot.location.add(shot.velocity)
            shot.trail?.invoke(shot.location)
            shot.display?.let { display ->
                display.teleport(shot.location)
                display.transformation = orientation(shot.velocity, display.transformation.scale.x)
            }
            shot.prop?.move(shot.location.clone().setDirection(shot.velocity))
            false
        }
    }

    private fun remove(shot: Shot): Boolean {
        shot.dead = true
        shot.display?.remove()
        shot.prop?.remove()
        return true
    }

    private fun orientation(velocity: Vector, scale: Float): Transformation {
        val direction = Vector3f(velocity.x.toFloat(), velocity.y.toFloat(), velocity.z.toFloat())
        val rotation = if (direction.lengthSquared() < 1.0E-6f) Quaternionf() else Quaternionf().rotationTo(Vector3f(0f, 0f, 1f), direction.normalize())
        return Transformation(Vector3f(), rotation, Vector3f(scale), Quaternionf())
    }
}
