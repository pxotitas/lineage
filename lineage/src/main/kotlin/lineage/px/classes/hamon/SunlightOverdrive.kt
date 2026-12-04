package lineage.px.classes.hamon

import lineage.px.classes.common.Hitscan
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import org.bukkit.Color
import org.bukkit.Sound

// "Sunlight Yellow Overdrive!" A punch full of sunlight; twice as strong on the undead.
class SunlightOverdrive(owner: HamonClass) : HamonTechnique(owner, "sunlight_overdrive", AbilitySlot.PRIMARY_1) {
    override fun technique(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("reach", 3.5), 0.7) ?: return CastResult.Fail("cast.no-target")
        owner.ripple(context, target, context.param("damage", 6.0))
        if (context.has("ripple_chain")) {
            Targeting.radius(target.location, context.param("chain-range", 4.0), player).firstOrNull { it != target }?.let {
                Hitscan.draw(context.services.vfx.particles, player, it.eyeLocation, Color.fromRGB(255, 220, 60), 0.7f, 0.5)
                owner.ripple(context, it, context.param("damage", 6.0) / 2)
            }
        }
        player.world.playSound(player.location, Sound.BLOCK_BEACON_POWER_SELECT, 0.8f, 1.8f)
        context.services.messages.actionBar(player, "classes.hamon.shout.overdrive")
        return CastResult.Ok
    }
}
