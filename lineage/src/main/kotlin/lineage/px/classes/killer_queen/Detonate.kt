package lineage.px.classes.killer_queen

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Bukkit
import org.bukkit.entity.LivingEntity

// *click* The First Bomb goes off, wherever it is.
class Detonate(private val owner: KillerQueenClass) : Ability("detonate", AbilitySlot.PRIMARY_2) {
    override fun check(context: CastContext): CastResult =
        if (context.player.uniqueId in owner.bombs) CastResult.Ok else CastResult.Fail("classes.killer_queen.no-bomb")

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val bomb = owner.bombs.remove(player.uniqueId) ?: return CastResult.Fail("classes.killer_queen.no-bomb")
        val at = bomb.entity?.let { (Bukkit.getEntity(it) as? LivingEntity)?.takeIf { e -> e.isValid }?.location?.add(0.0, 1.0, 0.0) } ?: bomb.at
            ?: return CastResult.Fail("classes.killer_queen.no-bomb")
        if (at.world != player.world || at.distance(player.location) > context.param("max-distance", 60.0)) return CastResult.Fail("classes.killer_queen.too-far")
        owner.explode(player, at, context.param("radius", 3.5), context.param("damage", 9.0))
        context.services.messages.actionBar(player, "classes.killer_queen.shout.click")
        return CastResult.Ok
    }
}
