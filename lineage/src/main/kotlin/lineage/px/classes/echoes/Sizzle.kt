package lineage.px.classes.echoes

import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.combat.DamageKind
import org.bukkit.Location
import org.bukkit.entity.LivingEntity

// "SIZZLE": the word burns like a hot pan.
class Sizzle : SoundTrap("sizzle", AbilitySlot.PRIMARY_2, "sizzle") {
    override fun trigger(context: CastContext, target: LivingEntity, at: Location) {
        context.services.damage.deal(context.player, target, context.param("damage", 3.0), DamageKind.FIRE)
        target.fireTicks = maxOf(target.fireTicks, context.ticks("burn", 4.0))
    }
}
