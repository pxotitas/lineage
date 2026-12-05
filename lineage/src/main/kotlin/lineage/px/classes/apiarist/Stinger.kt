package lineage.px.classes.apiarist

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Three stingers in a quick burst. Every third stinger on the same target poisons it.
class Stinger : Ability("stinger", AbilitySlot.PRIMARY_1) {
    private val stacks = HashMap<UUID, Pair<Int, Int>>()

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val shots = context.paramInt("shots", 3)
        val gap = context.paramInt("gap-ticks", 3)
        repeat(shots) { i ->
            context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
                if (!player.isOnline || player.isDead) return@Runnable
                fire(context)
            }, (i * gap).toLong())
        }
        return CastResult.Ok
    }

    private fun fire(context: CastContext) {
        val player = context.player
        val direction = player.eyeLocation.direction
        val shot = context.services.shots.fire(player, player.eyeLocation.add(direction.clone().multiply(0.6)), direction.clone().multiply(context.param("speed", 2.2)),
            Material.POINTED_DRIPSTONE, context.paramInt("range-ticks", 14), 0.35, 0.35f) { target ->
            context.services.damage.deal(player, target, context.param("damage", 2.5))
            val now = Bukkit.getCurrentTick()
            val (count, until) = stacks[target.uniqueId] ?: (0 to 0)
            val next = if (until > now) count + 1 else 1
            if (next >= context.paramInt("stacks", 3)) {
                stacks.remove(target.uniqueId)
                target.addPotionEffect(PotionEffect(PotionEffectType.POISON, context.ticks("poison", 3.0), 0, false, true, true))
                target.world.playSound(target.location, Sound.ENTITY_BEE_STING, 1f, 0.8f)
            } else stacks[target.uniqueId] = next to now + 60
        }
        shot.trail = { context.services.vfx.particles.dust(listOf(it), Color.fromRGB(240, 190, 40), 0.6f) }
        player.world.playSound(player.location, Sound.ENTITY_BEE_HURT, 0.6f, 1.6f)
    }
}
