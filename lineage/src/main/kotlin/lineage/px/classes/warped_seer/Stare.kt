package lineage.px.classes.warped_seer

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
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType

// Locks eyes with a target, like an enderman. If it was looking back: stun, Weakness and glow. If not: a slow and glow.
// Void Gaze stuns even when the target looks away.
class Stare(private val owner: WarpedSeerClass) : Ability("stare", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 16.0), 0.8)
            ?.takeIf { player.hasLineOfSight(it) && !(it is Player && Allies.allied(player, it)) }
            ?: return CastResult.Fail("cast.no-target")
        val glow = context.ticks("glow", 3.0)
        target.addPotionEffect(PotionEffect(PotionEffectType.GLOWING, glow, 0))
        player.world.playSound(player.location, Sound.ENTITY_ENDERMAN_STARE, 1f, 1.2f)
        target.world.spawnParticle(Particle.PORTAL, target.eyeLocation, 20, 0.2, 0.2, 0.2, 0.4)
        if (owner.has(player, "void_gaze") || lookingAt(target, player, context.param("angle", 35.0))) {
            context.services.status.apply(target, StatusType.STUN, context.ticks("stun", 1.5), player)
            target.addPotionEffect(PotionEffect(PotionEffectType.WEAKNESS, context.ticks("weakness", 4.0), 0))
            target.world.playSound(target.location, Sound.ENTITY_ENDERMAN_SCREAM, 0.8f, 1.2f)
        } else {
            context.services.status.apply(target, StatusType.SLOW, context.ticks("slow", 2.0), player, 0.3)
        }
        return CastResult.Ok
    }

    private fun lookingAt(target: LivingEntity, seer: Player, degrees: Double): Boolean {
        val eye = target.eyeLocation
        val to = seer.eyeLocation.toVector().subtract(eye.toVector())
        if (to.lengthSquared() < 1.0E-4) return true
        return eye.direction.normalize().dot(to.normalize()) >= Math.cos(Math.toRadians(degrees))
    }
}
