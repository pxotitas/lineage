package lineage.px.classes.killer_queen

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity

// "Look over here!" A little tank that hunts the warmest thing nearby and blows up on it.
class SheerHeartAttack(private val owner: KillerQueenClass) : Ability("sheer_heart_attack", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val range = context.param("range", 20.0)
        val prey = player.getNearbyEntities(range, range, range).filterIsInstance<LivingEntity>()
            .maxByOrNull { (if (it.fireTicks > 0) 100.0 else 0.0) + (if (it is org.bukkit.entity.Player) 10.0 else 0.0) - it.location.distance(player.location) }
        val direction = player.location.direction.setY(0).normalize()
        val shot = context.services.shots.fire(player, player.location.add(direction.clone()).add(0.0, 0.4, 0.0), direction.multiply(context.param("speed", 0.5)),
            Material.TNT_MINECART, context.ticks("lifetime", 8.0), 0.6, 0.5f, "sheer_heart_attack") { target ->
            owner.explode(player, target.location.add(0.0, 0.5, 0.0), context.param("radius", 3.0), context.param("damage", 7.0))
        }
        shot.homing = prey
        shot.homingStrength = context.param("homing", 0.2)
        shot.onEnd = { at, _ -> owner.explode(player, at, context.param("radius", 3.0), context.param("damage", 7.0) / 2) }
        player.world.playSound(player.location, Sound.ENTITY_MINECART_RIDING, 0.6f, 1.6f)
        context.services.messages.actionBar(player, "classes.killer_queen.shout.sheer")
        return CastResult.Ok
    }
}
