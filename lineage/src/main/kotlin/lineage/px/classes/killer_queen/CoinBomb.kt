package lineage.px.classes.killer_queen

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.util.Vector

// A flicked coin turned into a bomb: it blows up on whatever it hits first.
class CoinBomb(private val owner: KillerQueenClass) : Ability("coin_bomb", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val direction = player.eyeLocation.direction
        val radius = context.param("radius", 2.5)
        val damage = context.param("damage", 5.0)
        val shot = context.services.shots.fire(player, player.eyeLocation.add(direction.clone().multiply(0.5)),
            direction.multiply(context.param("speed", 1.2)).add(Vector(0.0, 0.1, 0.0)), Material.GOLD_NUGGET, 30, 0.3, 0.35f) { target ->
            owner.explode(player, target.location.add(0.0, 0.8, 0.0), radius, damage)
        }
        shot.onEnd = { at, _ -> owner.explode(player, at, radius, damage) }
        player.world.playSound(player.location, Sound.ENTITY_ITEM_PICKUP, 1f, 0.6f)
        return CastResult.Ok
    }
}
