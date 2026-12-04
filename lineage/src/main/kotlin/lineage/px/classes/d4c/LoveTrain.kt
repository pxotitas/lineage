package lineage.px.classes.d4c

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.Sound
import lineage.px.core.vfx.Shapes

// D4C: Love Train. With the whole Saint's Corpse, a wall of light surrounds Valentine: nothing reaches him,
// and part of every misfortune aimed at him lands on whoever sent it.
class LoveTrain(private val owner: D4cClass) : Ability("love_train", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 6.0)
        owner.loveTrain[player.uniqueId] = Bukkit.getCurrentTick() + ticks
        var age = 0
        context.services.vfx.particles.animate(ticks) { _ ->
            if (!player.isOnline || age++ % 3 != 0) return@animate
            context.services.vfx.particles.dust(Shapes.sphere(player.location.add(0.0, 1.0, 0.0), 1.6, 30), Color.fromRGB(255, 240, 180), 0.7f)
        }
        player.world.playSound(player.location, Sound.BLOCK_BEACON_ACTIVATE, 1f, 1.6f)
        context.services.messages.actionBar(player, "classes.d4c.shout.love-train")
        return CastResult.Ok
    }
}
