package lineage.px.classes.sporeling

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Item
import org.bukkit.inventory.ItemStack

// Throws a mushroom that pops on impact: damage and slow around it, then a spore patch that hurts whoever stands in it.
class Puffball(private val owner: SporelingClass) : Ability("puffball", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val item = player.world.dropItem(player.eyeLocation, ItemStack(Material.RED_MUSHROOM)) {
            it.setCanPlayerPickup(false)
            it.setCanMobPickup(false)
            it.isPersistent = false
            it.velocity = player.eyeLocation.direction.multiply(context.param("throw", 1.2))
        }
        var popped = false
        var age = 0
        context.services.vfx.particles.animate(context.paramInt("flight-ticks", 40)) { _ ->
            if (popped) return@animate
            age++
            val hit = age > 2 && (item.isOnGround || !item.isValid || Friends.foes(player, item.location, 1.0).isNotEmpty())
            if (hit || age >= context.paramInt("flight-ticks", 40)) {
                popped = true
                pop(context, item, item.location)
            }
        }
        player.world.playSound(player.location, Sound.ENTITY_SNOWBALL_THROW, 1f, 0.7f)
        return CastResult.Ok
    }

    private fun pop(context: CastContext, item: Item, at: Location) {
        val player = context.player
        item.remove()
        val radius = context.param("radius", 3.0)
        Friends.foes(player, at, radius).forEach {
            owner.spore(player, it, context.param("damage", 4.0))
            context.services.status.apply(it, StatusType.SLOW, context.ticks("slow-duration", 1.5), player, context.param("slow", 0.3))
        }
        at.world.spawnParticle(Particle.DUST, at, 40, radius / 2, 0.4, radius / 2, 0.0, Particle.DustOptions(Color.fromRGB(150, 110, 70), 1.6f))
        at.world.playSound(at, Sound.BLOCK_FUNGUS_BREAK, 1.4f, 0.6f)
        Zones.run(context, { at }, radius, context.ticks("patch", 4.0), 10, draw = { center, r ->
            center.world.spawnParticle(Particle.SPORE_BLOSSOM_AIR, center.clone().add(0.0, 0.2, 0.0), 6, r / 2, 0.1, r / 2, 0.0)
        }) { _, center ->
            Friends.foes(player, center, radius).forEach { owner.spore(player, it, context.param("patch-damage", 1.0)) }
        }
    }
}
