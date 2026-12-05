package lineage.px.classes.infernal_smith

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.util.Transformation
import org.joml.Quaternionf
import org.joml.Vector3f

// Leaps and comes down with an anvil: heavy damage and a short stun around where she lands.
// Double Anvil drops a second one on the same spot a second later.
class Anvil(private val owner: InfernalSmithClass) : Ability("anvil", AbilitySlot.PRIMARY_3) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 3.0)
        player.velocity = player.location.direction.setY(0).normalize().multiply(context.param("leap", 0.7)).setY(0.9)
        player.world.playSound(player.location, Sound.ENTITY_IRON_GOLEM_ATTACK, 1f, 0.6f)
        var age = 0
        var landed = false
        context.services.vfx.particles.animate(40) { _ ->
            if (landed || !player.isOnline || player.isDead) return@animate
            player.fallDistance = 0f
            val ground = Props.ground(player.location)
            if (ground != null && age % 2 == 0) {
                context.services.vfx.particles.dust(Shapes.ring(ground.clone().add(0.0, 0.1, 0.0), radius, 20), Color.fromRGB(60, 60, 60), 1.3f)
            }
            if (age++ > 4 && (player.isOnGround || age >= 39)) {
                landed = true
                val at = ground ?: player.location
                slam(context, at, radius)
                if (owner.has(player, "double_anvil")) {
                    context.services.vfx.telegraph.circle(at, radius, 20, Color.fromRGB(90, 90, 90)) { if (player.isOnline) slam(context, at, radius) }
                }
            }
        }
        owner.heat(player, owner.passive(player, "ability-heat", 20.0).toInt())
        return CastResult.Ok
    }

    private fun slam(context: CastContext, at: Location, radius: Double) {
        val player = context.player
        val anvil = Props.block(context.services.plugin, at.clone().add(0.0, 3.0, 0.0), Material.ANVIL.createBlockData(), 24, 1.2f, 1.2f)
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable {
            if (!anvil.isValid) return@Runnable
            anvil.interpolationDelay = 0
            anvil.interpolationDuration = 3
            anvil.transformation = Transformation(Vector3f(-0.6f, -3f, -0.6f), Quaternionf(), Vector3f(1.2f, 1.2f, 1.2f), Quaternionf())
        }, 1L)
        Friends.foes(player, at, radius).forEach {
            context.services.damage.deal(player, it, context.param("damage", 8.0), ignoreInvulnerability = true)
            context.services.status.apply(it, StatusType.STUN, context.ticks("stun", 0.6), player)
        }
        at.world.spawnParticle(Particle.BLOCK, at.clone().add(0.0, 0.2, 0.0), 30, radius / 2, 0.1, radius / 2, Material.ANVIL.createBlockData())
        at.world.spawnParticle(Particle.LAVA, at.clone().add(0.0, 0.3, 0.0), 6, radius / 3, 0.1, radius / 3, 0.0)
        at.world.playSound(at, Sound.BLOCK_ANVIL_LAND, 1.2f, 0.6f)
    }
}
