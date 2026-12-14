package lineage.px.classes.arachno

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.combat.Targeting
import lineage.px.core.status.StatusType
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player

// A line of silk. The first enemy it touches is cocooned: rooted and carrying one more Venom.
// Cocoon turns the bind into a stun on a target already carrying three stacks.
class WebShot(private val owner: ArachnoClass) : Ability("web_shot", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val range = context.param("range", 20.0)
        val origin = player.eyeLocation
        val target = Targeting.look(player, range, 0.7)
            ?.takeIf { player.hasLineOfSight(it) && !(it is Player && Allies.allied(player, it)) }
        val length = target?.let { it.eyeLocation.distance(origin) } ?: range
        var step = 1.0
        while (step < length) {
            val point = origin.clone().add(origin.direction.clone().multiply(step))
            point.world.spawnParticle(Particle.BLOCK, point, 2, 0.05, 0.05, 0.05, Material.COBWEB.createBlockData())
            step += 0.8
        }
        player.world.playSound(player.location, Sound.ENTITY_SPIDER_AMBIENT, 1f, 1.6f)
        target ?: return CastResult.Fail("cast.no-target")
        val heavy = owner.has(player, "cocoon") && owner.stacks(player, target) >= 3
        if (heavy) context.services.status.apply(target, StatusType.STUN, context.ticks("cocoon-seconds", 1.5), player)
        else context.services.status.apply(target, StatusType.ROOT, context.ticks("root", 2.0), player)
        owner.envenom(player, target, 1)
        owner.rally(player, target)
        target.world.spawnParticle(Particle.BLOCK, target.location.add(0.0, 1.0, 0.0), 40, 0.4, 0.8, 0.4, Material.COBWEB.createBlockData())
        return CastResult.Ok
    }
}
