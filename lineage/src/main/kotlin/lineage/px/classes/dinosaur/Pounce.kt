package lineage.px.classes.dinosaur

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.status.StatusType
import org.bukkit.Sound

// A raptor's leap: Diego springs forward and whatever he lands on is pinned and infected.
class Pounce(private val owner: DinosaurClass) : Ability("pounce", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        player.velocity = player.location.direction.setY(0).normalize().multiply(context.param("strength", 1.3)).setY(0.45)
        player.world.playSound(player.location, Sound.ENTITY_RAVAGER_ROAR, 0.6f, 1.6f)
        var age = 0
        var landed = false
        context.services.vfx.particles.animate(20) { _ ->
            if (landed || !player.isOnline) return@animate
            age++
            val hit = Targeting.radius(player.location, 1.6, player).firstOrNull() ?: if (age > 4 && !player.location.clone().subtract(0.0, 0.2, 0.0).block.isPassable) { landed = true; null } else null
            if (hit != null) {
                landed = true
                context.services.damage.deal(player, hit, context.param("damage", 5.0))
                context.services.status.apply(hit, StatusType.ROOT, context.ticks("pin", 1.0), player)
                owner.infect(player, hit, context.ticks("infection", 10.0))
            }
        }
        return CastResult.Ok
    }
}
