package lineage.px.classes.infernal_smith

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.vfx.Shapes
import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Plants a forge for a while: allies around it get Strength I and set what they hit on fire.
// Near it, her own forge never goes out.
class BastionForge(private val owner: InfernalSmithClass) : Ability("bastion_forge", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val center = Props.ground(player.location) ?: return CastResult.Fail("cast.blocked")
        val ticks = context.ticks("duration", 10.0)
        val radius = context.param("radius", 6.0)
        val plugin = context.services.plugin
        Props.block(plugin, center, Material.POLISHED_BLACKSTONE_BRICKS.createBlockData(), ticks, 1.2f, 1f)
        Props.block(plugin, center.clone().add(0.0, 1.0, 0.0), Material.MAGMA_BLOCK.createBlockData(), ticks, 0.8f, 0.3f)
        Props.block(plugin, center.clone().add(0.0, 1.3, 0.0), Material.ANVIL.createBlockData(), ticks, 0.7f, 0.7f)
        owner.bastions[player.uniqueId] = InfernalSmithClass.Bastion(player, center, radius, Bukkit.getCurrentTick() + ticks)
        context.services.messages.actionBar(player, "classes.infernal_smith.shout.bastion_forge")
        center.world.playSound(center, Sound.BLOCK_ANVIL_USE, 1.2f, 0.5f)
        center.world.playSound(center, Sound.BLOCK_LAVA_AMBIENT, 1.2f, 0.8f)
        var age = 0
        context.services.vfx.particles.animate(ticks) { _ ->
            if (age % 4 == 0) {
                context.services.vfx.particles.dust(Shapes.ring(center.clone().add(0.0, 0.2, 0.0), radius, 36), Color.fromRGB(255, 110, 30), 1.1f)
                center.world.spawnParticle(Particle.LAVA, center.clone().add(0.0, 1.4, 0.0), 1, 0.2, 0.1, 0.2, 0.0)
                center.world.spawnParticle(Particle.CAMPFIRE_COSY_SMOKE, center.clone().add(0.0, 1.8, 0.0), 1, 0.1, 0.1, 0.1, 0.01)
            }
            if (age++ % 20 == 0 && player.isOnline) {
                Friends.around(player, center, radius).forEach {
                    it.addPotionEffect(PotionEffect(PotionEffectType.STRENGTH, 30, 0, true, false, true))
                }
            }
        }
        owner.heat(player, owner.passive(player, "ability-heat", 20.0).toInt())
        return CastResult.Ok
    }
}
