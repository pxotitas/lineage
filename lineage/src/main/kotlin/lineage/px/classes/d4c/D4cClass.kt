package lineage.px.classes.d4c

import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import java.util.UUID

// Funny Valentine and Dirty Deeds Done Dirt Cheap. Copies of himself from other dimensions, and with the whole
// Saint's Corpse, the Love Train: misfortune flows away from him.
class D4cClass : LineageClass("d4c") {
    override val icon: Material = Material.WHITE_BANNER

    val copies = Copies()
    val loveTrain = HashMap<UUID, Int>()
    private val napkins = HashMap<Pair<UUID, UUID>, Int>()

    private val army = ParallelArmy(this)
    private val love = LoveTrain(this)

    override val abilities: List<Ability> = listOf(D4cStrike(this), DimensionHop(), OtherSelf(this), ParallelSwap(this), army)
    override val variants: List<Ability> = listOf(love)

    override fun activeAbilities(player: Player): List<Ability> =
        if (unlocked(player, "love_train")) abilities.map { if (it === army) love else it } else abilities

    // The first napkin: the first hit on someone (every so often) is worth more.
    fun napkin(player: Player, target: LivingEntity): Double {
        val now = Bukkit.getCurrentTick()
        val key = player.uniqueId to target.uniqueId
        if ((napkins[key] ?: 0) > now) return 1.0
        napkins[key] = now + (passive(player, "napkin-every", 30.0) * 20).toInt()
        context.services.messages.actionBar(player, "classes.d4c.shout.napkin")
        return 1 + passive(player, "napkin-bonus", 0.3)
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        if ((loveTrain[player.uniqueId] ?: 0) <= Bukkit.getCurrentTick()) return
        event.isCancelled = true
        val attacker = (event as? EntityDamageByEntityEvent)?.damageSource?.causingEntity as? LivingEntity ?: return
        if (attacker != player) context.services.damage.deal(player, attacker, event.damage * passive(player, "misfortune", 0.5))
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.d4c.shout.kill")
    }

    override fun onQuit(player: Player) {
        copies.clear(player)
        loveTrain.remove(player.uniqueId)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    override fun onDeath(player: Player) = copies.clear(player)

    companion object {
        const val STAND = "stand_d4c"
    }
}
