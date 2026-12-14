package lineage.px.classes.sculk_warden

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.Particle
import org.bukkit.World
import org.bukkit.attribute.Attribute
import org.bukkit.attribute.AttributeModifier
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Sculk Warden. Child of Sculk: never sets off sensors, Darkness can't touch her, Slowness I in direct sun.
// She listens: enemies who run, fight or use abilities nearby become Heard and take more damage from her.
class SculkWardenClass : LineageClass("sculk_warden") {
    override val icon: Material = Material.ECHO_SHARD

    private val playing = HashSet<UUID>()
    private val heard = HashMap<UUID, HashMap<UUID, Int>>()
    private val awake = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(EchoBlade(this), SonicShriek(this), SculkGrasp(), Echolocate(this), Awakening(this))

    override fun listeners(): List<Listener> = listOf(SculkWardenListener(this))

    fun playing(player: Player): Boolean = player.uniqueId in playing

    fun wardens(): List<Player> = playing.mapNotNull(Bukkit::getPlayer).filter { it.isOnline && !it.isDead }

    fun hear(player: Player, target: LivingEntity, ticks: Int) {
        val map = heard.getOrPut(player.uniqueId) { HashMap() }
        val fresh = (map[target.uniqueId] ?: 0) <= Bukkit.getCurrentTick()
        map[target.uniqueId] = Bukkit.getCurrentTick() + ticks
        if (fresh) target.world.spawnParticle(Particle.SCULK_SOUL, target.eyeLocation, 3, 0.2, 0.2, 0.2, 0.02)
    }

    fun heard(player: Player, target: LivingEntity): Boolean = (heard[player.uniqueId]?.get(target.uniqueId) ?: 0) > Bukkit.getCurrentTick()

    fun awakened(player: Player): Boolean = (awake[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()

    fun awaken(player: Player, ticks: Int) {
        val until = Bukkit.getCurrentTick() + ticks
        awake[player.uniqueId] = until
        modify(player, Attribute.SCALE, SCALE, param(player, "awakening", "scale", 0.3), AttributeModifier.Operation.ADD_SCALAR)
        modify(player, Attribute.ARMOR, ARMOR, param(player, "awakening", "armor", 4.0), AttributeModifier.Operation.ADD_NUMBER)
        modify(player, Attribute.KNOCKBACK_RESISTANCE, ANCHOR, 1.0, AttributeModifier.Operation.ADD_NUMBER)
        player.addPotionEffect(PotionEffect(PotionEffectType.STRENGTH, ticks, 0, true, false, true))
        val plugin = context.services.plugin
        plugin.server.scheduler.runTaskLater(plugin, Runnable { if (awake[player.uniqueId] == until) clearAwake(player) }, ticks.toLong())
    }

    private fun modify(player: Player, attribute: Attribute, key: NamespacedKey, amount: Double, operation: AttributeModifier.Operation) {
        val instance = player.getAttribute(attribute) ?: return
        instance.removeModifier(key)
        instance.addTransientModifier(AttributeModifier(key, amount, operation))
    }

    private fun clearAwake(player: Player) {
        awake.remove(player.uniqueId)
        player.getAttribute(Attribute.SCALE)?.removeModifier(SCALE)
        player.getAttribute(Attribute.ARMOR)?.removeModifier(ARMOR)
        player.getAttribute(Attribute.KNOCKBACK_RESISTANCE)?.removeModifier(ANCHOR)
    }

    override fun damageMultiplier(player: Player, target: LivingEntity): Double =
        if (heard(player, target)) 1 + passive(player, "heard-bonus", 0.2) else 1.0

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager != player) return
        val target = event.entity as? LivingEntity ?: return
        event.damage *= damageMultiplier(player, target)
        if (awakened(player)) target.addPotionEffect(PotionEffect(PotionEffectType.DARKNESS, 60, 0))
    }

    override fun onTick(player: Player) {
        playing += player.uniqueId
        player.removePotionEffect(PotionEffectType.DARKNESS)
        if (player.ticksLived % 5 == 0) {
            val ticks = (passive(player, "heard-seconds", 4.0) * 20).toInt()
            Friends.foes(player, player.location, passive(player, "listen-range", 16.0)).filter { noisy(it) }.forEach { hear(player, it, ticks) }
            if (has(player, "shadow") && player.isSneaking && player.location.block.lightLevel < 5) {
                player.addPotionEffect(PotionEffect(PotionEffectType.INVISIBILITY, 30, 0, true, false, false))
            }
        }
        if (player.ticksLived % 20 != 0) return
        if (player.world.environment == World.Environment.NORMAL && player.world.isDayTime && !player.world.hasStorm() && player.location.block.lightFromSky >= 15) {
            player.addPotionEffect(PotionEffect(PotionEffectType.SLOWNESS, 60, 0, true, false, true))
        }
        if (awakened(player)) player.world.spawnParticle(Particle.SCULK_SOUL, player.location.add(0.0, 1.2, 0.0), 6, 0.4, 0.8, 0.4, 0.02)
    }

    private fun noisy(entity: LivingEntity): Boolean =
        if (entity is Player) entity.isSprinting else entity.velocity.lengthSquared() > 0.02

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.sculk_warden.shout.kill")
    }

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
        heard.remove(player.uniqueId)
        clearAwake(player)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    private companion object {
        val SCALE = NamespacedKey("lineage", "awakening_scale")
        val ARMOR = NamespacedKey("lineage", "awakening_armor")
        val ANCHOR = NamespacedKey("lineage", "awakening_anchor")
    }
}
