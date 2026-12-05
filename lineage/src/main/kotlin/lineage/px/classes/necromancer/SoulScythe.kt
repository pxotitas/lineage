package lineage.px.classes.necromancer

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Targeting
import lineage.px.core.vfx.Shapes
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.attribute.Attribute

// A wide scythe sweep that heals her for part of the damage dealt. Reaper: every enemy hit gives a Soul.
class SoulScythe(private val owner: NecromancerClass) : Ability("soul_scythe", AbilitySlot.PRIMARY_1) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val range = context.param("range", 4.0)
        val degrees = context.param("degrees", 120.0)
        val damage = context.param("damage", 5.0)
        val origin = player.location.add(0.0, 1.0, 0.0)
        Shapes.arc(origin, player.location.direction.setY(0).normalize(), range, degrees, 24).forEach {
            it.world.spawnParticle(Particle.SOUL_FIRE_FLAME, it, 1, 0.0, 0.0, 0.0, 0.0)
        }
        val foes = Friends.foes(player, player.location, range + 1).toSet()
        var dealt = 0.0
        Targeting.cone(player, range, degrees).filter { it in foes }.forEach {
            if (context.services.damage.deal(player, it, damage)) {
                dealt += damage
                if (owner.has(player, "reaper")) owner.gainSoul(player, it.location)
            }
        }
        if (dealt > 0) {
            val max = player.getAttribute(Attribute.MAX_HEALTH)?.value ?: 20.0
            player.health = (player.health + dealt * context.param("lifesteal", 0.25)).coerceAtMost(max)
            player.world.spawnParticle(Particle.SOUL, player.location.add(0.0, 1.0, 0.0), 4, 0.3, 0.4, 0.3, 0.02)
        }
        player.world.playSound(player.location, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 1f, 0.6f)
        player.world.playSound(player.location, Sound.PARTICLE_SOUL_ESCAPE, 1f, 1f)
        return CastResult.Ok
    }
}
