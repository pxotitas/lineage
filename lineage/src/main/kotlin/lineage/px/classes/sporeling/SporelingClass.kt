package lineage.px.classes.sporeling

import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID
import kotlin.random.Random

// Sporeling. Living Mycelium: Regeneration on mycelium, no hostile mobs spawn within 16 blocks, poison hurts half,
// satchel hits may poison and right-clicking it gives a meal once a minute. She gets hungry 15% faster.
class SporelingClass : LineageClass("sporeling") {
    override val icon: Material = Material.RED_MUSHROOM

    private val playing = HashSet<UUID>()
    private val grace = HashMap<UUID, Int>()
    private val meal = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(Puffball(this), SporeCloud(), MyceliumPatch(), ShroomLaunch(this), FairyRing(this))

    override fun listeners(): List<Listener> = listOf(SporelingListener(this))

    fun playing(player: Player): Boolean = player.uniqueId in playing

    fun players(): List<Player> = playing.mapNotNull(Bukkit::getPlayer)

    fun hunger(player: Player): Double = 1 + passive(player, "hunger", 0.15)

    fun fallGrace(player: Player, ticks: Int) {
        grace[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    // Spore damage. With Parasitic Spores she heals part of it.
    fun spore(player: Player, target: LivingEntity, amount: Double) {
        if (!context.services.damage.deal(player, target, amount)) return
        if (has(player, "parasitic_spores")) player.heal(amount * passive(player, "parasite", 0.3))
    }

    fun eat(player: Player): Boolean {
        val now = Bukkit.getCurrentTick()
        if ((meal[player.uniqueId] ?: 0) > now) return false
        meal[player.uniqueId] = now + (passive(player, "meal-cooldown", 60.0) * 20).toInt()
        player.foodLevel = (player.foodLevel + passive(player, "meal-food", 6.0).toInt()).coerceAtMost(20)
        player.saturation = (player.saturation + 4f).coerceAtMost(player.foodLevel.toFloat())
        return true
    }

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager != player || player.inventory.itemInMainHand.type != SATCHEL) return
        val target = event.entity as? LivingEntity ?: return
        event.damage += passive(player, "staff-damage", 3.0)
        if (Random.nextDouble() < passive(player, "poison-chance", 0.3)) {
            target.addPotionEffect(PotionEffect(PotionEffectType.POISON, 60, 0, false, true, true))
        }
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        when (event.cause) {
            EntityDamageEvent.DamageCause.POISON -> event.damage *= passive(player, "poison-taken", 0.5)
            EntityDamageEvent.DamageCause.FALL -> if ((grace[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()) event.isCancelled = true
            else -> {}
        }
    }

    override fun onTick(player: Player) {
        playing += player.uniqueId
        if (player.ticksLived % 40 == 0 && player.location.clone().subtract(0.0, 0.1, 0.0).block.type == Material.MYCELIUM) {
            player.addPotionEffect(PotionEffect(PotionEffectType.REGENERATION, 60, 0, true, false, true))
        }
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.sporeling.shout.kill")
    }

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
        grace.remove(player.uniqueId)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    companion object {
        val SATCHEL = Material.BUNDLE
    }
}
