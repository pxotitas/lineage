package lineage.px.classes.echoes

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.status.StatusType
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A sound written straight into someone's head: they can't think straight or focus their powers.
class Whisper : Ability("whisper", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 12.0), 0.6) ?: return CastResult.Fail("cast.no-target")
        val ticks = context.ticks("duration", 3.0)
        target.addPotionEffect(PotionEffect(PotionEffectType.NAUSEA, ticks + 40, 0, true, false, false))
        target.addPotionEffect(PotionEffect(PotionEffectType.DARKNESS, ticks, 0, true, false, false))
        context.services.status.apply(target, StatusType.SILENCE, context.ticks("silence", 1.5), player)
        player.world.playSound(target.location, Sound.AMBIENT_CAVE, 1f, 1.5f)
        return CastResult.Ok
    }
}
