package lineage.px.classes.killer_queen

import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import net.kyori.adventure.text.Component
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Yoshikage Kira and Killer Queen. Anything it touches can become a bomb. He only wants a quiet life.
class KillerQueenClass : LineageClass("killer_queen") {
    override val icon: Material = Material.TNT

    // The current First Bomb: either a living thing or a spot on a block.
    class Bomb(val entity: UUID?, val at: Location?)

    val bombs = HashMap<UUID, Bomb>()
    val dusted = HashMap<UUID, BitesTheDust.Loop>()
    private val lastHurt = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(FirstBomb(this), Detonate(this), SheerHeartAttack(this), CoinBomb(this), BitesTheDust(this))

    // Killer Queen's explosion: hurts everything around without breaking blocks. Kira is never caught in his own blast.
    fun explode(player: Player, at: Location, radius: Double, damage: Double) {
        at.world.spawnParticle(Particle.EXPLOSION, at, 3, 0.3, 0.3, 0.3, 0.0)
        at.world.spawnParticle(Particle.DUST, at, 30, radius / 2, radius / 2, radius / 2, 0.0, Particle.DustOptions(org.bukkit.Color.fromRGB(240, 130, 200), 1.5f))
        at.world.playSound(at, Sound.ENTITY_GENERIC_EXPLODE, 1.2f, 1.1f)
        val bonus = 1 + passive(player, "blast-bonus", 0.0)
        at.getNearbyLivingEntities(radius).filter { it != player }.forEach {
            context.services.damage.deal(player, it, damage * bonus * (1 - it.location.distance(at) / (radius * 1.5)).coerceAtLeast(0.3), ignoreInvulnerability = true)
            it.velocity = it.location.toVector().subtract(at.toVector()).setY(0.3).normalize().multiply(0.7)
        }
    }

    override fun huntXpMultiplier(player: Player): Double = passive(player, "hunt", 1.0)

    // A Quiet Life (keystone): out of trouble for a while, Kira slowly heals.
    override fun onTick(player: Player) {
        if (player.ticksLived % 40 != 0 || !has(player, "quiet_life")) return
        if (Bukkit.getCurrentTick() - (lastHurt[player.uniqueId] ?: Int.MIN_VALUE / 2) > 200) {
            player.addPotionEffect(PotionEffect(PotionEffectType.REGENERATION, 50, 0, true, false, true))
        }
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        lastHurt[player.uniqueId] = Bukkit.getCurrentTick()
    }

    override fun hud(player: Player): Component? = when {
        player.uniqueId in dusted -> context.services.messages.text(player, "classes.killer_queen.hud-dust")
        player.uniqueId in bombs -> context.services.messages.text(player, "classes.killer_queen.hud-bomb")
        else -> null
    }

    override fun listeners() = listOf(BitesTheDustListener(this))

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.killer_queen.shout.kill")
    }

    override fun onQuit(player: Player) {
        bombs.remove(player.uniqueId)
        dusted.remove(player.uniqueId)
        lastHurt.remove(player.uniqueId)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    companion object {
        const val STAND = "stand_killer_queen"
    }
}
