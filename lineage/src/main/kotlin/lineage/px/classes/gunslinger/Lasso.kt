package lineage.px.classes.gunslinger

import lineage.px.classes.common.Hitscan
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Color
import org.bukkit.Sound
import kotlin.math.min

// A lasso along the line of sight: the first one caught is yanked over and held for a moment.
class Lasso : Ability("lasso", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val line = Hitscan.line(player, context.param("range", 12.0), 0.4)
        val target = line.targets.firstOrNull()
        Hitscan.draw(context.services.vfx.particles, player, target?.location?.add(0.0, 1.0, 0.0) ?: line.end, Color.fromRGB(150, 110, 70), 0.6f, 0.4)
        player.world.playSound(player.location, Sound.ENTITY_FISHING_BOBBER_THROW, 1f, 0.8f)
        target ?: return CastResult.Ok
        context.services.damage.deal(player, target, context.param("damage", 2.0))
        val pull = player.location.toVector().subtract(target.location.toVector())
        val distance = pull.length()
        if (distance > 1.5) target.velocity = pull.setY(0).normalize().multiply(min(2.0, distance * 0.18 * context.param("pull", 1.0))).setY(0.35)
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (target.isValid && !target.isDead) context.services.status.apply(target, StatusType.ROOT, context.ticks("root", 0.5), player)
        }, 8L)
        return CastResult.Ok
    }
}
