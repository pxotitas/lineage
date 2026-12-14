package lineage.px.classes.pale_watcher

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound

// A short dash that cuts whoever she passes through. Cutting the Marked target gives time back.
class PaleCut(private val owner: PaleWatcherClass) : Ability("pale_cut", AbilitySlot.PRIMARY_1) {
    override fun check(context: CastContext): CastResult = if (owner.inForm(context.player)) CastResult.Fail("cast.blocked") else CastResult.Ok

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val start = player.location
        val dir = player.location.direction.setY(0).normalize()
        val distance = context.param("distance", 3.0)
        val hit = Friends.foes(player, start.clone().add(dir.clone().multiply(distance / 2)), distance / 2 + 1.2).filter {
            val to = it.location.toVector().subtract(start.toVector())
            to.dot(dir) in -0.5..distance + 1 && to.clone().subtract(dir.clone().multiply(to.dot(dir))).length() <= 1.4
        }
        var steps = 0.0
        while (steps < distance) {
            val point = start.clone().add(dir.clone().multiply(steps)).add(0.0, 1.0, 0.0)
            point.world.spawnParticle(Particle.DUST, point, 3, 0.1, 0.4, 0.1, Particle.DustOptions(Color.fromRGB(215, 210, 200), 1.3f))
            steps += 0.5
        }
        player.velocity = dir.clone().multiply(context.param("dash", 1.1)).setY(0.1)
        hit.forEach {
            context.services.damage.deal(player, it, context.param("damage", 6.0))
            if (owner.marked(player, it)) context.services.cooldowns.reduce(player.uniqueId, id, context.ticks("refund", 2.0))
        }
        player.world.playSound(player.location, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 1f, 0.7f)
        return CastResult.Ok
    }
}
