package lineage.px.classes.pale_watcher

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Minions
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.Creaking

// A heart of resin beats at her feet. Two creakings fight for her and everything inside the radius is Marked.
class CreakingHeart(private val owner: PaleWatcherClass) : Ability("creaking_heart", AbilitySlot.ULTIMATE) {
    override fun check(context: CastContext): CastResult = if (owner.inForm(context.player)) CastResult.Fail("cast.blocked") else CastResult.Ok

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 10.0)
        val radius = context.param("radius", 8.0)
        val center = player.location
        val count = context.paramInt("creakings", 2)
        for (i in 0 until count) {
            val at = center.clone().add(Math.cos(Math.PI * i + 0.7) * 2, 0.0, Math.sin(Math.PI * i + 0.7) * 2)
            Minions.spawn(context.services.plugin, player, at, Creaking::class.java, ticks)
        }
        context.services.vfx.particles.animate(ticks) {
            context.services.vfx.particles.dust(Shapes.ring(center.clone().add(0.0, 0.1, 0.0), radius, 40), Color.fromRGB(195, 190, 180), 1.2f)
        }
        for (step in 0 until ticks / 20) {
            context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
                if (!player.isOnline || player.isDead) return@Runnable
                Friends.foes(player, center, radius).forEach { owner.mark(player, it, 40) }
            }, step * 20L)
        }
        player.world.playSound(center, Sound.BLOCK_CREAKING_HEART_SPAWN, 1.5f, 0.8f)
        context.services.messages.actionBar(player, "classes.pale_watcher.shout.creaking_heart")
        return CastResult.Ok
    }
}
