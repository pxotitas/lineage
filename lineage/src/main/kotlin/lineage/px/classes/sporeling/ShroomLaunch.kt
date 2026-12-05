package lineage.px.classes.sporeling

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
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
import org.bukkit.util.Vector

// A mushroom springs under her feet and throws her forward; landing shakes spores loose that slow.
// Giant Mushroom leaves a bouncy cap behind that launches allies.
class ShroomLaunch(private val owner: SporelingClass) : Ability("shroom_launch", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val start = player.location
        Props.block(context.services.plugin, start, Material.RED_MUSHROOM.createBlockData(), 10, 1.2f, 1.2f)
        player.velocity = start.direction.setY(0).normalize().multiply(context.param("power", 1.4)).setY(context.param("lift", 1.0))
        owner.fallGrace(player, context.ticks("air-time", 4.0))
        player.world.playSound(start, Sound.BLOCK_SLIME_BLOCK_PLACE, 1.2f, 0.6f)
        var age = 0
        var landed = false
        context.services.vfx.particles.animate(context.ticks("air-time", 4.0)) { _ ->
            if (landed || !player.isOnline) return@animate
            if (++age > 5 && player.isOnGround) {
                landed = true
                land(context, player.location)
            }
        }
        if (context.has("giant_mushroom")) trampoline(context, start)
        return CastResult.Ok
    }

    private fun land(context: CastContext, at: Location) {
        val player = context.player
        val radius = context.param("radius", 3.0)
        Friends.foes(player, at, radius).forEach { context.services.status.apply(it, StatusType.SLOW, context.ticks("slow-duration", 2.0), player, context.param("slow", 0.35)) }
        at.world.spawnParticle(Particle.DUST, at.clone().add(0.0, 0.3, 0.0), 30, radius / 2, 0.2, radius / 2, 0.0, Particle.DustOptions(Color.fromRGB(150, 110, 70), 1.5f))
        at.world.playSound(at, Sound.BLOCK_FUNGUS_BREAK, 1.2f, 0.8f)
    }

    private fun trampoline(context: CastContext, at: Location) {
        val player = context.player
        val ticks = context.ticks("trampoline", 6.0)
        val ground = Props.ground(at.clone().add(0.0, 1.0, 0.0)) ?: at
        Props.block(context.services.plugin, ground.clone().add(-0.5, 0.0, -0.5), Material.RED_MUSHROOM_BLOCK.createBlockData(), ticks, 1.6f, 0.5f)
        val bounced = HashMap<java.util.UUID, Int>()
        var age = 0
        context.services.vfx.particles.animate(ticks) { _ ->
            age++
            Friends.around(player, ground, 1.2).filter { it.location.y - ground.y < 0.9 && (bounced[it.uniqueId] ?: -99) + 10 < age }.forEach {
                bounced[it.uniqueId] = age
                it.velocity = it.velocity.add(Vector(0.0, context.param("bounce", 1.3), 0.0))
                owner.fallGrace(it, 60)
                it.world.playSound(it.location, Sound.BLOCK_SLIME_BLOCK_FALL, 1f, 1.2f)
            }
        }
    }
}
