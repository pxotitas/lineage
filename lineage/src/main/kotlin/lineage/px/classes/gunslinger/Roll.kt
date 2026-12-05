package lineage.px.classes.gunslinger

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound

// A roll to the side (the way you're walking, or to the left when standing still) that also reloads part of the Sawed-Off.
class Roll : Ability("roll", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val moving = player.velocity.clone().setY(0)
        val direction = if (moving.lengthSquared() > 0.003) moving.normalize() else player.location.direction.setY(0).normalize().rotateAroundY(Math.PI / 2)
        player.velocity = direction.multiply(context.param("distance", 4.0) * 0.15).setY(0.2)
        val cooldowns = context.services.cooldowns
        cooldowns.reduce(player.uniqueId, "sawed_off", (cooldowns.remaining(player.uniqueId, "sawed_off") * context.param("reload", 0.3)).toInt())
        player.world.spawnParticle(Particle.CLOUD, player.location.add(0.0, 0.3, 0.0), 10, 0.3, 0.1, 0.3, 0.02)
        player.world.playSound(player.location, Sound.ITEM_ARMOR_EQUIP_LEATHER, 1f, 0.7f)
        return CastResult.Ok
    }
}
