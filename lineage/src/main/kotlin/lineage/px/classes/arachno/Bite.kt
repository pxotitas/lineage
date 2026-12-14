package lineage.px.classes.arachno

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Particle
import org.bukkit.Sound

// A short pounce and a bite: damage and two stacks of Venom, doubled while the brood fights beside her.
class Bite(private val owner: ArachnoClass) : Ability("bite", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val start = player.location
        val dir = start.direction.setY(0).normalize()
        val distance = context.param("distance", 3.0)
        val hit = Friends.foes(player, start.clone().add(dir.clone().multiply(distance / 2)), distance / 2 + 1.5).filter {
            val to = it.location.toVector().subtract(start.toVector())
            to.dot(dir) in -0.5..distance + 1 && to.clone().subtract(dir.clone().multiply(to.dot(dir))).length() <= 1.5
        }
        player.velocity = dir.clone().multiply(context.param("pounce", 0.9)).setY(0.2)
        val stacks = context.paramInt("venom", 2) * if (owner.broodActive(player)) 2 else 1
        hit.forEach {
            context.services.damage.deal(player, it, context.param("damage", 6.0))
            owner.envenom(player, it, stacks)
            owner.rally(player, it)
            it.world.spawnParticle(Particle.CRIT, it.eyeLocation, 10, 0.3, 0.3, 0.3, 0.2)
        }
        player.world.playSound(player.location, Sound.ENTITY_SPIDER_AMBIENT, 1f, 1.3f)
        return CastResult.Ok
    }
}
