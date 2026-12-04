package lineage.px.classes.hamon

import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// "NIGERUNDAYO!" The Joestar family's secret technique: run.
class Nigerundayo(owner: HamonClass) : HamonTechnique(owner, "nigerundayo", AbilitySlot.UTILITY) {
    override fun technique(context: CastContext): CastResult {
        val player = context.player
        listOf(StatusType.SLOW, StatusType.ROOT).forEach { context.services.status.clear(player, it) }
        player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, context.ticks("duration", 4.0), context.paramInt("speed-level", 2), true, true, true))
        context.services.messages.actionBar(player, "classes.hamon.shout.run")
        return CastResult.Ok
    }
}
