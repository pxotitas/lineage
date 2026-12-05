package lineage.px.classes.gunslinger

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.combat.DamageKind
import lineage.px.core.combat.Targeting
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity

// It's high noon: red lines to every enemy in sight ahead while the gunslinger aims, then one big shot each.
// Breaking line of sight before the shot saves you.
class HighNoon : Ability("high_noon", AbilitySlot.ULTIMATE) {
    override fun check(context: CastContext): CastResult =
        if (targets(context).isEmpty()) CastResult.Fail("cast.no-target") else CastResult.Ok

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val marked = targets(context)
        val aim = context.ticks("aim", 2.0).coerceAtLeast(1)
        context.services.status.apply(player, StatusType.SLOW, aim, player, context.param("self-slow", 0.5))
        context.services.messages.actionBar(player, "classes.gunslinger.shout.high_noon")
        player.world.playSound(player.location, Sound.BLOCK_BELL_USE, 1.2f, 0.6f)
        var age = 0
        context.services.vfx.particles.animate(aim) { _ ->
            if (!player.isOnline || player.isDead) return@animate
            age++
            val live = marked.filter { it.isValid && !it.isDead && it.world == player.world && player.hasLineOfSight(it) }
            if (age % 3 == 0) live.forEach {
                context.services.vfx.particles.dust(Shapes.line(player.eyeLocation, it.location.add(0.0, it.height * 0.7, 0.0), 0.8), Color.fromRGB(220, 30, 30), 0.5f)
            }
            if (age < aim) return@animate
            live.forEach {
                context.services.damage.deal(player, it, context.param("damage", 12.0), DamageKind.PROJECTILE, ignoreInvulnerability = true)
                it.world.spawnParticle(Particle.CRIT, it.location.add(0.0, it.height * 0.7, 0.0), 15, 0.2, 0.2, 0.2, 0.3)
            }
            player.world.playSound(player.location, Sound.ENTITY_GENERIC_EXPLODE, 1f, 1.8f)
        }
        return CastResult.Ok
    }

    private fun targets(context: CastContext): List<LivingEntity> {
        val player = context.player
        return Targeting.cone(player, context.param("range", 30.0), context.param("arc", 90.0))
            .filter { !Allies.allied(player, it) && player.hasLineOfSight(it) }
    }
}
