package lineage.px.classes.nomad

import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Nomad. Every ten blocks walked is a Mile; the next Sand Arrow spends them all. Standing still bleeds them away.
class NomadClass : LineageClass("nomad") {
    override val icon: Material = Material.SAND

    private class Road(var last: Location, var travelled: Double = 0.0, var miles: Int = 0, var moved: Int = 0)

    private val playing = HashSet<UUID>()
    private val roads = HashMap<UUID, Road>()
    private val horizon = HashMap<UUID, Int>()
    private val storms = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(SandArrow(this), Mirage(this), Sandstorm(this), DuneDash(this), Horizon(this))

    override fun listeners(): List<Listener> = listOf(NomadListener(this))

    fun playing(player: Player): Boolean = player.uniqueId in playing

    fun miles(player: Player): Int = if (horizonActive(player)) MAX else roads[player.uniqueId]?.miles ?: 0

    fun addMiles(player: Player, amount: Int) {
        val road = roads[player.uniqueId] ?: return
        road.miles = (road.miles + amount).coerceIn(0, MAX)
    }

    fun spendMiles(player: Player): Int {
        val had = miles(player)
        if (!horizonActive(player)) roads[player.uniqueId]?.miles = 0
        return had
    }

    fun horizonActive(player: Player): Boolean = (horizon[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()

    fun startHorizon(player: Player, ticks: Int) {
        horizon[player.uniqueId] = Bukkit.getCurrentTick() + ticks
        player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, ticks, 1, true, false, true))
    }

    fun stormed(player: Player): Boolean = (storms[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()

    fun startStorm(player: Player, ticks: Int) {
        storms[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        when (event.cause) {
            EntityDamageEvent.DamageCause.FIRE, EntityDamageEvent.DamageCause.FIRE_TICK, EntityDamageEvent.DamageCause.LAVA,
            EntityDamageEvent.DamageCause.HOT_FLOOR -> event.damage *= 1 - passive(player, "heat-resist", 0.5)
            else -> {}
        }
        if (stormed(player) && has(player, "storm_eye")) event.damage *= 1 - param(player, "sandstorm", "eye-reduction", 0.3)
    }

    override fun onTick(player: Player) {
        playing += player.uniqueId
        val road = roads.getOrPut(player.uniqueId) { Road(player.location) }
        val now = player.location
        if (now.world == road.last.world) {
            val step = Math.hypot(now.x - road.last.x, now.z - road.last.z)
            if (step in 0.02..3.0) {
                road.moved = player.ticksLived
                road.travelled += step
                val per = passive(player, "mile-blocks", 10.0)
                while (road.travelled >= per) {
                    road.travelled -= per
                    road.miles = (road.miles + 1).coerceAtMost(MAX)
                }
            }
        }
        road.last = now
        if (player.ticksLived % 20 != 0) return
        if (player.ticksLived - road.moved > 60 && road.miles > 0) road.miles--
        if (now.block.temperature < 0.15) player.addPotionEffect(PotionEffect(PotionEffectType.SLOWNESS, 40, 0, true, false, false))
    }

    override fun hud(player: Player): Component? {
        val count = miles(player)
        if (count == 0) return null
        return Component.text("➤".repeat(count), NamedTextColor.GOLD)
    }

    fun far(player: Player, target: LivingEntity): Boolean = target.location.distanceSquared(player.location) > 15 * 15

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
        roads.remove(player.uniqueId)
        horizon.remove(player.uniqueId)
        storms.remove(player.uniqueId)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    private companion object {
        const val MAX = 6
    }
}
