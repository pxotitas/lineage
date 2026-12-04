package lineage.px.classes.gold_experience

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import lineage.px.core.status.StatusType
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity

// Too much life poured into one body: the target's mind races while its body crawls, and the pain arrives late, all at once.
class LifeOverload(private val stand: String) : Ability("life_overload", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("reach", 3.5), 0.7) ?: return CastResult.Fail("cast.no-target")
        context.services.stands.show(player, stand, 15, StandFollower.Anchor.FRONT, "punch")
        context.services.damage.deal(player, target, context.param("damage", 2.0))
        overload(context, target)
        return CastResult.Ok
    }

    companion object {
        // `context` must read life_overload's numbers (use context.with(...) from other abilities).
        fun overload(context: CastContext, target: LivingEntity) {
            val ticks = context.ticks("duration", 3.0)
            context.services.status.apply(target, StatusType.SLOW, ticks, context.player, context.param("slow", 0.5))
            target.world.spawnParticle(Particle.WAX_ON, target.location.add(0.0, target.height, 0.0), 12, 0.3, 0.2, 0.3, 0.0)
            target.world.playSound(target.location, Sound.BLOCK_BEACON_DEACTIVATE, 0.8f, 1.8f)
            context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
                if (!target.isValid || target.isDead) return@Runnable
                context.services.damage.deal(context.player, target, context.param("delayed", 5.0), DamageKind.MAGIC, ignoreInvulnerability = true)
                target.world.spawnParticle(Particle.DAMAGE_INDICATOR, target.location.add(0.0, target.height / 2, 0.0), 8, 0.3, 0.3, 0.3, 0.1)
            }, ticks.toLong())
        }
    }
}
