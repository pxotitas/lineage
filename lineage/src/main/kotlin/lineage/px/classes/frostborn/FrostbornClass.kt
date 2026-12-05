package lineage.px.classes.frostborn

import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import lineage.px.core.status.StatusType
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Frostborn. Cold Blood: can't freeze, Resistance I in cold biomes, axe hits stack Chill. Three Chill freezes the target.
// Fire and lava burn her 50% more.
class FrostbornClass : LineageClass("frostborn") {
    override val icon: Material = Material.PACKED_ICE

    private class Chill(var stacks: Int, var until: Int)

    private val chill = HashMap<UUID, Chill>()
    private val frozen = HashMap<UUID, Int>()
    private val winter = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(FrostCleave(this), GlacialPrison(this), FrostNova(this), IceWall(this), EternalWinter(this))

    fun chill(player: Player, target: LivingEntity, amount: Int = 1) {
        if (target == player) return
        val now = Bukkit.getCurrentTick()
        val state = chill[target.uniqueId]?.takeIf { it.until > now } ?: Chill(0, 0)
        state.stacks += amount
        state.until = now + (passive(player, "chill-seconds", 4.0) * 20).toInt()
        chill[target.uniqueId] = state
        target.world.spawnParticle(Particle.SNOWFLAKE, target.location.add(0.0, 1.0, 0.0), 4 * state.stacks, 0.3, 0.5, 0.3, 0.0)
        if (state.stacks >= passive(player, "chill-stacks", 3.0).toInt()) freeze(player, target)
    }

    private fun freeze(player: Player, target: LivingEntity) {
        chill.remove(target.uniqueId)
        val ticks = (passive(player, "freeze-seconds", 1.0) * 20).toInt()
        context.services.status.apply(target, StatusType.ROOT, ticks, player)
        frozen[target.uniqueId] = Bukkit.getCurrentTick() + ticks
        target.freezeTicks = target.maxFreezeTicks - 1
        target.world.playSound(target.location, Sound.BLOCK_GLASS_PLACE, 1f, 0.6f)
        if (has(player, "ice_heart")) player.addPotionEffect(PotionEffect(PotionEffectType.ABSORPTION, 200, 0, true, false, true))
    }

    fun winter(player: Player, ticks: Int) {
        winter[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager != player) return
        val target = event.entity as? LivingEntity ?: return
        if (!player.inventory.itemInMainHand.type.name.endsWith("_AXE")) return
        val now = Bukkit.getCurrentTick()
        if ((winter[player.uniqueId] ?: 0) > now && (frozen[target.uniqueId] ?: 0) > now) {
            event.damage *= 1 + param(player, "eternal_winter", "shatter", 0.5)
            frozen.remove(target.uniqueId)
            context.services.status.clear(target, StatusType.ROOT)
            target.world.spawnParticle(Particle.BLOCK, target.location.add(0.0, 1.0, 0.0), 30, 0.4, 0.6, 0.4, 0.0, Material.ICE.createBlockData())
            target.world.playSound(target.location, Sound.BLOCK_GLASS_BREAK, 1.2f, 0.8f)
            return
        }
        event.damage += passive(player, "axe-damage", 1.0)
        chill(player, target)
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        when (event.cause) {
            EntityDamageEvent.DamageCause.FREEZE -> event.isCancelled = true
            EntityDamageEvent.DamageCause.FIRE, EntityDamageEvent.DamageCause.FIRE_TICK, EntityDamageEvent.DamageCause.LAVA,
            EntityDamageEvent.DamageCause.HOT_FLOOR -> event.damage *= 1 + passive(player, "fire-weakness", 0.5)
            else -> {}
        }
    }

    override fun onTick(player: Player) {
        if (player.freezeTicks > 0 && player.isInPowderedSnow) player.freezeTicks = 0
        if (player.ticksLived % 40 == 0 && player.location.block.temperature <= 0.15) {
            player.addPotionEffect(PotionEffect(PotionEffectType.RESISTANCE, 60, 0, true, false, true))
        }
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.frostborn.shout.kill")
    }

    override fun onQuit(player: Player) {
        winter.remove(player.uniqueId)
    }

    override fun onDeselect(player: Player) = onQuit(player)
}
