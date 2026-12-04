package lineage.px.classes.echoes

import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.combat.DamageKind
import org.bukkit.Location
import org.bukkit.entity.LivingEntity

// "BOING BOING": the word throws whoever steps on it into the air.
class Boing : SoundTrap("boing", AbilitySlot.PRIMARY_1, "boing") {
    override fun trigger(context: CastContext, target: LivingEntity, at: Location) {
        context.services.damage.deal(context.player, target, context.param("damage", 2.0), DamageKind.MAGIC)
        target.velocity = target.velocity.setY(context.param("launch", 1.2))
    }
}
