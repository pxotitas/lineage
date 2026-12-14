package lineage.px.classes.deepdelver

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import lineage.px.core.status.StatusType
import lineage.px.core.vfx.Shapes
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.World
import org.bukkit.attribute.Attribute
import org.bukkit.attribute.AttributeModifier
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Deepdelver. Child of Stone: Night Vision and Haste I underground, +15% damage there, Weakness I in direct sun.
// Pick hits leave Cracks on the target (max 3); Tremor spends them for extra damage and a longer stun.
class DeepdelverClass : LineageClass("deepdelver") {
    override val icon: Material = Material.IRON_PICKAXE

    private class Cracks(var count: Int, var until: Int)

    private val cracks = HashMap<UUID, HashMap<UUID, Cracks>>()
    private val echoed = HashMap<UUID, HashMap<UUID, Int>>()
    private val heart = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(PickStrike(this), Tremor(this), CaveIn(this), SeismicSense(this), MountainHeart(this))

    fun cracks(player: Player, target: LivingEntity): Int {
        val state = cracks[player.uniqueId]?.get(target.uniqueId) ?: return 0
        return if (state.until > Bukkit.getCurrentTick()) state.count else 0
    }

    fun crack(player: Player, target: LivingEntity, amount: Int) {
        if (amount <= 0 || target.isDead) return
        val max = passive(player, "max-cracks", 3.0).toInt()
        val until = Bukkit.getCurrentTick() + (passive(player, "crack-seconds", 6.0) * 20).toInt()
        cracks.getOrPut(player.uniqueId) { HashMap() }[target.uniqueId] = Cracks((cracks(player, target) + amount).coerceAtMost(max), until)
        target.world.spawnParticle(Particle.BLOCK, target.location.add(0.0, 1.0, 0.0), 6, 0.25, 0.4, 0.25, Material.DEEPSLATE.createBlockData())
    }

    fun consume(player: Player, target: LivingEntity): Int {
        val count = cracks(player, target)
        cracks[player.uniqueId]?.remove(target.uniqueId)
        return count
    }

