package lineage.px.classes.dinosaur

import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Tameable
import org.bukkit.event.Listener
import java.util.UUID

// Diego Brando and Scary Monsters. Claws spread the dinosaur infection: what dies infected rises as a raptor on his side.
class DinosaurClass : LineageClass("dinosaur") {
    override val icon: Material = Material.BONE

    // Infected creature -> (owner, until tick).
    val infected = HashMap<UUID, Pair<UUID, Int>>()
    val primal = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(Claw(this), Pounce(this), RaptorPack(), DinoSense(), PrimalForm(this))

    fun infect(player: Player, target: LivingEntity, ticks: Int) {
        if (target is Player || (target is Tameable && target.isTamed)) return
        infected[target.uniqueId] = player.uniqueId to Bukkit.getCurrentTick() + ticks
    }

    fun inPrimal(player: Player): Boolean = (primal[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()

    override fun damageMultiplier(player: Player, target: LivingEntity): Double =
        if (inPrimal(player)) 1 + passive(player, "primal-damage", 0.25) else 1.0

    override fun huntXpMultiplier(player: Player): Double = passive(player, "hunt", 1.0)

    override fun listeners(): List<Listener> = listOf(InfectionListener(this))

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.dinosaur.shout.kill")
    }

    override fun onQuit(player: Player) {
        primal.remove(player.uniqueId)
        PrimalForm.reset(context.services.plugin, player)
        Raptors.dismiss(player)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    override fun onDeath(player: Player) = onQuit(player)
}
