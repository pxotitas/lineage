package lineage.px.classes.common

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity

// The Stand rush shared by MUDA, ORA and DORA: many quick hits in a short cone, a shove at the end.
// Numbers: duration, interval-ticks, range, damage, finisher-knockback.
open class Barrage(
    id: String,
    private val stand: String,
    private val shoutKey: String,
    slot: AbilitySlot = AbilitySlot.PRIMARY_2,
) : Ability(id, slot) {

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 1.5)
        val interval = context.paramInt("interval-ticks", 3).coerceAtLeast(1)
        val range = context.param("range", 3.2)
        val damage = context.param("damage", 1.2)
        context.services.stands.show(player, stand, ticks + 6, StandFollower.Anchor.FRONT, "barrage", loop = true)
        context.services.messages.actionBar(player, shoutKey)
        var elapsed = 0
        val touched = HashSet<LivingEntity>()
        context.services.vfx.particles.animate(ticks) {
            if (!player.isOnline || player.isDead) return@animate
            if (elapsed++ % interval != 0) return@animate
            val targets = Targeting.cone(player, range, 70.0)
            targets.forEach { target ->
                context.services.damage.deal(player, target, damage, ignoreInvulnerability = true)
                target.velocity = target.velocity.multiply(0.2)
                touched += target
                onHit(context, target)
            }
            val front = player.eyeLocation.add(player.eyeLocation.direction.multiply(1.4))
            player.world.spawnParticle(Particle.CRIT, front, 6, 0.4, 0.4, 0.4, 0.1)
            player.world.playSound(player.location, Sound.ENTITY_PLAYER_ATTACK_WEAK, 0.7f, 1.5f)
            if (elapsed >= ticks) finish(context, touched)
        }
        return CastResult.Ok
    }

    protected open fun onHit(context: CastContext, target: LivingEntity) {}

    private fun finish(context: CastContext, touched: Set<LivingEntity>) {
        val player = context.player
        val push = context.param("finisher-knockback", 1.0)
        touched.filter { it.isValid && !it.isDead && it.location.distanceSquared(player.location) < 36 }.forEach {
            it.velocity = it.location.toVector().subtract(player.location.toVector()).setY(0).normalize().multiply(push).setY(0.35)
        }
        player.world.playSound(player.location, Sound.ENTITY_PLAYER_ATTACK_KNOCKBACK, 1f, 0.8f)
    }
}
