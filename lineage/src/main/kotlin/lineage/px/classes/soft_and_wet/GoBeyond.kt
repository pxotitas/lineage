package lineage.px.classes.soft_and_wet

import lineage.px.classes.common.Hitscan
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.model.StandFollower
import org.bukkit.Sound

// Go Beyond: a bubble that doesn't exist, spun from a single line. Instant, invisible, ignores armour.
// It Doesn't Exist (keystone): walls don't stop it either.
class GoBeyond : Ability("go_beyond", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val line = Hitscan.line(player, context.param("range", 30.0), 0.3, throughWalls = context.has("doesnt_exist"))
        val target = line.targets.firstOrNull() ?: return CastResult.Fail("cast.no-target")
        val stands = context.services.stands
        stands.show(player, SoftAndWetClass.STAND_BEYOND, 20, StandFollower.Anchor.FRONT, "punch") ||
            stands.show(player, SoftAndWetClass.STAND, 20, StandFollower.Anchor.FRONT, "punch")
        context.services.damage.deal(player, target, context.param("damage", 14.0), DamageKind.MAGIC, ignoreInvulnerability = true)
        target.world.playSound(target.location, Sound.ENTITY_PLAYER_ATTACK_CRIT, 1f, 0.5f)
        context.services.messages.actionBar(player, "classes.soft_and_wet.shout.beyond")
        return CastResult.Ok
    }
}
