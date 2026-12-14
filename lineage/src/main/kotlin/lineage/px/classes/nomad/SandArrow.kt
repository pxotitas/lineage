package lineage.px.classes.nomad

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Hitscan
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound

// An instant arrow of sand. It spends every Mile for extra damage; during the Horizon it pierces everyone in line.
class SandArrow(private val owner: NomadClass) : Ability("sand_arrow", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val hit = Hitscan.line(player, context.param("range", 24.0), context.param("width", 0.5))
        val foes = Friends.foes(player, player.location, context.param("range", 24.0) + 2).toSet()
        val targets = hit.targets.filter { it in foes }
        val chosen = if (owner.horizonActive(player)) targets else targets.take(1)
        val miles = owner.spendMiles(player)
        val end = if (owner.horizonActive(player) || chosen.isEmpty()) hit.end else chosen.first().location.add(0.0, 1.0, 0.0)
        Hitscan.draw(context.services.vfx.particles, player, end, Color.fromRGB(230, 190, 90), 1.0f)
        chosen.forEach {
            var damage = context.param("damage", 6.0) * (1 + context.param("mile-bonus", 0.1) * miles)
            if (owner.has(player, "horizon_shot") && owner.far(player, it)) damage *= 1.2
            context.services.damage.deal(player, it, damage)
            context.services.status.apply(it, StatusType.SLOW, context.ticks("slow", 1.0), player, 0.3)
            it.world.spawnParticle(Particle.FALLING_DUST, it.eyeLocation, 16, 0.3, 0.3, 0.3, org.bukkit.Material.SAND.createBlockData())
        }
        player.world.playSound(player.location, Sound.ENTITY_ARROW_SHOOT, 1f, 1.5f)
        player.world.playSound(player.location, Sound.BLOCK_SAND_BREAK, 1f, 1.2f)
        return CastResult.Ok
    }
}
