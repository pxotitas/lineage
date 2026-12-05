package lineage.px.classes.apiarist

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// A furious bee nest drops where she aims and lets out a bee every second. Allies near it regenerate.
// With Queen the nest floats along with her.
class FuriousHive(private val owner: ApiaristClass) : Ability("furious_hive", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val ticks = context.ticks("duration", 10.0)
        val queen = context.has("queen")
        val start = Props.ground(Zones.aimed(context, context.param("range", 16.0)).add(0.0, 1.0, 0.0)) ?: player.location
        val nest = Props.block(context.services.plugin, start, Material.BEE_NEST.createBlockData(), ticks)
        val radius = context.param("radius", 5.0)
        val max = context.paramInt("bees", 8)
        val beeTicks = (owner.beeSeconds(player) * 20).toInt()
        var released = 0
        var age = 0
        context.services.messages.actionBar(player, "classes.apiarist.shout.furious_hive")
        context.services.vfx.particles.animate(ticks) { _ ->
            if (!player.isOnline || !nest.isValid) return@animate
            if (queen && age % 2 == 0) nest.teleport(player.location.add(-0.5, 2.2, -0.5))
            val at = nest.location.add(0.5, 0.5, 0.5)
            if (age % 20 == 0) {
                if (released < max) {
                    Bees.spawn(player, at.clone().add(0.0, 0.8, 0.0), beeTicks, owner.sting(player))
                    released++
                    at.world.playSound(at, Sound.BLOCK_BEEHIVE_EXIT, 1f, 1.1f)
                }
                Friends.around(player, at, radius).forEach { it.addPotionEffect(PotionEffect(PotionEffectType.REGENERATION, 30, 0, true, true, true)) }
            }
            age++
        }
        player.world.playSound(start, Sound.BLOCK_BEEHIVE_WORK, 1.5f, 0.8f)
        return CastResult.Ok
    }
}
