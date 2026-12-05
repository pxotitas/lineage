package lineage.px.classes.sporeling

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Sound
import java.util.UUID
import kotlin.math.cos
import kotlin.math.sin

// A ring of giant mushrooms. Enemies crossing its edge get stuck and hurt once each; allies inside heal every second.
class FairyRing(private val owner: SporelingClass) : Ability("fairy_ring", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val center = player.location
        val radius = context.param("radius", 7.0)
        val ticks = context.ticks("duration", 10.0)
        context.services.messages.actionBar(player, "classes.sporeling.shout.fairy_ring")
        context.services.vfx.telegraph.circle(center, radius, context.paramInt("windup-ticks", 20), Color.fromRGB(200, 60, 60)) {
            val caps = context.paramInt("caps", 14)
            repeat(caps) { i ->
                val angle = Math.PI * 2 * i / caps
                val at = center.clone().add(cos(angle) * radius, 1.0, sin(angle) * radius)
                val block = if (i % 2 == 0) Material.RED_MUSHROOM_BLOCK else Material.BROWN_MUSHROOM_BLOCK
                Props.ground(at)?.let {
                    Props.block(context.services.plugin, it.clone().add(-0.4, 1.2, -0.4), block.createBlockData(), ticks, 1.4f, 0.5f)
                    Props.block(context.services.plugin, it.clone().add(-0.2, 0.0, -0.2), Material.MUSHROOM_STEM.createBlockData(), ticks, 0.4f, 1.2f)
                }
            }
            watch(context, center, radius, ticks)
            center.world.playSound(center, Sound.BLOCK_FUNGUS_PLACE, 1.6f, 0.5f)
        }
        return CastResult.Ok
    }

    private fun watch(context: CastContext, center: org.bukkit.Location, radius: Double, ticks: Int) {
        val player = context.player
        val inside = HashMap<UUID, Boolean>()
        val caught = HashSet<UUID>()
        var age = 0
        context.services.vfx.particles.animate(ticks) { _ ->
            if (!player.isOnline) return@animate
            Friends.foes(player, center, radius + 3).forEach { foe ->
                val now = foe.location.distanceSquared(center) <= radius * radius
                val was = inside.put(foe.uniqueId, now)
                if (was != null && was != now && caught.add(foe.uniqueId)) {
                    context.services.status.apply(foe, StatusType.ROOT, context.ticks("root", 1.0), player)
                    owner.spore(player, foe, context.param("damage", 5.0))
                    foe.world.playSound(foe.location, Sound.BLOCK_ROOTS_BREAK, 1f, 0.8f)
                }
            }
            if (age++ % 20 == 0) Friends.around(player, center, radius).forEach { it.heal(context.param("heal", 1.0)) }
        }
    }
}
