package lineage.px.classes.echoes

import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.combat.DamageKind
import org.bukkit.Location
import org.bukkit.entity.LivingEntity

// "WHOOSH": a gust that blows whoever steps on it far away.
class Whoosh : SoundTrap("whoosh", AbilitySlot.PRIMARY_3, "whoosh") {
    override fun trigger(context: CastContext, target: LivingEntity, at: Location) {
        context.services.damage.deal(context.player, target, context.param("damage", 1.0), DamageKind.MAGIC)
        val away = target.location.toVector().subtract(at.toVector()).setY(0)
        val direction = if (away.lengthSquared() < 0.01) context.player.location.direction.setY(0) else away
        target.velocity = direction.normalize().multiply(context.param("knockback", 2.0)).setY(0.4)
    }
}
