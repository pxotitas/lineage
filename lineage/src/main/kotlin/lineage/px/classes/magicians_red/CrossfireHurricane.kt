package lineage.px.classes.magicians_red

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.model.StandFollower
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound

// "CROSSFIRE HURRICANE!" A flaming ankh that bursts into a cross of fire where it lands.
class CrossfireHurricane(private val owner: MagiciansRedClass) : Ability("crossfire_hurricane", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        context.services.stands.show(player, MagiciansRedClass.STAND, 20, StandFollower.Anchor.FRONT, "punch")
        val direction = player.eyeLocation.direction
        val length = context.param("cross-length", 4.0)
        val crossDamage = context.param("cross-damage", 3.0)
        val shot = context.services.shots.fire(player, player.eyeLocation.add(direction.clone().multiply(0.8)),
            direction.multiply(context.param("speed", 1.1)), Material.TOTEM_OF_UNDYING, 40, 0.6, 0.9f) { target ->
            owner.burn(context, target, context.param("damage", 5.0), context.param("burn", 4.0))
            owner.cross(context, target.location, length, crossDamage)
        }
        shot.trail = { it.world.spawnParticle(Particle.FLAME, it, 3, 0.1, 0.1, 0.1, 0.01) }
        shot.onEnd = { at, _ -> owner.cross(context, at, length, crossDamage) }
        player.world.playSound(player.location, Sound.ITEM_FIRECHARGE_USE, 1f, 0.6f)
        context.services.messages.actionBar(player, "classes.magicians_red.shout.crossfire")
        return CastResult.Ok
    }
}
