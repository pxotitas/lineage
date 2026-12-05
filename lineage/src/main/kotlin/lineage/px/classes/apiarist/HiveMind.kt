package lineage.px.classes.apiarist

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import org.bukkit.Sound
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Marks a target with pheromones: it glows, every bee turns on it and the apiarist hits it harder.
class HiveMind : Ability("hive_mind", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 24.0)) ?: return CastResult.Fail("cast.no-target")
        val ticks = context.ticks("duration", 10.0)
        Bees.mark(player, target, ticks)
        target.addPotionEffect(PotionEffect(PotionEffectType.GLOWING, ticks, 0, false, false, false))
        target.world.playSound(target.location, Sound.ENTITY_BEE_LOOP_AGGRESSIVE, 1.2f, 1.2f)
        return CastResult.Ok
    }
}
