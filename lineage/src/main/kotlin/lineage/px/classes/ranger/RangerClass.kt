package lineage.px.classes.ranger

import lineage.px.classes.common.Pack
import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Wolf
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.ArrayDeque
import java.util.UUID

// Ranger. Trailblazer: faster in forests and taigas, and sometimes an arrow isn't spent. Heavy chestplates slow her down.
class RangerClass : LineageClass("ranger") {
    override val icon: Material = Material.BOW

    private class Mark(val owner: UUID, val until: Int)

    private val playing = HashSet<UUID>()
    private val marks = HashMap<UUID, Mark>()
    private val fallGrace = HashMap<UUID, Int>()
    private val alphas = HashMap<UUID, Wolf>()
    private val alphaLost = HashMap<UUID, Int>()
    val traps = HashMap<UUID, ArrayDeque<BearTrap.Trap>>()

    override val abilities: List<Ability> = listOf(GrappleArrow(this), BearTrap(this), MarkedShot(this), CallPack(), ArrowRain())

    override fun listeners(): List<Listener> = listOf(RangerListener(this))

    fun playing(player: Player): Boolean = player.uniqueId in playing

    fun mark(player: Player, target: LivingEntity, ticks: Int) {
        marks[target.uniqueId] = Mark(player.uniqueId, Bukkit.getCurrentTick() + ticks)
    }

    private fun marked(player: Player, target: LivingEntity): Boolean {
        val mark = marks[target.uniqueId] ?: return false
        if (mark.until <= Bukkit.getCurrentTick()) {
            marks.remove(target.uniqueId)
            return false
        }
        return mark.owner == player.uniqueId
    }

    fun protectFall(player: Player, ticks: Int) {
        fallGrace[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    override fun damageMultiplier(player: Player, target: LivingEntity): Double =
        if (marked(player, target)) 1 + param(player, "marked_shot", "mark-bonus", 0.15) else 1.0

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        val target = event.entity as? LivingEntity ?: return
        event.damage *= damageMultiplier(player, target)
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        if (event.cause == EntityDamageEvent.DamageCause.FALL && (fallGrace[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()) event.isCancelled = true
    }

    override fun onTick(player: Player) {
        playing += player.uniqueId
        if (player.ticksLived % 20 != 0) return
        val biome = player.location.block.biome.key.key
        if ("forest" in biome || "taiga" in biome) player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, 40, 0, true, false, true))
        if (player.inventory.chestplate?.type in HEAVY) player.addPotionEffect(PotionEffect(PotionEffectType.SLOWNESS, 40, 0, true, false, true))
        keepAlpha(player)
    }

    private fun keepAlpha(player: Player) {
        if (!has(player, "alpha")) {
            alphas.remove(player.uniqueId)?.let(Pack::remove)
            return
        }
        if (alphas[player.uniqueId]?.let { it.isValid && !it.isDead } == true) return
        val now = Bukkit.getCurrentTick()
        val lost = alphaLost.getOrPut(player.uniqueId) { now }
        if (alphas.containsKey(player.uniqueId) && now - lost < (passive(player, "alpha-respawn", 30.0) * 20).toInt()) return
        alphaLost.remove(player.uniqueId)
        alphas[player.uniqueId] = Pack.spawn(context.services.plugin, player, player.location, null,
            param(player, "call_pack", "wolf-damage", 3.0), param(player, "call_pack", "wolf-health", 20.0),
            context.services.messages.text(player, "classes.ranger.alpha"))
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.ranger.shout.kill")
    }

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
        fallGrace.remove(player.uniqueId)
        alphas.remove(player.uniqueId)
        alphaLost.remove(player.uniqueId)
        traps.remove(player.uniqueId)?.forEach { it.close() }
        marks.values.removeIf { it.owner == player.uniqueId }
        Pack.dismiss(player)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    private companion object {
        val HEAVY = setOf(Material.IRON_CHESTPLATE, Material.DIAMOND_CHESTPLATE, Material.NETHERITE_CHESTPLATE)
    }
}
