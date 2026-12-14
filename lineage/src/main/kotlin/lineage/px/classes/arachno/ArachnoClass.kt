package lineage.px.classes.arachno

import lineage.px.classes.common.Friends
import lineage.px.classes.common.MinionListener
import lineage.px.classes.common.Minions
import lineage.px.core.ability.Ability
import lineage.px.core.combat.DamageKind
import lineage.px.core.lineage.LineageClass
import lineage.px.core.status.StatusType
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.enchantments.Enchantment
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Spider
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Arachno. Her bites and webs stack Venom; at five stacks the target is paralysed. She climbs walls and spiders are kin.
class ArachnoClass : LineageClass("arachno") {
    override val icon: Material = Material.SPIDER_EYE

    private class Venom(var stacks: Int, var until: Int)

    private val playing = HashSet<UUID>()
    private val venom = HashMap<UUID, HashMap<UUID, Venom>>()
    private val leaping = HashMap<UUID, Int>()
    private val brood = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(Bite(this), WebShot(this), WebField(), Pounce(this), Brood(this))

    override fun listeners(): List<Listener> = listOf(ArachnoListener(this), MinionListener)

    fun playing(player: Player): Boolean = player.uniqueId in playing

    fun stacks(player: Player, target: LivingEntity): Int {
        val entry = venom[player.uniqueId]?.get(target.uniqueId) ?: return 0
        return if (entry.until > Bukkit.getCurrentTick()) entry.stacks else 0
    }

    fun envenom(player: Player, target: LivingEntity, amount: Int) {
        val map = venom.getOrPut(player.uniqueId) { HashMap() }
        val entry = map.getOrPut(target.uniqueId) { Venom(0, 0) }
        if (entry.until <= Bukkit.getCurrentTick()) entry.stacks = 0
        entry.stacks += amount
        entry.until = Bukkit.getCurrentTick() + (passive(player, "venom-seconds", 6.0) * 20).toInt()
        target.world.spawnParticle(Particle.ITEM_SLIME, target.eyeLocation, 6, 0.2, 0.2, 0.2, 0.02)
        if (entry.stacks >= passive(player, "venom-max", 5.0).toInt()) {
            map.remove(target.uniqueId)
            context.services.status.apply(target, StatusType.STUN, (passive(player, "paralysis-seconds", 1.0) * 20).toInt(), player)
            target.world.playSound(target.location, Sound.ENTITY_SPIDER_HURT, 1f, 0.6f)
            target.world.spawnParticle(Particle.ITEM_SLIME, target.location.add(0.0, 1.0, 0.0), 25, 0.4, 0.6, 0.4, 0.05)
        }
    }

    fun rally(player: Player, target: LivingEntity) {
        Minions.command(player, target)
        if (!has(player, "spider_queen")) return
        val range = param(player, "brood", "queen-range", 12.0)
        target.world.getNearbyEntities(player.location, range, range, range).filterIsInstance<Spider>().filter { Minions.masterOf(it) == null }.forEach { it.target = target }
    }

    fun broodActive(player: Player): Boolean = (brood[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()

    fun startBrood(player: Player, ticks: Int) {
        brood[player.uniqueId] = Bukkit.getCurrentTick() + ticks
        player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, ticks, 0, true, false, true))
    }

    fun leap(player: Player, ticks: Int) {
        leaping[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    fun leaping(player: Player): Boolean = (leaping[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()

    fun endLeap(player: Player) {
        leaping.remove(player.uniqueId)
    }

    override fun damageMultiplier(player: Player, target: LivingEntity): Double =
        if (has(player, "necrotic_bite") && stacks(player, target) > 0) 1 + param(player, "bite", "necrotic-bonus", 0.3) else 1.0

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager != player) return
        val target = event.entity as? LivingEntity ?: return
        var damage = event.damage * damageMultiplier(player, target)
        if (player.inventory.itemInMainHand.type.name.endsWith("_SWORD")) damage += passive(player, "fang-bonus", 1.5)
        event.damage = damage
        envenom(player, target, if (broodActive(player)) 2 else 1)
        rally(player, target)
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        if (event.cause == EntityDamageEvent.DamageCause.FALL && leaping(player)) event.isCancelled = true
        if (event !is EntityDamageByEntityEvent) return
        val weapon = (event.damager as? LivingEntity)?.equipment?.itemInMainHand ?: return
        val level = weapon.getEnchantmentLevel(Enchantment.BANE_OF_ARTHROPODS)
        if (level > 0) event.damage += level * 2.5
    }

    override fun onTick(player: Player) {
        playing += player.uniqueId
        player.removePotionEffect(PotionEffectType.POISON)
        climb(player)
        if (player.ticksLived % 20 != 0) return
        val map = venom[player.uniqueId] ?: return
        val now = Bukkit.getCurrentTick()
        map.entries.removeIf { it.value.until <= now }
        map.forEach { (id, entry) ->
            val target = Bukkit.getEntity(id) as? LivingEntity ?: return@forEach
            if (target.isDead) return@forEach
            context.services.damage.deal(player, target, entry.stacks * passive(player, "venom-damage", 1.0), DamageKind.MAGIC, ignoreInvulnerability = true)
            target.world.spawnParticle(Particle.ITEM_SLIME, target.location.add(0.0, 1.0, 0.0), 2 + entry.stacks, 0.3, 0.5, 0.3, 0.02)
        }
    }

    private fun climb(player: Player) {
        if (player.isOnGround || player.isFlying || player.isInWater) return
        val dir = player.location.direction.setY(0)
        if (dir.lengthSquared() < 1.0E-4) return
        val ahead = player.location.add(dir.normalize().multiply(0.6))
        val wall = ahead.block.type.isSolid || ahead.clone().add(0.0, 1.0, 0.0).block.type.isSolid
        if (!wall) return
        val velocity = player.velocity
        if (player.isSneaking) player.velocity = velocity.setY(0.0)
        else if (player.currentInput.isForward) player.velocity = velocity.setY(passive(player, "climb-speed", 0.22))
    }

    override fun hud(player: Player): Component? {
        val target = Friends.foes(player, player.location, 24.0).maxByOrNull { stacks(player, it) } ?: return null
        val count = stacks(player, target)
        if (count == 0) return null
        return Component.text("☣ ".repeat(count), NamedTextColor.GREEN)
    }

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
        venom.remove(player.uniqueId)
        leaping.remove(player.uniqueId)
        brood.remove(player.uniqueId)
        Minions.dismiss(player)
    }

    override fun onDeselect(player: Player) = onQuit(player)
}
