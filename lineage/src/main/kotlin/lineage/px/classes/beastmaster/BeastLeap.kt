package lineage.px.classes.beastmaster

import lineage.px.classes.common.Pack
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.combat.Targeting
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player

// A beast's leap onto whoever she's looking at, claws on landing. Every animal of hers nearby turns on the same target.
class BeastLeap(private val owner: BeastmasterClass) : Ability("beast_leap", AbilitySlot.PRIMARY_1) {
    override fun check(context: CastContext): CastResult =
        if (target(context) == null) CastResult.Fail("cast.no-target") else CastResult.Ok

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = target(context) ?: return CastResult.Fail("cast.no-target")
        player.leaveVehicle()
        val to = target.location.toVector().subtract(player.location.toVector())
        val flat = to.clone().setY(0)
        val distance = flat.length()
        player.velocity = (if (distance > 0.1) flat.normalize().multiply(distance * 0.11 + 0.2) else flat).setY(0.5 + to.y.coerceIn(-4.0, 4.0) * 0.05)
        Pack.attack(player, target, context.param("command-radius", 15.0))
        owner.markPrey(player, target, context.ticks("prey", 3.0))
        player.world.spawnParticle(Particle.DUST_PLUME, player.location, 12, 0.4, 0.1, 0.4, 0.02)
        player.world.playSound(player.location, Sound.ENTITY_RAVAGER_ROAR, 0.6f, 1.4f)
        var age = 0
        var landed = false
        context.services.vfx.particles.animate(30) { _ ->
            if (landed || !player.isOnline || player.isDead) return@animate
            age++
            val near = target.isValid && target.world == player.world && target.location.distanceSquared(player.location) < 4.0
            val grounded = age > 3 && !player.location.clone().subtract(0.0, 0.2, 0.0).block.isPassable
            if (!near && !grounded) return@animate
            landed = true
            player.fallDistance = 0f
            if (target.isValid && target.world == player.world && target.location.distanceSquared(player.location) < 6.25) claw(context, target)
        }
        return CastResult.Ok
    }

    private fun claw(context: CastContext, target: LivingEntity) {
        context.services.damage.deal(context.player, target, context.param("damage", 5.0))
        target.world.spawnParticle(Particle.SWEEP_ATTACK, target.location.add(0.0, 1.0, 0.0), 3, 0.3, 0.3, 0.3, 0.0)
        target.world.playSound(target.location, Sound.ENTITY_PANDA_BITE, 1f, 0.8f)
    }

    private fun target(context: CastContext): LivingEntity? {
        val player = context.player
        return Targeting.look(player, context.param("range", 10.0), 0.8)?.takeUnless { it is Player && Allies.allied(player, it) }
    }
}
