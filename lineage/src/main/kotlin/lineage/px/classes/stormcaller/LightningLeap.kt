package lineage.px.classes.stormcaller

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import org.bukkit.FluidCollisionMode
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity

// Turns into a bolt and is instantly a few blocks ahead, hurting whoever was in the way. Walls stop her.
class LightningLeap(private val owner: StormcallerClass) : Ability("lightning_leap", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val start = player.location.add(0.0, 0.6, 0.0)
        val direction = player.location.direction
        val range = context.param("range", 8.0)
        val blocked = player.world.rayTraceBlocks(start, direction, range, FluidCollisionMode.NEVER, true)
        val length = ((blocked?.hitPosition?.distance(start.toVector()) ?: range) - 0.7).coerceAtLeast(0.0)
        if (length < 1.0) return CastResult.Fail("cast.blocked")
        val destination = start.clone().add(direction.clone().multiply(length)).subtract(0.0, 0.6, 0.0)
        var lift = 0
        while (!destination.block.isPassable && lift++ < 2) destination.add(0.0, 1.0, 0.0)
        if (!destination.block.isPassable || !destination.clone().add(0.0, 1.0, 0.0).block.isPassable) return CastResult.Fail("cast.blocked")
        player.world.getNearbyEntities(start.clone().add(direction.clone().multiply(length / 2)), length / 2 + 1, 2.0, length / 2 + 1)
            .filterIsInstance<LivingEntity>()
            .filter { it != player && !it.isDead && !(it is org.bukkit.entity.Player && Allies.allied(player, it)) }
            .filter { it.boundingBox.expand(0.6).rayTrace(start.toVector(), direction, length) != null }
            .forEach { context.services.damage.deal(player, it, context.param("damage", 3.0)) }
        owner.spark(start, destination.clone().add(0.0, 1.0, 0.0))
        destination.yaw = player.location.yaw
        destination.pitch = player.location.pitch
        player.teleport(destination)
        player.fallDistance = 0f
        player.world.playSound(destination, Sound.ENTITY_LIGHTNING_BOLT_IMPACT, 0.8f, 2f)
        owner.charge(player)
        return CastResult.Ok
    }
}
