package lineage.px.classes.gold_experience_requiem

import lineage.px.classes.common.Zones
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.model.StandFollower
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Projectile
import java.util.UUID

// Everything enemies do around Giorno goes back to zero: they're pulled back to where they stood, their shots fly home,
// they can't heal, and whoever should die there is stuck in a loop before dying for real.
// The Truth (keystone): longer, and the loop lasts much longer.
class ReturnToZero(private val loop: ZeroLoop) : Ability("return_to_zero", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val center = player.location
        val radius = context.param("radius", 12.0)
        val ticks = context.ticks("duration", 8.0)
        val rewind = context.ticks("rewind", 2.0).coerceAtLeast(10)
        val loopTicks = context.ticks("loop", 4.0)
        val origins = HashMap<UUID, Location>()
        context.services.stands.show(player, GoldExperienceRequiemClass.STAND, ticks, StandFollower.Anchor.SHOULDER, "summon")
        context.services.messages.actionBar(player, "classes.gold_experience_requiem.shout.zero")
        player.world.playSound(center, Sound.BLOCK_BEACON_ACTIVATE, 1.2f, 0.7f)
        var age = 0
        Zones.run(context, { center }, radius, ticks, interval = 1,
            draw = { at, r -> context.services.vfx.particles.dust(Shapes.ring(at.clone().add(0.0, 0.2, 0.0), r, 60), Color.fromRGB(255, 215, 90), 1.3f) },
        ) { inside, at ->
            val enemies = inside.filter { !(it is Player && Allies.allied(player, it)) }
            enemies.forEach { target ->
                if (target.uniqueId !in origins) {
                    origins[target.uniqueId] = target.location
                    loop.catch(target, player.uniqueId, ticks - age, loopTicks)
                    context.services.status.apply(target, StatusType.ANTI_HEAL, ticks - age, player)
                }
            }
            if (age > 0 && age % rewind == 0) enemies.forEach { back(it, origins[it.uniqueId]) }
            at.world.getNearbyEntities(at, radius, radius, radius).filterIsInstance<Projectile>().forEach { shot ->
                val shooter = shot.shooter as? LivingEntity ?: return@forEach
                if (shooter == player || (shooter is Player && Allies.allied(player, shooter))) return@forEach
                val home = shooter.location.add(0.0, 1.0, 0.0).toVector().subtract(shot.location.toVector())
                if (home.lengthSquared() > 1.0E-4) shot.velocity = home.normalize().multiply(shot.velocity.length().coerceAtLeast(0.6))
            }
            age++
        }
        return CastResult.Ok
    }

    private fun back(target: LivingEntity, origin: Location?) {
        if (origin == null || !target.isValid || target.world != origin.world) return
        target.teleport(origin.clone().setDirection(target.location.direction))
        target.velocity = target.velocity.zero()
        target.world.playSound(origin, Sound.ENTITY_ENDERMAN_TELEPORT, 0.6f, 0.5f)
    }
}
