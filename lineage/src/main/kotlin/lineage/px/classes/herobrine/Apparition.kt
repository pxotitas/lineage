package lineage.px.classes.herobrine

import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import lineage.px.core.combat.Targeting
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player

// He is simply there, behind the one he was looking at, facing their back. Only a marked target will do.
class Apparition(private val owner: HerobrineClass) : Ability("apparition", AbilitySlot.PRIMARY_2) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val target = Targeting.look(player, context.param("range", 18.0), 0.8)
            ?.takeIf { player.hasLineOfSight(it) && !(it is Player && Allies.allied(player, it)) }
            ?: return CastResult.Fail("cast.no-target")
        val facing = target.location.direction.setY(0)
        if (facing.lengthSquared() < 1.0E-4) return CastResult.Fail("cast.blocked")
        val spot = target.location.subtract(facing.normalize().multiply(context.param("behind", 1.6)))
        var lift = 0
        while (!standable(spot) && lift++ < 2) spot.add(0.0, 1.0, 0.0)
        if (!standable(spot)) return CastResult.Fail("cast.blocked")
        owner.unvanish(player)
        val from = player.location
        from.world.spawnParticle(Particle.SMOKE, from.clone().add(0.0, 1.0, 0.0), 30, 0.3, 0.7, 0.3, 0.02)
        spot.direction = target.location.toVector().subtract(spot.toVector())
        player.teleport(spot)
        spot.world.spawnParticle(Particle.SMOKE, spot.clone().add(0.0, 1.0, 0.0), 30, 0.3, 0.7, 0.3, 0.02)
        spot.world.playSound(spot, Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 0.5f)
        owner.ambushFor(player, context.ticks("ambush-seconds", 3.0))
        return CastResult.Ok
    }

    private fun standable(at: Location): Boolean = at.block.isPassable && at.clone().add(0.0, 1.0, 0.0).block.isPassable
}
