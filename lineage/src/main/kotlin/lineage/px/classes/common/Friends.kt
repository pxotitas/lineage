package lineage.px.classes.common

import lineage.px.core.combat.Allies
import lineage.px.core.combat.Targeting
import org.bukkit.Location
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Tameable

// Who an area ability helps (the caster and allied players) and who it hurts (everything else, minus the caster's own pets and minions).
object Friends {
    fun around(player: Player, center: Location, radius: Double): List<Player> =
        center.world.players.filter {
            (it == player || Allies.allied(player, it)) && !it.isDead && it.location.distanceSquared(center) <= radius * radius
        }

    fun foes(player: Player, center: Location, radius: Double): List<LivingEntity> =
        Targeting.radius(center, radius, player).filter {
            !Allies.allied(player, it) && it != player.vehicle && (it as? Tameable)?.owner != player && Minions.masterOf(it) != player
        }
}
