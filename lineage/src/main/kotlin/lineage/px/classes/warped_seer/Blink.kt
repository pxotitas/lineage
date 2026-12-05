package lineage.px.classes.warped_seer

import lineage.px.classes.common.Charges
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.FluidCollisionMode
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player

// Teleports to where she aims and leaves an Echo behind. Pressing again while the Echo lasts takes her back to it
// without touching the cooldown. Double Echo gives two charges; with a charge left, sneak to go back instead.
class Blink(private val owner: WarpedSeerClass) : Ability("blink", AbilitySlot.UTILITY) {
    override fun ignoresCooldown(context: CastContext): Boolean = owner.echo(context.player) != null

    override fun cooldownTicks(context: CastContext): Int =
        Charges.cooldown(context.player, id, if (owner.has(context.player, "double_echo")) 2 else 1, super.cooldownTicks(context))

    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val spare = owner.has(player, "double_echo") && !player.isSneaking && context.services.cooldowns.remaining(player.uniqueId, id) == 0
        if (!spare) owner.echo(player)?.let { echo ->
            owner.clearEcho(player)
            jump(player, echo.at.clone().apply { yaw = player.location.yaw; pitch = player.location.pitch })
            return CastResult.Silent
        }
        val start = player.eyeLocation
        val direction = start.direction
        val range = context.param("range", 16.0)
        val blocked = player.world.rayTraceBlocks(start, direction, range, FluidCollisionMode.NEVER, true)
        val length = ((blocked?.hitPosition?.distance(start.toVector()) ?: range) - 0.6).coerceAtLeast(0.0)
        if (length < 1.5) return CastResult.Fail("cast.blocked")
        val destination = start.clone().add(direction.clone().multiply(length)).subtract(0.0, 1.6, 0.0)
        var lift = 0
        while (!standable(destination) && lift++ < 2) destination.add(0.0, 1.0, 0.0)
        if (!standable(destination)) return CastResult.Fail("cast.blocked")
        owner.leaveEcho(player, player.location, context.ticks("echo", 3.0))
        jump(player, destination.apply { yaw = player.location.yaw; pitch = player.location.pitch })
        return CastResult.Ok
    }

    private fun standable(at: Location): Boolean = at.block.isPassable && at.clone().add(0.0, 1.0, 0.0).block.isPassable

    private fun jump(player: Player, to: Location) {
        val from = player.location
        from.world.spawnParticle(Particle.PORTAL, from.clone().add(0.0, 1.0, 0.0), 30, 0.3, 0.7, 0.3, 0.5)
        player.teleport(to)
        player.fallDistance = 0f
        to.world.spawnParticle(Particle.REVERSE_PORTAL, to.clone().add(0.0, 1.0, 0.0), 20, 0.3, 0.7, 0.3, 0.05)
        from.world.playSound(from, Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1.2f)
        to.world.playSound(to, Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1.2f)
    }
}
