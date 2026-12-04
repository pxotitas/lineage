package lineage.px.classes.weather_report

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import org.bukkit.Particle
import org.bukkit.entity.LivingEntity

// A bolt on the target. Forked Lightning jumps to nearby enemies.
class Lightning(private val owner: WeatherReportClass) : Ability("lightning", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val first = Targeting.look(player, context.param("range", 18.0), 0.8) ?: return CastResult.Fail("cast.no-target")
        context.services.stands.show(player, WeatherReportClass.STAND, 20, StandFollower.Anchor.SHOULDER)
        val hit = mutableListOf(first)
        repeat(context.paramInt("chain", 0)) {
            val last = hit.last()
            val next = owner.foes(player, Targeting.radius(last.location, context.param("chain-range", 5.0), player))
                .filter { it !in hit }.minByOrNull { it.location.distanceSquared(last.location) } ?: return@repeat
            hit += next
        }
        hit.forEach { strike(context, it) }
        return CastResult.Ok
    }

    private fun strike(context: CastContext, target: LivingEntity) {
        target.world.strikeLightningEffect(target.location)
        target.world.spawnParticle(Particle.ELECTRIC_SPARK, target.location.add(0.0, 1.0, 0.0), 20, 0.3, 0.6, 0.3, 0.1)
        context.services.damage.deal(context.player, target, context.param("damage", 5.0), DamageKind.MAGIC)
    }
}
