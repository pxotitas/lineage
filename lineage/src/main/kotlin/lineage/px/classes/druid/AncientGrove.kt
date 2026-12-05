package lineage.px.classes.druid

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// An ancient grove grows around the druid: allies regenerate, enemies slow down and get scratched.
// When it fades, roots grab whoever is still inside.
class AncientGrove : Ability("ancient_grove", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val center = player.location
        val radius = context.param("radius", 8.0)
        val ticks = context.ticks("duration", 8.0)
        context.services.messages.actionBar(player, "classes.druid.shout.ancient_grove")
        player.world.playSound(center, Sound.BLOCK_AZALEA_PLACE, 1.5f, 0.6f)
        context.services.vfx.telegraph.circle(center, radius, context.paramInt("windup-ticks", 20), Color.fromRGB(240, 150, 200)) {
            Zones.run(context, { center }, radius, ticks, 20, draw = { at, r ->
                at.world.spawnParticle(Particle.SPORE_BLOSSOM_AIR, at.clone().add(0.0, 2.0, 0.0), 6, r / 2, 1.0, r / 2, 0.0)
                at.world.spawnParticle(Particle.CHERRY_LEAVES, at.clone().add(0.0, 2.5, 0.0), 4, r / 2, 0.5, r / 2, 0.0)
            }) { _, at ->
                Friends.around(player, at, radius).forEach { it.addPotionEffect(PotionEffect(PotionEffectType.REGENERATION, 40, 0, true, true, true)) }
                Friends.foes(player, at, radius).forEach {
                    context.services.damage.deal(player, it, context.param("damage", 1.0), ignoreInvulnerability = true)
                    context.services.status.apply(it, StatusType.SLOW, 25, player, context.param("slow", 0.3))
                }
            }
            context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
                if (!player.isOnline) return@Runnable
                Friends.foes(player, center, radius).forEach { context.services.status.apply(it, StatusType.ROOT, context.ticks("final-root", 2.0), player) }
                center.world.playSound(center, Sound.BLOCK_ROOTS_BREAK, 1.5f, 0.5f)
            }, ticks.toLong())
        }
        return CastResult.Ok
    }
}
