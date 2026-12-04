package lineage.px.classes.stone_free

import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import java.util.UUID

// A thin string stretched from Jolyne along where she faces. Whoever walks through it is tied in place.
// Web (keystone): three strings in a fan.
class StringTrap : Ability("string_trap", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val from = player.location.add(0.0, 0.6, 0.0)
        val angles = if (context.has("web")) listOf(-0.5, 0.0, 0.5) else listOf(0.0)
        val caught = HashSet<UUID>()
        angles.forEach { angle ->
            val direction = player.eyeLocation.direction.setY(0).normalize().rotateAroundY(angle)
            string(context, from, from.clone().add(direction.multiply(context.param("length", 8.0))), caught)
        }
        player.world.playSound(player.location, Sound.ENTITY_SPIDER_STEP, 1f, 1.6f)
        return CastResult.Ok
    }

    private fun string(context: CastContext, from: Location, to: Location, caught: MutableSet<UUID>) {
        val player = context.player
        val points = Shapes.line(from, to, 0.5)
        val middle = from.clone().add(to.clone().subtract(from).multiply(0.5))
        var pulses = 0
        Zones.run(context, { middle }, from.distance(to) / 2 + 1, context.ticks("lifetime", 15.0), 2) { inside, _ ->
            if (pulses++ % 3 == 0) context.services.vfx.particles.dust(points.filter { player.location.distanceSquared(it) < 64 }, Color.fromRGB(80, 140, 255), 0.4f)
            inside.filterNot { Allies.allied(player, it) || it.uniqueId in caught }.filter { crosses(it, from, to) }.forEach {
                caught += it.uniqueId
                context.services.status.apply(it, StatusType.ROOT, context.ticks("root", 1.0), player)
                it.world.playSound(it.location, Sound.ENTITY_SPIDER_HURT, 0.8f, 1.6f)
            }
        }
    }

    private fun crosses(entity: LivingEntity, from: Location, to: Location): Boolean {
        val a = from.toVector()
        val ab = to.toVector().subtract(a)
        val t = (entity.location.toVector().subtract(a).dot(ab) / ab.lengthSquared()).coerceIn(0.0, 1.0)
        val closest = a.clone().add(ab.multiply(t))
        val dy = entity.location.y - closest.y
        return dy in -1.2..1.2 && entity.location.toVector().setY(closest.y).distanceSquared(closest) < 0.5
    }
}