    fun echo(player: Player, target: LivingEntity, ticks: Int) {
        echoed.getOrPut(player.uniqueId) { HashMap() }[target.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    fun hearted(player: Player): Boolean = (heart[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()

    fun underground(player: Player): Boolean =
        player.world.environment == World.Environment.NORMAL && player.eyeLocation.block.lightFromSky < 4

    private fun sunlit(player: Player): Boolean =
        player.world.environment == World.Environment.NORMAL && player.world.isDayTime && !player.world.hasStorm() && player.location.block.lightFromSky >= 15

    fun quake(player: Player, center: Location, radius: Double, scale: Double) {
        val services = context.services
        val maxCracks = passive(player, "max-cracks", 3.0).toInt()
        Friends.foes(player, center, radius).forEach { target ->
            val spent = consume(player, target)
            val damage = (param(player, "tremor", "damage", 5.0) + spent * param(player, "tremor", "crack-damage", 2.0)) * scale
            val full = spent >= maxCracks
            val stun = if (full) param(player, "tremor", "full-stun", 1.2) else param(player, "tremor", "stun", 0.5)
            services.damage.deal(player, target, damage)
            services.status.apply(target, StatusType.STUN, (stun * 20).toInt(), player)
            target.velocity = target.velocity.setY(param(player, "tremor", "lift", 0.6))
            if (full && has(player, "shatter")) shatter(player, target)
        }
        services.vfx.particles.animate(6) { progress ->
            Shapes.ring(center.clone().add(0.0, 0.3, 0.0), radius * progress, 32).forEach {
                it.world.spawnParticle(Particle.BLOCK, it, 2, 0.1, 0.05, 0.1, Material.STONE.createBlockData())
            }
        }
        center.world.playSound(center, Sound.ENTITY_IRON_GOLEM_DAMAGE, 1.2f, 0.5f)
        center.world.playSound(center, Sound.BLOCK_DEEPSLATE_BREAK, 1.2f, 0.6f)
    }

    private fun shatter(player: Player, target: LivingEntity) {
        val radius = param(player, "tremor", "shard-radius", 3.0)
        Friends.foes(player, target.location, radius).filter { it != target }.forEach {
            context.services.damage.deal(player, it, param(player, "tremor", "shard-damage", 3.0))
        }
        target.world.spawnParticle(Particle.BLOCK, target.location.add(0.0, 1.0, 0.0), 30, radius / 2, 0.5, radius / 2, Material.DEEPSLATE.createBlockData())
    }

    fun fault(player: Player, from: Location, direction: org.bukkit.util.Vector) {
        val length = param(player, "tremor", "fault-length", 8.0).toInt()
        val hit = HashSet<UUID>()
        for (i in 1..length) {
            val point = from.clone().add(direction.clone().multiply(i.toDouble()))
            point.world.spawnParticle(Particle.BLOCK, point.clone().add(0.0, 0.2, 0.0), 8, 0.3, 0.05, 0.3, Material.DEEPSLATE.createBlockData())
            Friends.foes(player, point, 1.3).filter { hit.add(it.uniqueId) }.forEach {
                context.services.damage.deal(player, it, param(player, "tremor", "fault-damage", 4.0))
                crack(player, it, 1)
            }
        }
    }

    fun start(player: Player, ticks: Int) {
        val until = Bukkit.getCurrentTick() + ticks
        heart[player.uniqueId] = until
        val knockback = player.getAttribute(Attribute.KNOCKBACK_RESISTANCE)
        knockback?.removeModifier(ANCHOR)
        knockback?.addTransientModifier(AttributeModifier(ANCHOR, 1.0, AttributeModifier.Operation.ADD_NUMBER))
        player.addPotionEffect(PotionEffect(PotionEffectType.RESISTANCE, ticks, 0, true, false, true))
        val plugin = context.services.plugin
        plugin.server.scheduler.runTaskLater(plugin, Runnable {
            if (heart[player.uniqueId] != until) return@Runnable
            clearHeart(player)
            if (!player.isOnline || player.isDead) return@Runnable
            quake(player, player.location, param(player, "mountain_heart", "radius", 6.0), param(player, "mountain_heart", "quake-scale", 1.0))
        }, ticks.toLong())
    }

    private fun clearHeart(player: Player) {
        heart.remove(player.uniqueId)
        player.getAttribute(Attribute.KNOCKBACK_RESISTANCE)?.removeModifier(ANCHOR)
    }

    override fun damageMultiplier(player: Player, target: LivingEntity): Double {
        var multiplier = 1.0
        if (underground(player)) multiplier += passive(player, "underground-bonus", 0.15)
        if ((echoed[player.uniqueId]?.get(target.uniqueId) ?: 0) > Bukkit.getCurrentTick()) multiplier += param(player, "seismic_sense", "echo-bonus", 0.1)
        return multiplier
    }

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager != player) return
        val target = event.entity as? LivingEntity ?: return
        var damage = event.damage * damageMultiplier(player, target)
        if (player.inventory.itemInMainHand.type.name.endsWith("_PICKAXE")) {
            damage += passive(player, "pick-damage", 2.0)
            crack(player, target, passive(player, "crack-hit", 1.0).toInt())
            if (hearted(player)) {
                Friends.foes(player, target.location, 2.0).forEach { crack(player, it, 1) }
                target.world.spawnParticle(Particle.BLOCK, target.location, 15, 1.0, 0.1, 1.0, Material.STONE.createBlockData())
            }
        }
        event.damage = damage
    }

    override fun onTick(player: Player) {
        if (player.ticksLived % 20 != 0) return
        if (underground(player)) {
            player.addPotionEffect(PotionEffect(PotionEffectType.NIGHT_VISION, 260, 0, true, false, false))
            player.addPotionEffect(PotionEffect(PotionEffectType.HASTE, 60, 0, true, false, true))
        } else if (sunlit(player)) {
            player.addPotionEffect(PotionEffect(PotionEffectType.WEAKNESS, 60, 0, true, false, true))
        }
        if (hearted(player)) player.world.spawnParticle(Particle.BLOCK, player.location.add(0.0, 1.0, 0.0), 12, 0.4, 0.8, 0.4, Material.DEEPSLATE.createBlockData())
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.deepdelver.shout.kill")
    }

    override fun onQuit(player: Player) {
        cracks.remove(player.uniqueId)
        echoed.remove(player.uniqueId)
        clearHeart(player)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    private companion object {
        val ANCHOR = NamespacedKey("lineage", "mountain_heart")
    }
}
