package lineage.px.classes.mariner

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound

// Throws a harpoon straight ahead and reels the target in. With Anchor she reels herself to the target instead.
class Harpoon(private val owner: MarinerClass) : Ability("harpoon", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val direction = player.eyeLocation.direction
        val speed = context.param("speed", 2.4)
        val shot = context.services.shots.fire(player, player.eyeLocation.add(direction.clone().multiply(0.6)), direction.clone().multiply(speed),
            Material.TRIDENT, (context.param("range", 18.0) / speed).toInt(), 0.45, 0.8f) { target ->
            context.services.damage.deal(player, target, context.param("damage", 5.0))
            target.world.playSound(target.location, Sound.ITEM_TRIDENT_HIT, 1f, 1f)
            val between = player.location.toVector().subtract(target.location.toVector())
            if (between.lengthSquared() < 0.01) return@fire
            if (context.has("anchor")) {
                val distance = between.length()
                player.velocity = between.normalize().multiply(-(distance * 0.22).coerceAtMost(2.2)).setY(0.35)
                owner.fallGrace(player, 40)
            } else {
                target.velocity = between.normalize().multiply(context.param("pull", 0.9)).setY(0.25)
            }
        }
        shot.trail = { it.world.spawnParticle(Particle.BUBBLE_POP, it, 2, 0.05, 0.05, 0.05, 0.0) }
        player.world.playSound(player.location, Sound.ITEM_TRIDENT_THROW, 1f, 0.9f)
        return CastResult.Ok
    }
}
