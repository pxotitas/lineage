package lineage.px.classes.bog_witch

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.combat.Targeting
import lineage.px.core.status.StatusType
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player

// The target becomes a toad: no abilities and heavy slow. Contagious Toad hops it to the nearest enemy when it ends.
class ToadHex(private val owner: BogWitchClass) : Ability("toad_hex", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 16.0), 0.8)
            ?.takeIf { player.hasLineOfSight(it) && !(it is Player && Allies.allied(player, it)) }
            ?: return CastResult.Fail("cast.no-target")
        toad(context, target, context.ticks("toad", 2.0), true)
        return CastResult.Ok
    }

    private fun toad(context: CastContext, target: LivingEntity, ticks: Int, hop: Boolean) {
        val player = context.player
        context.services.status.apply(target, StatusType.SILENCE, ticks, player)
        context.services.status.apply(target, StatusType.SLOW, ticks, player, context.param("slow", 0.7))
        owner.curse(player, target, BogWitchClass.Curse.TOAD, context.ticks("curse-seconds", 6.0))
        owner.struck(player, target)
        target.world.spawnParticle(Particle.HAPPY_VILLAGER, target.location.add(0.0, 1.0, 0.0), 25, 0.4, 0.6, 0.4, 0.0)
        target.world.playSound(target.location, Sound.ENTITY_FROG_AMBIENT, 1.2f, 0.7f)
        if (!hop || !owner.has(player, "contagious_toad")) return
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!player.isOnline) return@Runnable
            val next = owner.foes(player, target.location, 6.0).filter { it != target && !it.isDead }.minByOrNull { it.location.distanceSquared(target.location) } ?: return@Runnable
            toad(context, next, 20, false)
        }, ticks.toLong())
    }
}
