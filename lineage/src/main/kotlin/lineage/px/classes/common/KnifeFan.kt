package lineage.px.classes.common

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import org.bukkit.Material
import org.bukkit.Sound

// DIO's knives: a fan thrown at once. Thrown inside stopped time they hang in the air and fly when time resumes.
// Numbers: count, spread (degrees), speed, damage.
class KnifeFan(id: String, slot: AbilitySlot) : Ability(id, slot) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val count = context.paramInt("count", 5).coerceAtLeast(1)
        val spread = Math.toRadians(context.param("spread", 30.0))
        val inStop = context.services.timeStop.zoneOf(player) != null
        repeat(count) { i ->
            val angle = if (count == 1) 0.0 else -spread / 2 + spread * i / (count - 1)
            val direction = player.eyeLocation.direction.rotateAroundY(angle)
            val shot = context.services.shots.fire(player, player.eyeLocation.add(direction.clone().multiply(0.6)), direction.multiply(context.param("speed", 1.6)),
                Material.IRON_SWORD, 40, 0.3, 0.5f, "knife") { target ->
                context.services.damage.deal(player, target, context.param("damage", 2.5), DamageKind.PROJECTILE, ignoreInvulnerability = true)
            }
            if (inStop) shot.stopAfterTicksInStoppedTime = 3
        }
        player.world.playSound(player.location, Sound.ITEM_TRIDENT_THROW, 1f, 1.6f)
        return CastResult.Ok
    }
}
