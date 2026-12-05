package lineage.px.classes.sporeling

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A mycelium patch (particles only): allies regenerate on it and she gets Resistance I while inside.
// Mycelial Network makes the patch travel with her.
class MyceliumPatch : Ability("mycelium_patch", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val fixed = player.location
        val follow = context.has("mycelial_network")
        val radius = context.param("radius", 5.0)
        Zones.run(context, { if (follow) player.location else fixed }, radius, context.ticks("duration", 8.0), 20, draw = { at, r ->
            at.world.spawnParticle(Particle.MYCELIUM, at.clone().add(0.0, 0.15, 0.0), 20, r / 2, 0.05, r / 2, 0.0)
        }) { _, at ->
            Friends.around(player, at, radius).forEach { it.addPotionEffect(PotionEffect(PotionEffectType.REGENERATION, 30, 0, true, true, true)) }
            if (player.location.distanceSquared(at) <= radius * radius) player.addPotionEffect(PotionEffect(PotionEffectType.RESISTANCE, 25, 0, true, false, true))
        }
        player.world.playSound(fixed, Sound.BLOCK_FUNGUS_PLACE, 1.2f, 0.7f)
        return CastResult.Ok
    }
}
