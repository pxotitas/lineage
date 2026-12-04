package lineage.px.classes.magicians_red

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.model.StandFollower
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound

// "Crossfire Hurricane Special!" A ring of ankhs that hunt down whoever is close. Eternal Ankh: each one bursts into a small cross.
class CrossfireSpecial(private val owner: MagiciansRedClass) : Ability("crossfire_special", AbilitySlot.ULTIMATE) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val targets = Targeting.radius(player.location, context.param("range", 14.0), player)
        if (targets.isEmpty()) return CastResult.Fail("cast.no-target")
        context.services.stands.show(player, MagiciansRedClass.STAND, 40, StandFollower.Anchor.FRONT, "barrage")
        val count = context.paramInt("count", 6)
        repeat(count) { i ->
            val angle = Math.PI * 2 * i / count
            val from = player.eyeLocation.add(Math.cos(angle) * 1.2, 0.3, Math.sin(angle) * 1.2)
            val shot = context.services.shots.fire(player, from, from.toVector().subtract(player.eyeLocation.toVector()).normalize().multiply(0.6),
                Material.TOTEM_OF_UNDYING, 60, 0.6, 0.6f) { target ->
                owner.burn(context, target, context.param("damage", 4.0), context.param("burn", 4.0))
                if (context.has("eternal_ankh")) owner.cross(context, target.location, 2.5, context.param("damage", 4.0) / 2)
            }
            shot.homing = targets[i % targets.size]
            shot.homingStrength = context.param("homing", 0.25)
            shot.trail = { it.world.spawnParticle(Particle.FLAME, it, 2, 0.05, 0.05, 0.05, 0.0) }
        }
        player.world.playSound(player.location, Sound.ENTITY_BLAZE_SHOOT, 1.2f, 0.5f)
        context.services.messages.actionBar(player, "classes.magicians_red.shout.special")
        return CastResult.Ok
    }
}
