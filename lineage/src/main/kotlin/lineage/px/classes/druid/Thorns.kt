package lineage.px.classes.druid

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.block.data.Ageable
import java.util.UUID

// A row of thorns bursts out of the ground ahead. Sprouts show the row first; the bushes vanish a second later.
class Thorns : Ability("thorns", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val direction = player.location.direction.setY(0).normalize()
        val length = context.param("length", 8.0)
        val points = (1..length.toInt()).map { player.location.add(direction.clone().multiply(it.toDouble())) }
        val windup = context.paramInt("windup-ticks", 8).coerceAtLeast(1)
        var age = 0
        context.services.vfx.particles.animate(windup) { _ ->
            if (age++ % 2 == 0) context.services.vfx.particles.dust(Shapes.line(points.first().clone().add(0.0, 0.1, 0.0), points.last().clone().add(0.0, 0.1, 0.0), 0.5), Color.fromRGB(70, 140, 50), 0.7f)
            if (age == windup) burst(context, points)
        }
        player.world.playSound(player.location, Sound.BLOCK_SWEET_BERRY_BUSH_PLACE, 1f, 0.8f)
        return CastResult.Ok
    }

    private fun burst(context: CastContext, points: List<Location>) {
        val player = context.player
        val bush = Material.SWEET_BERRY_BUSH.createBlockData { (it as Ageable).age = 3 }
        val hit = HashSet<UUID>()
        val width = context.param("width", 1.5)
        points.forEach { point ->
            val ground = Props.ground(point.clone().add(0.0, 1.0, 0.0)) ?: return@forEach
            Props.block(context.services.plugin, ground, bush, 20)
            Friends.foes(player, ground, width / 2 + 0.5).filter { hit.add(it.uniqueId) }.forEach {
                context.services.damage.deal(player, it, context.param("damage", 4.0))
                context.services.status.apply(it, StatusType.SLOW, context.ticks("slow-duration", 1.5), player, context.param("slow", 0.3))
            }
        }
        player.world.playSound(player.location, Sound.BLOCK_SWEET_BERRY_BUSH_BREAK, 1.2f, 0.7f)
    }
}
