package lineage.px.classes.made_in_heaven

import lineage.px.classes.common.Blink
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity

// Several dashes in about a second, cutting everyone along each line. Untouchable (keystone): no damage while dashing.
class AfterimageRush(private val owner: MadeInHeavenClass) : Ability("afterimage_rush", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val dashes = context.paramInt("dashes", 4).coerceAtLeast(1)
        val interval = context.paramInt("interval-ticks", 5).coerceAtLeast(1)
        val width = context.param("width", 1.6)
        if (context.has("untouchable")) owner.shield(player, dashes * interval + 2)
        context.services.stands.show(player, MadeInHeavenClass.STAND, dashes * interval + 10, StandFollower.Anchor.FRONT, "barrage", loop = true)
        var age = 0
        context.services.vfx.particles.animate(dashes * interval) { _ ->
            if (age++ % interval != 0 || !player.isOnline || player.isDead) return@animate
            val from = player.location
            val to = Blink.ahead(player, context.param("distance", 3.5)) ?: return@animate
            to.yaw = from.yaw
            to.pitch = from.pitch
            player.teleport(to)
            val hit = HashSet<LivingEntity>()
            Shapes.line(from.clone().add(0.0, 1.0, 0.0), to.clone().add(0.0, 1.0, 0.0), 0.8).forEach { point ->
                hit += Targeting.radius(point, width, player)
            }
            hit.forEach { context.services.damage.deal(player, it, context.param("damage", 3.0), ignoreInvulnerability = true) }
            context.services.vfx.particles.dust(Shapes.line(from.clone().add(0.0, 1.0, 0.0), to.clone().add(0.0, 1.0, 0.0), 0.3), Color.fromRGB(170, 230, 255), 1.2f)
            player.world.playSound(player.location, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0.8f, 1.8f)
        }
        return CastResult.Ok
    }
}
