package lineage.px.classes.stone_mask

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound

// The vampire's blood raises servants from the ground for a while.
class Zombify(private val owner: StoneMaskClass) : Ability("zombify", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val count = context.paramInt("count", 3)
        repeat(count) { i ->
            val angle = Math.PI * 2 * i / count
            val at = player.location.add(Math.cos(angle) * 2, 0.0, Math.sin(angle) * 2)
            val zombie = owner.servants.spawn(player, at)
            at.world.spawnParticle(Particle.BLOCK, at, 20, 0.3, 0.1, 0.3, 0.0, org.bukkit.Material.DIRT.createBlockData())
            context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable { owner.servants.remove(zombie) }, context.ticks("lifetime", 30.0).toLong())
        }
        player.world.playSound(player.location, Sound.ENTITY_ZOMBIE_VILLAGER_CURE, 1f, 0.6f)
        context.services.messages.actionBar(player, "classes.stone_mask.shout.servants")
        return CastResult.Ok
    }
}
