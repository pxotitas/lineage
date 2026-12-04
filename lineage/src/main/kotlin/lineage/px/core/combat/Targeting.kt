package lineage.px.core.combat

import org.bukkit.Location
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import kotlin.math.cos

object Targeting {
    fun look(player: Player, range: Double, width: Double = 0.5): LivingEntity? =
        player.world.rayTraceEntities(player.eyeLocation, player.eyeLocation.direction, range, width) {
            it != player && it is LivingEntity && !it.isDead && it != player.vehicle
        }?.hitEntity as? LivingEntity

    fun cone(player: Player, range: Double, degrees: Double): List<LivingEntity> {
        val eye = player.eyeLocation
        val forward = eye.direction.normalize()
        val threshold = cos(Math.toRadians(degrees / 2))
        return player.getNearbyEntities(range, range, range).filterIsInstance<LivingEntity>().filter { target ->
            if (target.isDead || target == player.vehicle) return@filter false
            val to = target.location.add(0.0, target.height / 2, 0.0).toVector().subtract(eye.toVector())
            to.length() <= range && to.normalize().dot(forward) >= threshold
        }
    }

    fun radius(center: Location, radius: Double, exclude: LivingEntity?): List<LivingEntity> =
        center.getNearbyEntities(radius, radius, radius).filterIsInstance<LivingEntity>()
            .filter { it != exclude && !it.isDead && it.location.distanceSquared(center) <= radius * radius }
}
