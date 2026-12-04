package lineage.px.classes.stone_mask

import lineage.px.classes.common.Strike
import lineage.px.core.ability.AbilitySlot
import org.bukkit.Particle

// Fingers sink in and drink: damage that comes back as health.
class BloodDrain : Strike("blood_drain", AbilitySlot.PRIMARY_1, onHit = { context, target ->
    context.player.heal(context.param("damage", 4.0) * context.param("lifesteal", 0.6))
    target.world.spawnParticle(Particle.DAMAGE_INDICATOR, target.location.add(0.0, 1.2, 0.0), 6, 0.2, 0.3, 0.2, 0.0)
})
