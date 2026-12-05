package lineage.px.classes.druid

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Sound
import kotlin.random.Random

// Roots rise in the aimed circle after a short warning and hold everyone inside. Deep Roots makes them take more damage.
class Roots(private val owner: DruidClass) : Ability("roots", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val center = Props.ground(Zones.aimed(context, context.param("range", 16.0)).add(0.0, 1.0, 0.0)) ?: return CastResult.Fail("cast.no-target")
        val radius = context.param("radius", 4.0)
        player.world.playSound(player.location, Sound.BLOCK_ROOTS_PLACE, 1f, 0.7f)
        context.services.vfx.telegraph.circle(center, radius, context.paramInt("windup-ticks", 12), Color.fromRGB(110, 80, 50)) {
            val ticks = context.ticks("root", 1.5)
            Friends.foes(player, center, radius).forEach {
                context.services.status.apply(it, StatusType.ROOT, ticks, player)
                owner.rooted(it, ticks)
                Props.block(context.services.plugin, it.location, Material.MANGROVE_ROOTS.createBlockData(), ticks, 0.9f, 0.8f)
            }
            repeat(6) {
                val at = center.clone().add(Random.nextDouble(-radius, radius) * 0.7, 0.0, Random.nextDouble(-radius, radius) * 0.7)
                Props.ground(at.add(0.0, 1.0, 0.0))?.let { Props.block(context.services.plugin, it, Material.HANGING_ROOTS.createBlockData(), 30, 0.8f, 0.8f) }
            }
            center.world.playSound(center, Sound.BLOCK_ROOTS_BREAK, 1.2f, 0.6f)
        }
        return CastResult.Ok
    }
}
