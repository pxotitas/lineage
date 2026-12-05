package lineage.px.classes.frostborn

import lineage.px.classes.common.Friends
import lineage.px.classes.common.Props
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.ability.CastContext
import lineage.px.core.ability.CastResult
import lineage.px.core.combat.Allies
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.entity.Player
import org.bukkit.entity.Projectile
import org.bukkit.util.Vector
import java.util.UUID
import kotlin.math.abs

// A wall of ice (displays only) rises ahead: it stops enemy projectiles and shoves back whoever walks into it.
// Living Glacier makes it last twice as long and chill whoever touches it.
class IceWall(private val owner: FrostbornClass) : Ability("ice_wall", AbilitySlot.UTILITY) {
    override fun cast(context: CastContext): CastResult {
        val player = context.player
        val forward = player.location.direction.setY(0).normalize()
        val side = Vector(-forward.z, 0.0, forward.x)
        val center = Props.ground(player.location.add(forward.clone().multiply(context.param("distance", 2.5))).add(0.0, 1.0, 0.0)) ?: player.location
        val width = context.param("width", 5.0)
        val height = context.param("height", 3.0)
        val living = context.has("living_glacier")
        val ticks = context.ticks("duration", 5.0) * if (living) 2 else 1
        for (w in 0 until width.toInt()) for (h in 0 until height.toInt()) {
            val at = center.clone().add(side.clone().multiply(w - width / 2 + 0.5)).add(-0.5, h.toDouble(), -0.5)
            Props.block(context.services.plugin, at, (if (h == height.toInt() - 1) Material.ICE else Material.PACKED_ICE).createBlockData(), ticks)
        }
        player.world.playSound(center, Sound.BLOCK_GLASS_PLACE, 1.5f, 0.5f)
        val touched = HashMap<UUID, Int>()
        val offset = { at: Location -> at.toVector().subtract(center.toVector()) }
        context.services.vfx.particles.animate(ticks) { _ ->
            if (!player.isOnline) return@animate
            center.world.getNearbyEntitiesByType(Projectile::class.java, center.clone().add(0.0, height / 2, 0.0), width / 2 + 1, height / 2 + 1, width / 2 + 1).forEach {
                val shooter = it.shooter as? Player
                if (shooter == player || (shooter != null && Allies.allied(player, shooter))) return@forEach
                val d = offset(it.location)
                if (abs(d.dot(forward)) < 0.8 && abs(d.dot(side)) <= width / 2 && d.y in -0.5..height + 0.5) it.remove()
            }
            Friends.foes(player, center, width / 2 + 1.5).forEach {
                val d = offset(it.location)
                if (abs(d.dot(forward)) > 0.9 || abs(d.dot(side)) > width / 2 || d.y !in -1.5..height) return@forEach
                it.velocity = forward.clone().multiply(if (d.dot(forward) >= 0) 1.0 else -1.0).multiply(context.param("push", 0.6)).setY(0.15)
                if (living && (touched[it.uniqueId] ?: 0) <= Bukkit.getCurrentTick()) {
                    touched[it.uniqueId] = Bukkit.getCurrentTick() + 20
                    owner.chill(player, it)
                }
            }
        }
        return CastResult.Ok
    }
}
