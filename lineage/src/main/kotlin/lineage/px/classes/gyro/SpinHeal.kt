package lineage.px.classes.gyro

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.combat.Targeting
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player

// Zeppeli medicine: the Spin closes wounds. Heals the ally looked at, or Gyro himself.
class SpinHeal : Ability("spin_heal", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 6.0), 0.8)?.takeIf { it is Player && Allies.allied(player, it) } ?: player
        target.heal(context.param("heal", 6.0))
        target.world.spawnParticle(Particle.HAPPY_VILLAGER, target.location.add(0.0, 1.0, 0.0), 12, 0.4, 0.5, 0.4, 0.0)
        target.world.playSound(target.location, Sound.BLOCK_AMETHYST_BLOCK_RESONATE, 1f, 1.4f)
        return CastResult.Ok
    }
}
