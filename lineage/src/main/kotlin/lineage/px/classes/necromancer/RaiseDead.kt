package lineage.px.classes.necromancer

import lineage.px.classes.common.Minions
import lineage.px.classes.common.Props
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Skeleton
import org.bukkit.entity.WitherSkeleton
import org.bukkit.inventory.ItemStack
import kotlin.math.cos
import kotlin.math.sin

// Skeleton archers claw out of the ground around her, one more per Soul spent.
// Lady of the Dead raises wither skeletons that last twice as long.
class RaiseDead(private val owner: NecromancerClass) : Ability("raise_dead", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val extra = owner.spendSouls(player, context.paramInt("max-extra", 3))
        val count = context.paramInt("base", 2) + extra
        val lady = owner.has(player, "lady_of_the_dead")
        val ticks = context.ticks("duration", 20.0) * if (lady) 2 else 1
        val plugin = context.services.plugin
        repeat(count) { i ->
            val angle = Math.PI * 2 * i / count
            val spot = Props.ground(player.location.add(cos(angle) * 2, 1.0, sin(angle) * 2)) ?: player.location
            spot.world.spawnParticle(Particle.BLOCK, spot.clone().add(0.0, 0.2, 0.0), 20, 0.3, 0.1, 0.3, Material.BONE_BLOCK.createBlockData())
            spot.world.spawnParticle(Particle.SOUL, spot.clone().add(0.0, 0.5, 0.0), 6, 0.3, 0.4, 0.3, 0.02)
            plugin.server.scheduler.runTaskLater(plugin, Runnable {
                if (!player.isOnline || player.isDead) return@Runnable
                if (lady) {
                    Minions.spawn(plugin, player, spot, WitherSkeleton::class.java, ticks) { it.setShouldBurnInDay(false) }
                } else {
                    Minions.spawn(plugin, player, spot, Skeleton::class.java, ticks) {
                        it.setShouldBurnInDay(false)
                        it.equipment.setItemInMainHand(ItemStack(Material.BOW))
                        it.equipment.itemInMainHandDropChance = 0f
                    }
                }
            }, 8L)
        }
        player.world.playSound(player.location, Sound.ENTITY_SKELETON_HORSE_AMBIENT, 1f, 0.6f)
        player.world.playSound(player.location, Sound.BLOCK_ROOTED_DIRT_BREAK, 1f, 0.6f)
        return CastResult.Ok
    }
}
