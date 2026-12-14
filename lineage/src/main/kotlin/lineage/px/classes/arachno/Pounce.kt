package lineage.px.classes.arachno

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound

// A long predatory leap. Landing near an enemy bites it. No fall damage while it lasts.
class Pounce(private val owner: ArachnoClass) : Ability("pounce", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val dir = player.location.direction.setY(0).normalize()
        player.velocity = dir.multiply(context.param("power", 1.5)).setY(context.param("lift", 0.55))
        owner.leap(player, 60)
        player.world.playSound(player.location, Sound.ENTITY_SPIDER_HURT, 1f, 1.5f)
        var ticks = 0
        context.services.plugin.server.scheduler.runTaskTimer(context.services.plugin, java.util.function.Consumer { task ->
            ticks++
            if (!player.isOnline || ticks > 60) {
                owner.endLeap(player)
                task.cancel()
                return@Consumer
            }
            player.world.spawnParticle(Particle.ITEM_SLIME, player.location.add(0.0, 0.5, 0.0), 2, 0.1, 0.1, 0.1, 0.0)
            if (ticks < 4 || !player.isOnGround) return@Consumer
            Friends.foes(player, player.location, context.param("radius", 2.0)).forEach {
                context.services.damage.deal(player, it, context.param("damage", 5.0))
                owner.envenom(player, it, 1)
                owner.rally(player, it)
            }
            player.world.playSound(player.location, Sound.ENTITY_SPIDER_STEP, 1f, 0.7f)
            owner.endLeap(player)
            task.cancel()
        }, 0L, 1L)
        return CastResult.Ok
    }
}
