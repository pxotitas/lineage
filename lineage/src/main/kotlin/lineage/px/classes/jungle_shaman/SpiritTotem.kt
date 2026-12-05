package lineage.px.classes.jungle_shaman

import lineage.px.classes.common.Charges
import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A jungle totem rises at her feet: allies around it heal every second and enemies get poisoned.
// Ancestral Totem lets two stand at once.
class SpiritTotem : Ability("spirit_totem", AbilitySlot.PRIMARY_2) {
    override fun cooldownTicks(context: CastContext): Int =
        Charges.cooldown(context.player, id, if (context.has("ancestral_totem")) 2 else 1, super.cooldownTicks(context))

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val at = Props.ground(player.location.add(0.0, 1.0, 0.0)) ?: player.location
        val ticks = context.ticks("duration", 10.0)
        val radius = context.param("radius", 5.0)
        Props.block(context.services.plugin, at, Material.JUNGLE_LOG.createBlockData(), ticks, 0.7f, 1.6f)
        Props.block(context.services.plugin, at.clone().add(0.0, 1.6, 0.0), Material.CARVED_PUMPKIN.createBlockData(), ticks, 0.7f, 0.7f)
        Zones.run(context, { at }, radius, ticks, 20, draw = { center, r ->
            center.world.spawnParticle(Particle.HAPPY_VILLAGER, center.clone().add(0.0, 0.3, 0.0), 3, r / 2, 0.1, r / 2, 0.0)
        }) { _, center ->
            Friends.around(player, center, radius).forEach { it.heal(context.param("heal", 1.0)) }
            Friends.foes(player, center, radius).forEach { it.addPotionEffect(PotionEffect(PotionEffectType.POISON, 30, 0, false, true, true)) }
        }
        player.world.playSound(at, Sound.BLOCK_WOOD_PLACE, 1.2f, 0.6f)
        return CastResult.Ok
    }
}
