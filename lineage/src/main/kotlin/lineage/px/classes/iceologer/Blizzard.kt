package lineage.px.classes.iceologer

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound

// A blizzard over the aimed spot: damage every second, slow and the frozen screen.
class Blizzard : Ability("blizzard", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val center = Props.ground(Zones.aimed(context, context.param("range", 20.0)).add(0.0, 1.0, 0.0)) ?: return CastResult.Fail("cast.no-target")
        val radius = context.param("radius", 5.0)
        player.world.playSound(player.location, Sound.ENTITY_EVOKER_PREPARE_ATTACK, 1f, 1.3f)
        context.services.vfx.telegraph.circle(center, radius, context.paramInt("windup-ticks", 12), Color.fromRGB(210, 235, 255)) {
            center.world.playSound(center, Sound.ITEM_ELYTRA_FLYING, 0.7f, 0.6f)
            Zones.run(context, { center }, radius, context.ticks("duration", 5.0), 20, draw = { at, r ->
                at.world.spawnParticle(Particle.SNOWFLAKE, at.clone().add(0.0, 2.5, 0.0), 40, r / 2, 1.2, r / 2, 0.05)
                at.world.spawnParticle(Particle.CLOUD, at.clone().add(0.0, 4.0, 0.0), 6, r / 2, 0.2, r / 2, 0.0)
            }) { _, at ->
                Friends.foes(player, at, radius).forEach {
                    context.services.damage.deal(player, it, context.param("damage", 2.0), ignoreInvulnerability = true)
                    context.services.status.apply(it, StatusType.SLOW, 25, player, context.param("slow", 0.35))
                    it.freezeTicks = it.maxFreezeTicks - 1
                }
            }
        }
        return CastResult.Ok
    }
}
