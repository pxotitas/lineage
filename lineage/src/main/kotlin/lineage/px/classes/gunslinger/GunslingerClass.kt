package lineage.px.classes.gunslinger

import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import org.bukkit.Material
import org.bukkit.entity.AbstractArrow
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import java.util.UUID

// Gunslinger. Endless Ammo: the crossbow never spends bolts and its bolts hit harder; gold ore gives extra gold.
class GunslingerClass : LineageClass("gunslinger") {
    override val icon: Material = Material.CROSSBOW

    private val playing = HashSet<UUID>()

    override val abilities: List<Ability> = listOf(SawedOff(), Dynamite(), Lasso(), Roll(), HighNoon())

    override fun listeners(): List<Listener> = listOf(GunslingerListener(this))

    fun playing(player: Player): Boolean = player.uniqueId in playing

    override fun onTick(player: Player) {
        playing += player.uniqueId
    }

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        val bolt = event.damager as? AbstractArrow ?: return
        if (bolt.isShotFromCrossbow) event.damage *= 1 + passive(player, "bolt-bonus", 0.25)
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim !is Player) return
        context.services.messages.actionBar(player, "classes.gunslinger.shout.kill")
        if (!has(player, "bounty")) return
        val cooldowns = context.services.cooldowns
        cooldowns.reduce(player.uniqueId, "high_noon", cooldowns.remaining(player.uniqueId, "high_noon") / 2)
    }

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
    }

    override fun onDeselect(player: Player) = onQuit(player)
}
