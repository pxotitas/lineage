package lineage.px.classes.jungle_shaman

import lineage.px.classes.common.Charges
import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.Tag
import org.bukkit.entity.AbstractArrow
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Monster
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Jungle Shaman. Child of the Jungle: crossbow bolts poison, Jump Boost in jungles, no fall damage on leaves,
// and a parrot on her shoulder squawks when an enemy comes within 10 blocks. Explosions hurt her 50% more.
class JungleShamanClass : LineageClass("jungle_shaman") {
    override val icon: Material = Material.JUNGLE_SAPLING

    private val playing = HashSet<UUID>()
    private val grace = HashMap<UUID, Int>()
    private val jaguar = HashMap<UUID, Int>()
    private val warned = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(PoisonDart(this), SpiritTotem(), JungleMist(), VineSwing(this), JaguarSpirit(this))

    override fun listeners(): List<Listener> = listOf(JungleShamanListener(this))

    fun playing(player: Player): Boolean = player.uniqueId in playing

    fun fallGrace(player: Player, ticks: Int) {
        grace[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    fun prowl(player: Player, ticks: Int) {
        jaguar[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    fun prowling(player: Player): Boolean = (jaguar[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        val target = event.entity as? LivingEntity ?: return
        val arrow = event.damager as? AbstractArrow ?: return
        if (arrow.weapon?.type != Material.CROSSBOW) return
        target.addPotionEffect(PotionEffect(PotionEffectType.POISON, (passive(player, "bolt-poison", 3.0) * 20).toInt(), 0, false, true, true))
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        when (event.cause) {
            EntityDamageEvent.DamageCause.FALL -> {
                val below = player.location.clone().subtract(0.0, 0.2, 0.0).block.type
                if (Tag.LEAVES.isTagged(below) || (grace[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()) event.isCancelled = true
            }
            EntityDamageEvent.DamageCause.BLOCK_EXPLOSION, EntityDamageEvent.DamageCause.ENTITY_EXPLOSION ->
                event.damage *= 1 + passive(player, "explosion-weakness", 0.5)
            else -> {}
        }
    }

    override fun onTick(player: Player) {
        playing += player.uniqueId
        if (player.ticksLived % 20 != 0) return
        if (player.location.block.biome.key.key.contains("jungle")) player.addPotionEffect(PotionEffect(PotionEffectType.JUMP_BOOST, 40, 0, true, false, true))
        Parrot.keep(player)
        watch(player)
    }

    private fun watch(player: Player) {
        val now = Bukkit.getCurrentTick()
        if ((warned[player.uniqueId] ?: 0) > now) return
        val near = Friends.foes(player, player.location, passive(player, "parrot-range", 10.0)).any { it is Player || it is Monster }
        if (!near) return
        warned[player.uniqueId] = now + 100
        player.playSound(player.location, Sound.ENTITY_PARROT_AMBIENT, 1.2f, 1.4f)
        context.services.messages.actionBar(player, "classes.jungle_shaman.shout.parrot")
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.jungle_shaman.shout.kill")
    }

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
        grace.remove(player.uniqueId)
        jaguar.remove(player.uniqueId)
        warned.remove(player.uniqueId)
        Charges.reset(player)
        Parrot.clear(player)
    }

    override fun onDeselect(player: Player) = onQuit(player)
}
