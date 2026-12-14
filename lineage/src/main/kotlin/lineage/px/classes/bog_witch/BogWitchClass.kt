package lineage.px.classes.bog_witch

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.combat.DamageKind
import lineage.px.core.lineage.LineageClass
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.player.PlayerItemConsumeEvent
import org.bukkit.inventory.meta.PotionMeta
import java.util.UUID

// Bog Witch. Three curses, one per spell. Two different curses on one target make it Cursed: it takes more from her and feeds her.
class BogWitchClass : LineageClass("bog_witch") {
    override val icon: Material = Material.MANGROVE_PROPAGULE

    enum class Curse { ROT, WEAK, TOAD }

    private val playing = HashSet<UUID>()
    private val curses = HashMap<UUID, HashMap<UUID, HashMap<Curse, Int>>>()
    private val weakness = HashMap<UUID, Pair<Int, Double>>()

    override val abilities: List<Ability> = listOf(MudWand(this), VolatileBrew(this), ToadHex(this), Elixir(), SwampCauldron(this))

    override fun listeners(): List<Listener> = listOf(BogWitchListener(this))

    fun playing(player: Player): Boolean = player.uniqueId in playing

    fun curse(player: Player, target: LivingEntity, curse: Curse, ticks: Int, reduction: Double = 0.0) {
        val until = Bukkit.getCurrentTick() + if (curse == Curse.ROT && has(player, "deep_rot")) ticks * 2 else ticks
        curses.getOrPut(player.uniqueId) { HashMap() }.getOrPut(target.uniqueId) { HashMap() }[curse] = until
        if (curse == Curse.WEAK) weakness[target.uniqueId] = until to reduction
        target.world.spawnParticle(Particle.HAPPY_VILLAGER, target.eyeLocation, 6, 0.3, 0.3, 0.3, 0.0)
    }

    fun cursed(player: Player, target: LivingEntity, curse: Curse): Boolean =
        (curses[player.uniqueId]?.get(target.uniqueId)?.get(curse) ?: 0) > Bukkit.getCurrentTick()

    fun count(player: Player, target: LivingEntity): Int = Curse.entries.count { cursed(player, target, it) }

    fun hexed(player: Player, target: LivingEntity): Boolean = count(player, target) >= 2

    fun weakReduction(entity: LivingEntity): Double {
        val entry = weakness[entity.uniqueId] ?: return 0.0
        return if (entry.first > Bukkit.getCurrentTick()) entry.second else 0.0
    }

    fun struck(player: Player, target: LivingEntity) {
        if (hexed(player, target)) player.heal(passive(player, "hex-heal", 1.0))
    }

    override fun damageMultiplier(player: Player, target: LivingEntity): Double =
        if (hexed(player, target)) 1 + passive(player, "hex-bonus", 0.15) else 1.0

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager != player) return
        val target = event.entity as? LivingEntity ?: return
        event.damage *= damageMultiplier(player, target)
        curse(player, target, Curse.ROT, (passive(player, "curse-seconds", 6.0) * 20).toInt())
        struck(player, target)
    }

    override fun onConsume(player: Player, event: PlayerItemConsumeEvent) {
        val meta = event.item.itemMeta as? PotionMeta ?: return
        val effects = meta.customEffects + meta.basePotionType?.potionEffects.orEmpty()
        val bonus = passive(player, "potion-bonus", 0.5)
        context.services.plugin.server.scheduler.runTask(context.services.plugin, Runnable {
            effects.forEach { player.addPotionEffect(it.withDuration((it.duration * (1 + bonus)).toInt())) }
        })
    }

    override fun onTick(player: Player) {
        playing += player.uniqueId
        if (player.ticksLived % 20 != 0) return
        val map = curses[player.uniqueId] ?: return
        val now = Bukkit.getCurrentTick()
        map.values.forEach { it.values.removeIf { until -> until <= now } }
        map.entries.removeIf { it.value.isEmpty() }
        map.forEach { (id, active) ->
            if (Curse.ROT !in active) return@forEach
            val target = Bukkit.getEntity(id) as? LivingEntity ?: return@forEach
            if (target.isDead) return@forEach
            context.services.damage.deal(player, target, passive(player, "rot-damage", 1.0), DamageKind.MAGIC, ignoreInvulnerability = true)
            if (has(player, "deep_rot")) player.heal(0.5)
            target.world.spawnParticle(Particle.SPORE_BLOSSOM_AIR, target.location.add(0.0, 1.0, 0.0), 4, 0.3, 0.5, 0.3, 0.0)
        }
    }

    fun foes(player: Player, center: Location, radius: Double): List<LivingEntity> = Friends.foes(player, center, radius)

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
        curses.remove(player.uniqueId)
    }

    override fun onDeselect(player: Player) = onQuit(player)
}
