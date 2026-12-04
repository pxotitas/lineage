package lineage.px.classes.king_crimson

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Bukkit
import org.bukkit.Sound

// Epitaph sees a few seconds ahead: the next hit in that window misses, and the user ends up behind the attacker.
class Epitaph(private val owner: KingCrimsonClass) : Ability("epitaph", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 2.0)
        owner.epitaphUntil[player.uniqueId] = Bukkit.getCurrentTick() + ticks
        owner.showEpitaphFace(player, ticks)
        player.playSound(player.location, Sound.BLOCK_AMETHYST_BLOCK_CHIME, 1f, 0.6f)
        context.services.messages.actionBar(player, "classes.king_crimson.shout.epitaph")
        return CastResult.Ok
    }
}
