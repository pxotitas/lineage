package lineage.px.classes.iceologer

import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import lineage.px.core.status.StatusType
import org.bukkit.Material
import org.bukkit.entity.AbstractArrow
import org.bukkit.entity.IronGolem
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import java.util.UUID

// Iceologer. Illager Conclave: illagers, ravagers and vexes leave her alone, powder snow can't freeze her,
// crossbow bolts slow. Villagers won't trade with her and iron golems attack on sight.
class IceologerClass : LineageClass("iceologer") {
    override val icon: Material = Material.BLUE_ICE

    private val playing = HashSet<UUID>()

    override val abilities: List<Ability> = listOf(Fangs(), IceChunk(), Blizzard(), Vexes(this), Avalanche())

    override fun listeners(): List<Listener> = listOf(IceologerListener(this))

    fun playing(player: Player): Boolean = player.uniqueId in playing

    fun vexDamage(player: Player): Double = param(player, "vexes", "damage", 3.0)

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        val target = event.entity as? LivingEntity ?: return
        val arrow = event.damager as? AbstractArrow ?: return
        if (arrow.weapon?.type != Material.CROSSBOW) return
        context.services.status.apply(target, StatusType.SLOW, (passive(player, "bolt-slow", 1.0) * 20).toInt(), player, 0.3)
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        if (event.cause == EntityDamageEvent.DamageCause.FREEZE) event.isCancelled = true
    }

    override fun onTick(player: Player) {
        playing += player.uniqueId
        if (player.freezeTicks > 0 && player.isInPowderedSnow) player.freezeTicks = 0
        Conclave.tick(player)
        if (player.ticksLived % 40 != 0 || player.gameMode.name != "SURVIVAL") return
        player.world.getNearbyEntitiesByType(IronGolem::class.java, player.location, 16.0).forEach {
            if (!it.isPlayerCreated && it.target == null) it.target = player
        }
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.iceologer.shout.kill")
    }

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
        Conclave.dismiss(player)
    }

    override fun onDeselect(player: Player) = onQuit(player)
}
