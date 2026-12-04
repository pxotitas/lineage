package lineage.px.classes.gold_experience

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player

// New body parts made from life: heals the ally Giorno looks at, or Giorno himself when no one is there.
class BodyParts(private val stand: String) : Ability("body_parts", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val looked = Targeting.look(player, context.param("reach", 6.0), 0.8)
        val target = looked?.takeIf { it is Player && Allies.allied(player, it) } ?: player
        context.services.stands.show(player, stand, 15, StandFollower.Anchor.FRONT, "punch")
        target.heal(context.param("heal", 6.0))
        target.world.spawnParticle(Particle.HEART, target.location.add(0.0, 2.0, 0.0), 5, 0.3, 0.2, 0.3, 0.0)
        target.world.spawnParticle(Particle.HAPPY_VILLAGER, target.location.add(0.0, 1.0, 0.0), 12, 0.3, 0.5, 0.3, 0.0)
        player.world.playSound(target.location, Sound.BLOCK_AMETHYST_BLOCK_RESONATE, 1f, 1.8f)
        return CastResult.Ok
    }
}
