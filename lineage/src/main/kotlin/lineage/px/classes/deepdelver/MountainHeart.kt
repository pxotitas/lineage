package lineage.px.classes.deepdelver

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound

// Stone covers her: Resistance I, no knockback, and every pick hit sends a small tremor that cracks nearby enemies.
// When it ends, a final quake spends every Crack around her.
class MountainHeart(private val owner: DeepdelverClass) : Ability("mountain_heart", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        owner.start(player, context.ticks("duration", 10.0))
        context.services.messages.actionBar(player, "classes.deepdelver.shout.mountain_heart")
        player.world.spawnParticle(Particle.BLOCK, player.location.add(0.0, 1.0, 0.0), 40, 0.5, 0.9, 0.5, Material.DEEPSLATE.createBlockData())
        player.world.playSound(player.location, Sound.ENTITY_IRON_GOLEM_REPAIR, 1.2f, 0.5f)
        player.world.playSound(player.location, Sound.BLOCK_DEEPSLATE_PLACE, 1.2f, 0.5f)
        return CastResult.Ok
    }
}
