package lineage.px.classes.ringo

import lineage.px.classes.common.Hitscan
import lineage.px.core.ability.CastContext
import lineage.px.core.combat.DamageKind
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound

// One revolver shot along the line of sight. The Seventh Bullet ignores armour; a shot out of an ambush hits harder.
object Revolver {
    fun fire(owner: RingoClass, context: CastContext, damage: Double, range: Double) {
        val player = context.player
        val seventh = owner.shoot(player)
        val ambush = owner.takeAmbush(player)
        val line = Hitscan.line(player, range, 0.2)
        Hitscan.draw(context.services.vfx.particles, player, line.end, Color.fromRGB(255, 230, 150), 0.5f, 0.6)
        player.world.spawnParticle(Particle.SMOKE, player.eyeLocation.add(player.eyeLocation.direction), 4, 0.05, 0.05, 0.05, 0.01)
        line.targets.firstOrNull()?.let {
            val total = damage * (if (ambush) 1 + owner.passive(player, "ambush-bonus", 0.5) else 1.0)
            context.services.damage.deal(player, it, total, if (seventh) DamageKind.MAGIC else DamageKind.PROJECTILE)
        }
        player.world.playSound(player.location, Sound.ENTITY_GENERIC_EXPLODE, 0.5f, 2f)
    }
}
