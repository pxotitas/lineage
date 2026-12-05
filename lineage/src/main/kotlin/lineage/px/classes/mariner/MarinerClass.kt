package lineage.px.classes.mariner

import lineage.px.classes.common.Charges
import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.World
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Mariner. Child of the Tide: Water Breathing and Dolphin's Grace in water, thrown tridents come back faster,
// the trident hits hard. Weakness I in dry biomes and the Nether.
class MarinerClass : LineageClass("mariner") {
    override val icon: Material = Material.TRIDENT

    private val playing = HashSet<UUID>()
    private val grace = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(Harpoon(this), Whirlpool(), TidalWave(), RiptideSurge(this), Tsunami())

    override fun listeners(): List<Listener> = listOf(MarinerListener(this))

    fun playing(player: Player): Boolean = player.uniqueId in playing

    fun loyalty(player: Player): Int = passive(player, "loyalty-bonus", 2.0).toInt()

    fun fallGrace(player: Player, ticks: Int) {
        grace[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager == player && player.inventory.itemInMainHand.type == Material.TRIDENT) event.damage += passive(player, "trident-damage", 2.0)
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        if (event.cause == EntityDamageEvent.DamageCause.FALL && (grace[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()) event.isCancelled = true
    }

    override fun onTick(player: Player) {
        playing += player.uniqueId
        if (player.ticksLived % 20 != 0) return
        if (player.isInWater) {
            player.addPotionEffect(PotionEffect(PotionEffectType.WATER_BREATHING, 40, 0, true, false, true))
            player.addPotionEffect(PotionEffect(PotionEffectType.DOLPHINS_GRACE, 40, 0, true, false, true))
        }
        val biome = player.location.block.biome.key.key
        if (player.world.environment == World.Environment.NETHER || DRY.any { biome.contains(it) }) {
            player.addPotionEffect(PotionEffect(PotionEffectType.WEAKNESS, 40, 0, true, false, true))
        }
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.mariner.shout.kill")
    }

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
        grace.remove(player.uniqueId)
        Charges.reset(player)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    private companion object {
        val DRY = listOf("desert", "savanna", "badlands")
    }
}
