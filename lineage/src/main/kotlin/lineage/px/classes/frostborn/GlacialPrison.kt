package lineage.px.classes.frostborn

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.status.StatusType
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.util.Vector

// Lifts the target into a block of ice, then shatters it. With Shatter the ice bursts and chills whoever is near.
class GlacialPrison(private val owner: FrostbornClass) : Ability("glacial_prison", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 12.0)) ?: return CastResult.Fail("cast.no-target")
        val windup = context.paramInt("windup-ticks", 8)
        val hold = context.ticks("stun", 1.5)
        context.services.vfx.particles.animate(windup) { _ ->
            target.world.spawnParticle(Particle.SNOWFLAKE, target.location.add(0.0, 1.0, 0.0), 6, 0.5, 0.8, 0.5, 0.0)
        }
        target.world.playSound(target.location, Sound.BLOCK_POWDER_SNOW_PLACE, 1.2f, 0.6f)
        val plugin = context.services.plugin
        plugin.server.scheduler.runTaskLater(plugin, Runnable {
            if (!target.isValid || target.isDead || !player.isOnline) return@Runnable
            target.velocity = Vector(0.0, context.param("lift", 0.45), 0.0)
            context.services.status.apply(target, StatusType.STUN, hold, player)
            val ice = Props.block(plugin, target.location.add(-0.6, 0.0, -0.6), Material.PACKED_ICE.createBlockData(), hold, 1.2f, target.height.toFloat() + 0.4f)
            context.services.vfx.particles.animate(hold) { _ -> if (ice.isValid) ice.teleport(target.location.add(-0.6, 0.0, -0.6)) }
            target.world.playSound(target.location, Sound.BLOCK_GLASS_PLACE, 1.2f, 0.7f)
            plugin.server.scheduler.runTaskLater(plugin, Runnable { shatter(context, target) }, hold.toLong())
        }, windup.toLong())
        return CastResult.Ok
    }

    private fun shatter(context: CastContext, target: LivingEntity) {
        val player = context.player
        if (!target.isValid || !player.isOnline) return
        context.services.damage.deal(player, target, context.param("damage", 6.0))
        val at = target.location.add(0.0, 1.0, 0.0)
        at.world.spawnParticle(Particle.BLOCK, at, 40, 0.5, 0.7, 0.5, 0.0, Material.PACKED_ICE.createBlockData())
        at.world.playSound(at, Sound.BLOCK_GLASS_BREAK, 1.4f, 0.7f)
        if (!context.has("shatter")) return
        Friends.foes(player, at, context.param("shatter-radius", 3.0)).filter { it != target }.forEach {
            context.services.damage.deal(player, it, context.param("shatter-damage", 3.0))
            owner.chill(player, it)
        }
    }
}
