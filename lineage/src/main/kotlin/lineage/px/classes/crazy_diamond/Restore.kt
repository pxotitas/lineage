package lineage.px.classes.crazy_diamond

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.model.StandFollower
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.inventory.meta.Damageable

// Crazy Diamond puts broken blocks back the way they were, a few per tick, and patches up Josuke's gear.
class Restore(private val memory: BlockMemory) : Ability("restore", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val pending = memory.near(player.location, context.param("radius", 8.0), context.ticks("memory", 600.0))
            .take(context.paramInt("max-blocks", 300)).toMutableList()
        if (pending.isEmpty() && !repairGear(context)) return CastResult.Fail("classes.crazy_diamond.nothing-to-restore")
        context.services.stands.show(player, CrazyDiamondClass.STAND, 30, StandFollower.Anchor.FRONT, "barrage", loop = true)
        val perTick = context.paramInt("blocks-per-tick", 12).coerceAtLeast(1)
        context.services.vfx.particles.animate(pending.size / perTick + 2) { _ ->
            repeat(perTick) {
                val (at, data) = pending.removeFirstOrNull() ?: return@animate
                if (memory.restore(at, data)) at.world.spawnParticle(Particle.END_ROD, at.clone().add(0.5, 0.5, 0.5), 2, 0.2, 0.2, 0.2, 0.0)
            }
        }
        player.world.playSound(player.location, Sound.BLOCK_AMETHYST_BLOCK_CHIME, 1f, 1.2f)
        context.services.messages.actionBar(player, "classes.crazy_diamond.shout.dora")
        return CastResult.Ok
    }

    private fun repairGear(context: CastContext): Boolean {
        val fraction = context.param("repair", 0.1)
        var repaired = false
        context.player.inventory.armorContents.filterNotNull().forEach { item ->
            item.editMeta(Damageable::class.java) { meta ->
                if (meta.damage > 0) {
                    meta.damage = (meta.damage - (item.type.maxDurability * fraction).toInt()).coerceAtLeast(0)
                    repaired = true
                }
            }
        }
        return repaired
    }
}
