package lineage.px.classes.bog_witch

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound

// A ball of mud: damage, a short slow and the Rot curse.
class MudWand(private val owner: BogWitchClass) : Ability("mud_wand", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val range = context.param("range", 14.0)
        val speed = context.param("speed", 1.4)
        val shot = context.services.shots.fire(player, player.eyeLocation, player.eyeLocation.direction.multiply(speed), Material.MUD, (range / speed).toInt() + 1, 0.4, 0.5f) { target ->
            context.services.damage.deal(player, target, context.param("damage", 5.0))
            context.services.status.apply(target, StatusType.SLOW, context.ticks("slow", 1.0), player, 0.3)
            owner.curse(player, target, BogWitchClass.Curse.ROT, context.ticks("curse-seconds", 6.0))
            owner.struck(player, target)
            target.world.spawnParticle(Particle.BLOCK, target.eyeLocation, 14, 0.3, 0.3, 0.3, Material.MUD.createBlockData())
        }
        shot.trail = { it.world.spawnParticle(Particle.HAPPY_VILLAGER, it, 1, 0.05, 0.05, 0.05, 0.0) }
        player.world.playSound(player.location, Sound.BLOCK_MUD_PLACE, 1f, 1.2f)
        return CastResult.Ok
    }
}
