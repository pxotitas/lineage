package lineage.px.classes.infernal_smith

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Her armour glows molten for a few seconds: Resistance I, and whoever hits her catches fire and gets burned.
class MoltenArmor(private val owner: InfernalSmithClass) : Ability("molten_armor", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 6.0)
        owner.melt(player, ticks)
        player.addPotionEffect(PotionEffect(PotionEffectType.RESISTANCE, ticks, 0, true, false, true))
        player.world.spawnParticle(Particle.LAVA, player.location.add(0.0, 1.0, 0.0), 12, 0.4, 0.6, 0.4, 0.0)
        player.world.playSound(player.location, Sound.ITEM_ARMOR_EQUIP_NETHERITE, 1f, 0.7f)
        player.world.playSound(player.location, Sound.BLOCK_LAVA_POP, 1f, 0.8f)
        owner.heat(player, owner.passive(player, "ability-heat", 20.0).toInt())
        return CastResult.Ok
    }
}
