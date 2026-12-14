package lineage.px.classes.sculk_warden

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.DamageKind
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.util.Vector

// Charges for a second like a warden, then booms in a line through walls and armour.
// Reverberation echoes the same line a second later at half damage. Awakening makes it come back fast.
class SonicShriek(private val owner: SculkWardenClass) : Ability("sonic_shriek", AbilitySlot.PRIMARY_2) {
    override fun cooldownTicks(context: CastContext): Int =
        if (owner.awakened(context.player)) context.ticks("awaken-cooldown", 4.0) else super.cooldownTicks(context)

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val windup = context.paramInt("windup-ticks", 20)
        context.services.vfx.particles.animate(windup) { progress ->
            val front = player.eyeLocation.add(player.location.direction.multiply(1.2))
            front.world.spawnParticle(Particle.SCULK_SOUL, front, 4, 0.5 * (1 - progress), 0.5 * (1 - progress), 0.5 * (1 - progress), 0.01)
        }
        player.world.playSound(player.location, Sound.ENTITY_WARDEN_SONIC_CHARGE, 1.2f, 1f)
        val plugin = context.services.plugin
        plugin.server.scheduler.runTaskLater(plugin, Runnable {
            if (!player.isOnline || player.isDead) return@Runnable
            val origin = player.eyeLocation
            val direction = origin.direction.clone()
            boom(context, origin, direction, 1.0)
            if (owner.has(player, "reverberation")) {
                plugin.server.scheduler.runTaskLater(plugin, Runnable { if (player.isOnline) boom(context, origin, direction, 0.5) }, 20L)
            }
        }, windup.toLong())
        return CastResult.Ok
    }

    private fun boom(context: CastContext, origin: Location, direction: Vector, scale: Double) {
        val player = context.player
        val length = context.param("range", 16.0)
        val width = context.param("width", 0.8)
        for (i in 1..length.toInt() step 2) {
            origin.world.spawnParticle(Particle.SONIC_BOOM, origin.clone().add(direction.clone().multiply(i.toDouble())), 1, 0.0, 0.0, 0.0, 0.0)
        }
        val middle = origin.clone().add(direction.clone().multiply(length / 2))
        Friends.foes(player, middle, length / 2 + 2).filter {
            it.boundingBox.expand(width).rayTrace(origin.toVector(), direction, length) != null
        }.forEach {
            context.services.damage.deal(player, it, context.param("damage", 9.0) * scale, DamageKind.MAGIC)
            it.velocity = direction.clone().multiply(context.param("push", 1.0) * scale).setY(0.2)
        }
        origin.world.playSound(origin, Sound.ENTITY_WARDEN_SONIC_BOOM, 1.2f, 1f)
    }
}
