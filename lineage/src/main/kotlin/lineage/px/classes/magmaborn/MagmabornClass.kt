package lineage.px.classes.magmaborn

import lineage.px.classes.common.Friends
import lineage.px.classes.common.MinionListener
import lineage.px.classes.common.Minions
import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.Particle
import org.bukkit.World
import org.bukkit.attribute.Attribute
import org.bukkit.attribute.AttributeModifier
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Projectile
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Magmaborn. Magma Blood: fire and lava don't hurt, Strength I in the Nether, magma cream hits like stone.
// Abilities leave Magma Pools (particles only): enemies on them burn, she gets Speed I on them.
// Water slows her (Slowness II) and drains her air faster.
class MagmabornClass : LineageClass("magmaborn") {
    override val icon: Material = Material.MAGMA_CREAM

    private class Pool(val center: Location, val radius: Double, val until: Int)

    private val pools = HashMap<UUID, MutableList<Pool>>()
    private val shell = HashMap<UUID, Int>()
    private val heart = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(MagmaSpit(this), Eruption(this), MagmaShell(this), Bounce(this), VolcanoHeart(this))

    override fun listeners(): List<Listener> = listOf(MinionListener)

    fun pool(player: Player, at: Location, radius: Double, ticks: Int) {
        pools.getOrPut(player.uniqueId) { mutableListOf() } += Pool(at.clone(), radius, Bukkit.getCurrentTick() + ticks)
    }

    fun harden(player: Player, ticks: Int) {
        shell[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    fun erupting(player: Player): Boolean = (heart[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()

    fun grow(player: Player, ticks: Int) {
        heart[player.uniqueId] = Bukkit.getCurrentTick() + ticks
        modify(player, Attribute.SCALE, SCALE, param(player, "volcano_heart", "scale", 0.5), AttributeModifier.Operation.ADD_SCALAR)
        modify(player, Attribute.MAX_HEALTH, HEALTH, param(player, "volcano_heart", "health", 6.0), AttributeModifier.Operation.ADD_NUMBER)
        player.heal(param(player, "volcano_heart", "health", 6.0))
    }

    private fun modify(player: Player, attribute: Attribute, key: NamespacedKey, amount: Double, operation: AttributeModifier.Operation) {
        val instance = player.getAttribute(attribute) ?: return
        instance.removeModifier(key)
        instance.addTransientModifier(AttributeModifier(key, amount, operation))
    }

    private fun shrink(player: Player) {
        player.getAttribute(Attribute.SCALE)?.removeModifier(SCALE)
        player.getAttribute(Attribute.MAX_HEALTH)?.removeModifier(HEALTH)
        val max = player.getAttribute(Attribute.MAX_HEALTH)?.value ?: 20.0
        if (player.health > max) player.health = max
    }

    fun cubs(player: Player, at: Location) {
        repeat(param(player, "bounce", "cubs", 2.0).toInt()) {
            Minions.spawn(context.services.plugin, player, at.clone().add(it - 0.5, 0.2, 0.0), org.bukkit.entity.MagmaCube::class.java,
                (param(player, "bounce", "cub-seconds", 8.0) * 20).toInt()) { cube -> cube.size = 1 }
        }
    }

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager != player || player.inventory.itemInMainHand.type != Material.MAGMA_CREAM) return
        event.damage += passive(player, "cream-damage", 4.0)
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        when (event.cause) {
            EntityDamageEvent.DamageCause.FIRE, EntityDamageEvent.DamageCause.FIRE_TICK, EntityDamageEvent.DamageCause.LAVA,
            EntityDamageEvent.DamageCause.HOT_FLOOR, EntityDamageEvent.DamageCause.CAMPFIRE -> {
                event.isCancelled = true
                player.fireTicks = 0
                return
            }
            else -> {}
        }
        if ((shell[player.uniqueId] ?: 0) <= Bukkit.getCurrentTick()) return
        val hit = event as? EntityDamageByEntityEvent ?: return
        val melee = hit.damager !is Projectile
        val attacker = (hit.damager as? Projectile)?.shooter as? LivingEntity ?: hit.damager as? LivingEntity ?: return
        if (attacker == player) return
        attacker.fireTicks = maxOf(attacker.fireTicks, (param(player, "magma_shell", "burn", 3.0) * 20).toInt())
        if (melee && has(player, "living_basalt")) {
            context.services.damage.deal(player, attacker, event.damage * param(player, "magma_shell", "reflect", 0.3))
        }
    }

    override fun onTick(player: Player) {
        val now = Bukkit.getCurrentTick()
        if (!erupting(player) && heart.remove(player.uniqueId) != null) shrink(player)
        val list = pools[player.uniqueId]
        if (list != null) {
            list.removeIf { it.until <= now }
            if (player.ticksLived % 4 == 0) list.forEach { draw(it) }
            if (player.ticksLived % 10 == 0) list.forEach { pool ->
                Friends.foes(player, pool.center, pool.radius).filter { it.location.y - pool.center.y < 1.5 }
                    .forEach { it.fireTicks = maxOf(it.fireTicks, (passive(player, "pool-burn", 3.0) * 20).toInt()) }
            }
            if (list.any { it.center.world == player.world && it.center.distanceSquared(player.location) <= it.radius * it.radius }) {
                player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, 10, 0, true, false, true))
            }
        }
        if (player.ticksLived % 20 != 0) return
        player.addPotionEffect(PotionEffect(PotionEffectType.FIRE_RESISTANCE, 60, 0, true, false, false))
        if (player.world.environment == World.Environment.NETHER) player.addPotionEffect(PotionEffect(PotionEffectType.STRENGTH, 60, 0, true, false, true))
        if (player.isInWater) {
            player.addPotionEffect(PotionEffect(PotionEffectType.SLOWNESS, 30, 1, true, false, true))
            if (player.isUnderWater) player.remainingAir = (player.remainingAir - passive(player, "air-loss", 10.0).toInt()).coerceAtLeast(-19)
            player.world.spawnParticle(Particle.CLOUD, player.location.add(0.0, 1.0, 0.0), 4, 0.3, 0.4, 0.3, 0.02)
        }
    }

    private fun draw(pool: Pool) {
        val world = pool.center.world
        world.spawnParticle(Particle.LAVA, pool.center, 1, pool.radius / 2, 0.05, pool.radius / 2, 0.0)
        world.spawnParticle(Particle.DUST, pool.center.clone().add(0.0, 0.1, 0.0), (pool.radius * 5).toInt(), pool.radius / 2, 0.02, pool.radius / 2, 0.0,
            Particle.DustOptions(org.bukkit.Color.fromRGB(255, 90, 20), 1.4f))
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.magmaborn.shout.kill")
    }

    override fun onQuit(player: Player) {
        pools.remove(player.uniqueId)
        shell.remove(player.uniqueId)
        heart.remove(player.uniqueId)
        shrink(player)
        Minions.dismiss(player)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    private companion object {
        val SCALE = NamespacedKey("lineage", "volcano_scale")
        val HEALTH = NamespacedKey("lineage", "volcano_health")
    }
}
