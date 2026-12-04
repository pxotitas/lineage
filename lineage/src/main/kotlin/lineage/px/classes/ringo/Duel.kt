package lineage.px.classes.ringo

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Duels
import lineage.px.core.combat.Targeting
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.Player

// "Welcome to the world of real men." Two duelists hurt each other more and everyone else less. Running far away breaks it.
class Duel : Ability("duel", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 20.0), 0.8) ?: return CastResult.Fail("cast.no-target")
        val ticks = context.ticks("duration", 15.0)
        Duels.start(player, target, ticks, context.param("bonus", 0.25), context.param("penalty", 0.25))
        var age = 0
        context.services.vfx.particles.animate(ticks) { _ ->
            if (age++ % 10 != 0 || Duels.of(player) == null || !target.isValid || target.world != player.world) return@animate
            context.services.vfx.particles.dust(Shapes.line(player.location.add(0.0, 1.0, 0.0), target.location.add(0.0, 1.0, 0.0), 1.0), Color.fromRGB(230, 200, 120), 0.6f)
        }
        player.world.playSound(player.location, Sound.ITEM_GOAT_HORN_SOUND_0, 0.6f, 1.2f)
        context.services.messages.actionBar(player, "classes.ringo.shout.duel")
        if (target is Player) context.services.messages.actionBar(target, "classes.ringo.shout.duel")
        return CastResult.Ok
    }
}
