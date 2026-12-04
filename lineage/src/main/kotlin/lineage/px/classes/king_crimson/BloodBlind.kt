package lineage.px.classes.king_crimson

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A flick of his own blood into the target's eyes.
class BloodBlind : Ability("blood_blind", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 8.0), 0.8) ?: return CastResult.Fail("cast.no-target")
        target.addPotionEffect(PotionEffect(PotionEffectType.BLINDNESS, context.ticks("duration", 2.5), 0, true, false, false))
        target.world.spawnParticle(Particle.BLOCK, target.eyeLocation, 15, 0.2, 0.2, 0.2, 0.0, Material.REDSTONE_BLOCK.createBlockData())
        player.damage(context.param("self-cost", 1.0))
        player.world.playSound(player.location, Sound.ENTITY_SLIME_SQUISH_SMALL, 1f, 0.7f)
        return CastResult.Ok
    }
}
