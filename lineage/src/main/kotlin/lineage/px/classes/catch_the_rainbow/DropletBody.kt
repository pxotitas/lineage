package lineage.px.classes.catch_the_rainbow

import lineage.px.classes.common.Blink
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.vfx.Shapes
import org.bukkit.Sound

// Blackmore breaks into raindrops: untouchable for a moment, then whole again a few blocks ahead.
class DropletBody(private val owner: CatchTheRainbowClass) : Ability("droplet_body", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val immune = context.ticks("immune", 1.0)
        owner.immune(player, immune)
        owner.drops(Shapes.sphere(player.location.add(0.0, 1.0, 0.0), 0.8, 40))
        player.world.playSound(player.location, Sound.WEATHER_RAIN_ABOVE, 1f, 1.8f)
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!player.isOnline) return@Runnable
            Blink.ahead(player, context.param("range", 8.0))?.let { player.teleport(it.setDirection(player.location.direction)) }
            owner.drops(Shapes.sphere(player.location.add(0.0, 1.0, 0.0), 0.8, 40))
            player.fallDistance = 0f
        }, immune.toLong())
        return CastResult.Ok
    }
}
