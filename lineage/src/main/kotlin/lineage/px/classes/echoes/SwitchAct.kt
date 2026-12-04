package lineage.px.classes.echoes

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.model.StandFollower
import org.bukkit.Particle
import org.bukkit.Sound

// Echoes sheds its shell and becomes the next Act. Act 4 (keystone) makes switching free.
class SwitchAct(private val owner: EchoesClass) : Ability("switch_act", AbilitySlot.FORM) {
    override fun check(context: CastContext): CastResult =
        if (owner.unlockedActs(context.player) < 2) CastResult.Fail("classes.echoes.one-act") else CastResult.Ok

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val act = owner.nextAct(player)
        context.services.stands.show(player, EchoesClass.STAND, 30, StandFollower.Anchor.SHOULDER, "summon")
        player.world.spawnParticle(Particle.NOTE, player.location.add(0.0, 2.0, 0.0), 10, 0.5, 0.3, 0.5, 1.0)
        player.world.playSound(player.location, Sound.ENTITY_TURTLE_EGG_HATCH, 1f, 1.4f)
        context.services.messages.actionBar(player, "classes.echoes.act", "act" to act.toString())
        return if (context.has("act_four")) CastResult.Cooldown(0) else CastResult.Ok
    }
}
