package lineage.px.classes.nomad

import lineage.px.classes.common.Charges
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound

// A gust of desert wind that carries her forward and counts as travelled road. Wind Step gives it two charges.
class DuneDash(private val owner: NomadClass) : Ability("dune_dash", AbilitySlot.UTILITY) {
    override fun cooldownTicks(context: CastContext): Int =
        Charges.cooldown(context.player, id, if (owner.has(context.player, "wind_step")) 2 else 1, super.cooldownTicks(context))

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val dir = player.location.direction.setY(0).normalize()
        player.velocity = dir.multiply(context.param("power", 1.7)).setY(context.param("lift", 0.2))
        owner.addMiles(player, context.paramInt("miles", 2))
        player.world.spawnParticle(Particle.FALLING_DUST, player.location.add(0.0, 0.3, 0.0), 40, 0.5, 0.2, 0.5, 0.0, Material.SAND.createBlockData())
        player.world.playSound(player.location, Sound.ENTITY_BREEZE_WIND_BURST, 1f, 1.2f)
        return CastResult.Ok
    }
}
