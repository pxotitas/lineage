package lineage.px.classes.c_moon

import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.model.StandFollower
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.entity.Entity
import org.bukkit.entity.Item
import org.bukkit.entity.Projectile
import org.bukkit.util.Vector

// Pucci becomes the centre of gravity: mobs and dropped items fall toward him, projectiles bend away.
// Event Horizon (keystone): everything inside gets hurt and projectiles fly back at whoever shot them.
class GravityField : Ability("gravity_field", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 7.0)
        val pull = context.param("pull", 0.35)
        val horizon = context.has("event_horizon")
        context.services.stands.show(player, CMoonClass.STAND, context.ticks("duration", 4.0), StandFollower.Anchor.SHOULDER)
        player.world.playSound(player.location, Sound.BLOCK_RESPAWN_ANCHOR_CHARGE, 1f, 0.6f)
        var pulse = 0
        Zones.run(context, { player.location.takeIf { player.isOnline && !player.isDead } }, radius, context.ticks("duration", 4.0), interval = 2,
            draw = { at, r -> context.services.vfx.particles.dust(Shapes.ring(at.clone().add(0.0, 0.2, 0.0), r, 36), Color.fromRGB(120, 200, 90), 1.1f) },
        ) { inside, at ->
            val hurt = horizon && pulse++ % 5 == 0
            inside.forEach { target ->
                target.velocity = toward(target.location.toVector(), at.toVector(), pull).add(Vector(0.0, target.velocity.y.coerceAtMost(0.1), 0.0))
                if (hurt) context.services.damage.deal(player, target, context.param("damage", 0.0), DamageKind.MAGIC, ignoreInvulnerability = true)
            }
            at.world.getNearbyEntities(at, radius, radius, radius).forEach { entity ->
                when (entity) {
                    is Item -> entity.velocity = toward(entity.location.toVector(), at.toVector(), pull)
                    is Projectile -> if (entity.shooter != player) deflect(entity, at.toVector(), context.param("deflect", 1.0), horizon)
                }
            }
        }
        return CastResult.Ok
    }

    private fun toward(from: Vector, to: Vector, speed: Double): Vector {
        val delta = to.clone().subtract(from).setY(0)
        return if (delta.lengthSquared() < 1.0) Vector() else delta.normalize().multiply(speed)
    }

    private fun deflect(projectile: Projectile, center: Vector, strength: Double, back: Boolean) {
        val shooter = projectile.shooter as? Entity
        if (back && shooter != null) {
            val home = shooter.location.add(0.0, 1.0, 0.0).toVector().subtract(projectile.location.toVector())
            projectile.velocity = home.normalize().multiply(projectile.velocity.length().coerceAtLeast(0.8))
            return
        }
        val away = projectile.location.toVector().subtract(center).setY(0)
        if (away.lengthSquared() < 1.0E-4) return
        projectile.velocity = projectile.velocity.add(away.normalize().multiply(0.25 * strength))
    }
}
