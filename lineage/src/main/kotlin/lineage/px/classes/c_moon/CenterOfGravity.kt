package lineage.px.classes.c_moon

import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.model.StandFollower
import lineage.px.core.vfx.Shapes
import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.util.Vector
import java.util.UUID

// For a few seconds "down" means "toward Pucci" for every enemy around him. They fall sideways into him
// and every landing hurts like a fall. Walking straight away is the way out.
class CenterOfGravity : Ability("center_of_gravity", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val radius = context.param("radius", 20.0)
        val ticks = context.ticks("duration", 6.0)
        val pull = context.param("pull", 0.6)
        val gap = context.ticks("impact-cooldown", 1.0)
        val lastHit = HashMap<UUID, Int>()
        context.services.stands.show(player, CMoonClass.STAND, ticks, StandFollower.Anchor.SHOULDER, "summon")
        context.services.messages.actionBar(player, "classes.c_moon.shout.center")
        player.world.playSound(player.location, Sound.BLOCK_BEACON_ACTIVATE, 1.2f, 0.5f)
        Zones.run(context, { player.location.takeIf { player.isOnline && !player.isDead } }, radius, ticks, interval = 1,
            draw = { at, r -> context.services.vfx.particles.dust(Shapes.ring(at.clone().add(0.0, 0.2, 0.0), r, 72), Color.fromRGB(60, 140, 50), 1.4f) },
        ) { inside, at ->
            val now = Bukkit.getCurrentTick()
            inside.forEach { target ->
                val delta = at.toVector().add(Vector(0.0, 1.0, 0.0)).subtract(target.location.toVector())
                val distance = delta.length()
                if (distance < 2.2) {
                    if (now - (lastHit[target.uniqueId] ?: -gap) < gap) return@forEach
                    lastHit[target.uniqueId] = now
                    context.services.damage.deal(player, target, context.param("impact", 2.5), ignoreInvulnerability = true)
                    target.velocity = delta.multiply(-0.4).setY(0.3)
                    target.world.spawnParticle(Particle.BLOCK_CRUMBLE, target.location, 12, 0.3, 0.1, 0.3, 0.0, Material.STONE.createBlockData())
                    target.world.playSound(target.location, Sound.ENTITY_GENERIC_SMALL_FALL, 1f, 0.6f)
                } else {
                    target.velocity = delta.normalize().multiply(pull)
                    target.fallDistance = 0f
                }
            }
        }
        return CastResult.Ok
    }
}
