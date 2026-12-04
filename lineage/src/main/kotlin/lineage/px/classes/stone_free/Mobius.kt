package lineage.px.classes.stone_free

import lineage.px.classes.common.Spatial
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Sound

// Jolyne turns her body into a Möbius strip: most damage slides off and space-bending powers can't grab her.
// Unravel (keystone): it also frees her from roots, slows and grabs.
class Mobius(private val owner: StoneFreeClass) : Ability("mobius", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 5.0)
        owner.mobiusUntil(player, ticks)
        Spatial.protect(player, ticks)
        if (context.has("unravel")) {
            listOf(StatusType.ROOT, StatusType.SLOW, StatusType.HEAVY, StatusType.SNAIL, StatusType.GRAB).forEach { context.services.status.clear(player, it) }
        }
        var age = 0
        context.services.vfx.particles.animate(ticks) { progress ->
            if (!player.isOnline || age++ % 3 != 0) return@animate
            context.services.vfx.particles.dust(Shapes.helix(player.location, 0.8, 2.0, 1.5 + progress, 20), Color.fromRGB(80, 140, 255), 0.6f)
        }
        player.world.playSound(player.location, Sound.ENTITY_ELDER_GUARDIAN_CURSE, 0.5f, 1.8f)
        context.services.messages.actionBar(player, "classes.stone_free.shout.mobius")
        return CastResult.Ok
    }
}
