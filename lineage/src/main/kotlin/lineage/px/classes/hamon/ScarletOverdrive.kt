package lineage.px.classes.hamon

import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.combat.Targeting
import lineage.px.core.status.StatusType
import org.bukkit.Particle
import org.bukkit.Sound

// Scarlet Overdrive: a burning Ripple strike. The undead and vampires stay stunned longer.
class ScarletOverdrive(owner: HamonClass) : HamonTechnique(owner, "scarlet_overdrive", AbilitySlot.ULTIMATE) {
    override fun technique(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("reach", 4.0), 0.8) ?: return CastResult.Fail("cast.no-target")
        player.world.spawnParticle(Particle.FLAME, player.location.add(0.0, 1.2, 0.0), 30, 0.4, 0.4, 0.4, 0.05)
        owner.ripple(context, target, context.param("damage", 10.0), DamageKind.FIRE)
        target.fireTicks = maxOf(target.fireTicks, context.ticks("burn", 4.0))
        val stun = if (owner.vulnerable(target)) context.ticks("undead-stun", 2.5) else context.ticks("stun", 1.0)
        context.services.status.apply(target, StatusType.STUN, stun, player)
        player.world.playSound(player.location, Sound.ITEM_FIRECHARGE_USE, 1f, 0.8f)
        context.services.messages.actionBar(player, "classes.hamon.shout.scarlet")
        return CastResult.Ok
    }
}
