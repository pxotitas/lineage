package lineage.px.classes.hamon

import lineage.px.classes.common.Hitscan
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Color
import org.bukkit.Sound

// The shoulder pops out and the arm reaches six blocks. Painful, but it lands.
class ZoomPunch(owner: HamonClass) : HamonTechnique(owner, "zoom_punch", AbilitySlot.PRIMARY_2) {
    override fun technique(context: CastContext): CastResult {
        val player = context.player
        val line = Hitscan.line(player, context.param("range", 6.0), 0.4)
        Hitscan.draw(context.services.vfx.particles, player, line.end, Color.fromRGB(255, 220, 60), 1.0f, 0.3)
        line.targets.firstOrNull()?.let { owner.ripple(context, it, context.param("damage", 5.0)) }
        player.world.playSound(player.location, Sound.ENTITY_PLAYER_ATTACK_KNOCKBACK, 1f, 1.4f)
        return CastResult.Ok
    }
}
