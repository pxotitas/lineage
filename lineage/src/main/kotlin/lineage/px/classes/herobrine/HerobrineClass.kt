package lineage.px.classes.herobrine

import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.World
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Herobrine, the secret lineage. Whoever he curses with his gaze is Haunted: only he sees them, they take more from him and the storm finds them.
class HerobrineClass : LineageClass("herobrine") {
    override val icon: Material = Material.ENDER_EYE
    override val requiresUnlock: String = "herobrine"

    private val playing = HashSet<UUID>()
    private val haunted = HashMap<UUID, HashMap<UUID, Int>>()
    private val ambush = HashMap<UUID, Int>()
    private val night = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(WhiteGaze(this), Apparition(this), Punishment(this), Vanish(this), EternalNight(this))

    override fun listeners(): List<Listener> = listOf(HerobrineListener(this))

    fun playing(): List<Player> = playing.mapNotNull(Bukkit::getPlayer).filter { it.isOnline && !it.isDead }

    fun haunt(player: Player, target: LivingEntity, ticks: Int) {
        haunted.getOrPut(player.uniqueId) { HashMap() }[target.uniqueId] = Bukkit.getCurrentTick() + ticks
        target.world.spawnParticle(Particle.SMOKE, target.eyeLocation, 12, 0.3, 0.4, 0.3, 0.02)
    }

    fun isHaunted(player: Player, target: LivingEntity): Boolean = (haunted[player.uniqueId]?.get(target.uniqueId) ?: 0) > Bukkit.getCurrentTick()

    fun hauntedAround(player: Player, radius: Double): List<LivingEntity> =
        player.getNearbyEntities(radius, radius, radius).filterIsInstance<LivingEntity>().filter { isHaunted(player, it) && !it.isDead }

    fun foesAround(player: Player, radius: Double): List<LivingEntity> = lineage.px.classes.common.Friends.foes(player, player.location, radius)

    fun ambushFor(player: Player, ticks: Int) {
        ambush[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    fun nightActive(player: Player): Boolean = (night[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()

    fun startNight(player: Player, ticks: Int) {
        night[player.uniqueId] = Bukkit.getCurrentTick() + ticks
        player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, ticks, 1, true, false, true))
        player.addPotionEffect(PotionEffect(PotionEffectType.STRENGTH, ticks, 0, true, false, true))
    }

    fun unvanish(player: Player) {
        player.removePotionEffect(PotionEffectType.INVISIBILITY)
    }

    override fun damageMultiplier(player: Player, target: LivingEntity): Double {
        var multiplier = 1.0
        if (isHaunted(player, target)) multiplier += passive(player, "haunt-bonus", 0.15)
        if ((ambush[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()) {
            ambush.remove(player.uniqueId)
            multiplier += param(player, "apparition", "ambush-bonus", 0.4)
        }
        return multiplier
    }

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager != player) return
        val target = event.entity as? LivingEntity ?: return
        unvanish(player)
        event.damage *= damageMultiplier(player, target)
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        val world = player.world
        val sun = world.environment == World.Environment.NORMAL && world.isDayTime && !world.hasStorm() && player.location.block.lightFromSky >= 15
        if (sun && !nightActive(player)) event.damage *= 1 + passive(player, "sun-damage", 0.2)
    }

    override fun onTick(player: Player) {
        playing += player.uniqueId
        if (player.ticksLived % 20 == 0 && player.location.block.lightLevel <= passive(player, "dark-light", 7.0)) {
            player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, 60, 0, true, false, false))
        }
        if (player.ticksLived % 10 != 0) return
        val map = haunted[player.uniqueId] ?: return
        val now = Bukkit.getCurrentTick()
        map.entries.removeIf { it.value <= now }
        map.keys.forEach {
            val target = Bukkit.getEntity(it) as? LivingEntity ?: return@forEach
            player.spawnParticle(Particle.END_ROD, target.location.add(0.0, 1.0, 0.0), 5, 0.3, 0.7, 0.3, 0.0)
        }
    }

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
        haunted.remove(player.uniqueId)
        ambush.remove(player.uniqueId)
        night.remove(player.uniqueId)
        unvanish(player)
    }

    override fun onDeselect(player: Player) = onQuit(player)
}
