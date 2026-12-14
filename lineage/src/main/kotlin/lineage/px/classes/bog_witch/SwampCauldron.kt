package lineage.px.classes.bog_witch

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.block.data.Levelled
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.function.Consumer

// A giant cauldron on the ground. Every two seconds a bubble bursts on an enemy inside: damage and a random curse.
class SwampCauldron(private val owner: BogWitchClass) : Ability("swamp_cauldron", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val center = Props.ground(Zones.aimed(context, context.param("range", 16.0)).add(0.0, 1.0, 0.0)) ?: return CastResult.Fail("cast.no-target")
        val radius = context.param("radius", 7.0)
        val ticks = context.ticks("duration", 10.0)
        val data = Material.WATER_CAULDRON.createBlockData().also { (it as Levelled).level = it.maximumLevel }
        Props.block(context.services.plugin, center, data, ticks, 3f, 2.2f)
        context.services.vfx.particles.animate(ticks) {
            context.services.vfx.particles.dust(Shapes.ring(center.clone().add(0.0, 0.1, 0.0), radius, 44), Color.fromRGB(80, 150, 60), 1.3f)
            center.world.spawnParticle(Particle.BUBBLE_POP, center.clone().add(0.0, 2.0, 0.0), 6, 1.0, 0.3, 1.0, 0.0)
        }
        player.world.playSound(center, Sound.BLOCK_BREWING_STAND_BREW, 1.5f, 0.6f)
        var elapsed = 0
        context.services.plugin.server.scheduler.runTaskTimer(context.services.plugin, Consumer { task ->
            if (elapsed >= ticks || !player.isOnline) {
                task.cancel()
                return@Consumer
            }
            elapsed += 20
            val broth = owner.has(player, "thick_broth")
            if (broth) Friends.around(player, center, radius).forEach { it.addPotionEffect(PotionEffect(PotionEffectType.REGENERATION, 40, 1, true, false, true)) }
            if (elapsed % 40 != 0) return@Consumer
            val foes = owner.foes(player, center, radius)
            foes.filter { owner.hexed(player, it) }.forEach { _ -> player.heal(context.param("hex-heal", 2.0)) }
            val target = foes.randomOrNull() ?: return@Consumer
            context.services.damage.deal(player, target, context.param("damage", 5.0))
            owner.curse(player, target, BogWitchClass.Curse.entries.random(), context.ticks("curse-seconds", 6.0), 0.2)
            if (broth) player.heal(2.0)
            target.world.spawnParticle(Particle.BUBBLE_POP, target.location.add(0.0, 1.0, 0.0), 20, 0.3, 0.5, 0.3, 0.02)
            target.world.playSound(target.location, Sound.BLOCK_BUBBLE_COLUMN_UPWARDS_INSIDE, 1f, 1f)
        }, 20L, 20L)
        return CastResult.Ok
    }
}
