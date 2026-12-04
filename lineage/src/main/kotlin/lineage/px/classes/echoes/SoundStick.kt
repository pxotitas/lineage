package lineage.px.classes.echoes

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import lineage.px.core.status.StatusType
import org.bukkit.Particle
import org.bukkit.Sound

// Act 1 sticks a written sound onto the target: it keeps ringing, hurting and slowing them. Loud Heart also silences.
class SoundStick : Ability("sound_stick", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 10.0), 0.6) ?: return CastResult.Fail("cast.no-target")
        context.services.stands.show(player, EchoesClass.STAND, 15, StandFollower.Anchor.FRONT, "punch")
        val hits = context.paramInt("hits", 4)
        context.services.bleed.apply(player, target, context.param("damage", 1.0), hits, 15L)
        context.services.status.apply(target, StatusType.SLOW, hits * 15, player, context.param("slow", 0.2))
        if (context.has("loud_heart")) context.services.status.apply(target, StatusType.SILENCE, context.ticks("silence", 1.5), player)
        context.services.vfx.particles.animate(hits * 15) {
            if (target.isValid) target.world.spawnParticle(Particle.NOTE, target.location.add(0.0, target.height + 0.3, 0.0), 1, 0.2, 0.1, 0.2, 1.0)
        }
        player.world.playSound(target.location, Sound.BLOCK_NOTE_BLOCK_BELL, 1f, 1.6f)
        return CastResult.Ok
    }
}
