package lineage.px.classes.warped_seer

import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.entity.EnderPearl
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID
import kotlin.random.Random

// Warped Seer. End Blood: endermen stay calm, ender pearls don't hurt, the warped fungus staff hits hard and may blind.
// Water and rain burn her like an enderman.
class WarpedSeerClass : LineageClass("warped_seer") {
    override val icon: Material = Material.WARPED_FUNGUS_ON_A_STICK

    class Echo(val at: Location, val until: Int)

    private val playing = HashSet<UUID>()
    private val echoes = HashMap<UUID, Echo>()
    private val treachery = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(WarpedRay(), Stare(this), Swap(this), Blink(this), EndRift())

    override fun listeners(): List<Listener> = listOf(WarpedSeerListener(this))

    fun playing(player: Player): Boolean = player.uniqueId in playing

    fun echo(player: Player): Echo? = echoes[player.uniqueId]?.takeIf { it.until > Bukkit.getCurrentTick() && it.at.world == player.world }

    fun leaveEcho(player: Player, at: Location, ticks: Int) {
        echoes[player.uniqueId] = Echo(at.clone(), Bukkit.getCurrentTick() + ticks)
    }

    fun clearEcho(player: Player) {
        echoes.remove(player.uniqueId)
    }

    fun betray(player: Player, ticks: Int) {
        treachery[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager != player) return
        val target = event.entity as? LivingEntity ?: return
        if ((treachery.remove(player.uniqueId) ?: 0) > Bukkit.getCurrentTick()) {
            event.damage *= 1 + param(player, "swap", "betray-bonus", 0.3)
            target.world.spawnParticle(Particle.REVERSE_PORTAL, target.location.add(0.0, 1.0, 0.0), 20, 0.3, 0.5, 0.3, 0.05)
        }
        if (player.inventory.itemInMainHand.type != Material.WARPED_FUNGUS_ON_A_STICK) return
        event.damage += passive(player, "staff-damage", 3.0)
        if (Random.nextDouble() < passive(player, "blind-chance", 0.2)) {
            target.addPotionEffect(PotionEffect(PotionEffectType.BLINDNESS, (passive(player, "blind-seconds", 1.0) * 20).toInt(), 0))
        }
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        if (event is EntityDamageByEntityEvent && event.damager is EnderPearl) event.isCancelled = true
    }

    override fun onTick(player: Player) {
        playing += player.uniqueId
        echo(player)?.let { if (player.ticksLived % 4 == 0) it.at.world.spawnParticle(Particle.PORTAL, it.at.clone().add(0.0, 1.0, 0.0), 8, 0.2, 0.6, 0.2, 0.2) }
        if (player.ticksLived % 20 == 0 && player.isInWaterOrRain) {
            player.damage(passive(player, "water-damage", 1.0))
            player.world.spawnParticle(Particle.PORTAL, player.location.add(0.0, 1.0, 0.0), 10, 0.3, 0.5, 0.3, 0.3)
        }
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.warped_seer.shout.kill")
    }

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
        echoes.remove(player.uniqueId)
        treachery.remove(player.uniqueId)
        lineage.px.classes.common.Charges.reset(player)
    }

    override fun onDeselect(player: Player) = onQuit(player)
}
