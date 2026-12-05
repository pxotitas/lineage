package lineage.px.classes.beastmaster

import lineage.px.classes.common.Pack
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A whip crack in a short cone: damage and slow. The crack also spurs her animals nearby (Speed).
class Whip : Ability("whip", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val range = context.param("range", 5.0)
        val arc = context.param("arc", 60.0)
        Targeting.cone(player, range, arc).forEach {
            if (!context.services.damage.deal(player, it, context.param("damage", 4.0))) return@forEach
            context.services.status.apply(it, StatusType.SLOW, context.ticks("slow-duration", 1.5), player, context.param("slow", 0.3))
        }
        context.services.vfx.particles.dust(Shapes.arc(player.location.add(0.0, 1.2, 0.0), player.location.direction, range * 0.9, arc, 14), Color.fromRGB(120, 80, 45), 0.7f)
        val radius = context.param("spur-radius", 15.0)
        val spurred: List<LivingEntity> = Pack.of(player) + listOfNotNull(context.services.mounts.mount(player))
        spurred.filter { it.world == player.world && it.location.distanceSquared(player.location) <= radius * radius }.forEach {
            it.addPotionEffect(PotionEffect(PotionEffectType.SPEED, context.ticks("spur", 4.0), 1, true, true, false))
        }
        player.world.playSound(player.location, Sound.ENTITY_PLAYER_ATTACK_KNOCKBACK, 1f, 1.8f)
        return CastResult.Ok
    }
}
