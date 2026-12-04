package lineage.px.classes.star_platinum

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.model.StandFollower
import lineage.px.core.status.StatusType
import org.bukkit.Material
import org.bukkit.Sound

// Star Platinum flicks a ball bearing faster than a bullet. It staggers whoever it hits.
class BearingShot : Ability("bearing_shot", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        context.services.stands.show(player, StarPlatinumClass.STAND, 15, StandFollower.Anchor.FRONT, "punch")
        val direction = player.eyeLocation.direction
        context.services.shots.fire(player, player.eyeLocation.add(direction.clone().multiply(0.6)), direction.multiply(context.param("speed", 3.0)),
            Material.IRON_NUGGET, 20, 0.25, 0.3f) { target ->
            context.services.damage.deal(player, target, context.param("damage", 6.0), DamageKind.PROJECTILE)
            context.services.status.apply(target, StatusType.STUN, context.ticks("stun", 0.4), player)
        }
        player.world.playSound(player.location, Sound.ENTITY_ARROW_SHOOT, 1f, 2f)
        return CastResult.Ok
    }
}
