package lineage.px.classes.stone_mask

import lineage.px.classes.common.Hitscan
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import org.bukkit.Color
import org.bukkit.Sound

// Space Ripper Stingy Eyes: two jets of fluid from the eyes, fast enough to cut through anything in a line.
class StingyEyes : Ability("stingy_eyes", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val line = Hitscan.line(player, context.param("range", 16.0), 0.3)
        Hitscan.draw(context.services.vfx.particles, player, line.end, Color.fromRGB(200, 230, 255), 0.6f, 0.25)
        line.targets.take(context.paramInt("pierce", 2)).forEach {
            context.services.damage.deal(player, it, context.param("damage", 7.0), DamageKind.MAGIC)
        }
        player.world.playSound(player.location, Sound.ENTITY_PLAYER_SPLASH_HIGH_SPEED, 1f, 2f)
        context.services.messages.actionBar(player, "classes.stone_mask.shout.eyes")
        return CastResult.Ok
    }
}
