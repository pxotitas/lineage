package lineage.px.classes.c_moon

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.util.Vector

// A punch that flips the target's gravity: it falls upward, then gravity snaps back and slams it down.
// Landing turns it inside out for extra damage. Upside Down (keystone): it goes up a second time.
class GravityInversion : Ability("gravity_inversion", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("reach", 3.5), 0.7) ?: return CastResult.Fail("cast.no-target")
        context.services.stands.show(player, CMoonClass.STAND, 15, StandFollower.Anchor.FRONT, "punch")
        context.services.damage.deal(player, target, context.param("damage", 4.0))
        player.world.playSound(player.location, Sound.ENTITY_PLAYER_ATTACK_STRONG, 1f, 0.7f)
        flip(context, target, if (context.has("upside_down")) 2 else 1)
        return CastResult.Ok
    }

    private fun flip(context: CastContext, target: LivingEntity, times: Int) {
        val float = context.ticks("float", 1.2)
        val lift = context.param("lift", 0.55)
        context.services.vfx.particles.animate(float) { _ ->
            if (!target.isValid || target.isDead) return@animate
            target.velocity = Vector(target.velocity.x * 0.8, lift, target.velocity.z * 0.8)
            target.fallDistance = 0f
            target.world.spawnParticle(Particle.REVERSE_PORTAL, target.location.add(0.0, target.height / 2, 0.0), 3, 0.3, 0.4, 0.3, 0.0)
        }
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!target.isValid || target.isDead) return@Runnable
            target.velocity = Vector(0.0, -context.param("slam", 1.4), 0.0)
            slam(context, target, times)
        }, float.toLong())
    }

    private fun slam(context: CastContext, target: LivingEntity, times: Int) {
        var waited = 0
        context.services.vfx.particles.animate(40) { _ ->
            if (waited < 0 || !target.isValid || target.isDead) return@animate
            waited++
            if (!target.isOnGround && waited < 40) return@animate
            waited = -1
            context.services.damage.deal(context.player, target, context.param("inside-out", 3.0), DamageKind.MAGIC, ignoreInvulnerability = true)
            target.world.spawnParticle(Particle.SQUID_INK, target.location.add(0.0, 0.3, 0.0), 20, 0.4, 0.1, 0.4, 0.05)
            target.world.playSound(target.location, Sound.ENTITY_GENERIC_BIG_FALL, 1f, 0.6f)
            if (times > 1) flip(context, target, times - 1)
        }
    }
}
