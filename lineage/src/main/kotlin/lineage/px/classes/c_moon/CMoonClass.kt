package lineage.px.classes.c_moon

import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import java.util.UUID

// Enrico Pucci. C-Moon turns gravity inside out; under a new moon, high enough, it becomes Made in Heaven.
class CMoonClass : LineageClass("c_moon") {
    override val icon: Material = Material.ENDER_EYE

    private val walking = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(
        GravityInversion(),
        GravityField(),
        WallWalk(this),
        Repulsion(),
        CenterOfGravity(),
    )

    fun startWalk(player: Player, ticks: Int) {
        walking[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    fun isWalking(player: Player): Boolean = (walking[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager == player && player.inventory.itemInMainHand.type.isAir) event.damage += passive(player, "fist", 2.0)
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        when (event.cause) {
            EntityDamageEvent.DamageCause.FALL ->
                if (has(player, "new_moon") && isWalking(player)) event.isCancelled = true
                else event.damage *= passive(player, "fall", 0.5).coerceAtLeast(0.0)
            EntityDamageEvent.DamageCause.ENTITY_EXPLOSION, EntityDamageEvent.DamageCause.BLOCK_EXPLOSION ->
                event.damage *= passive(player, "explosion", 1.3)
            else -> {}
        }
    }

    override fun onTick(player: Player) {
        if (Bukkit.getCurrentTick() % 40 != 0 || unlocked(player, HEAVEN)) return
        if (!HeavenGate.open(player, passive(player, "unlock-level", 40.0).toInt(), passive(player, "unlock-height", 200.0), context.data[player].level)) return
        context.data[player].unlocks += HEAVEN
        context.services.messages.send(player, "classes.c_moon.heaven")
        player.world.spawnParticle(Particle.END_ROD, player.location.add(0.0, 1.0, 0.0), 80, 0.6, 1.2, 0.6, 0.05)
        player.world.playSound(player.location, Sound.BLOCK_END_PORTAL_SPAWN, 0.8f, 1.4f)
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.c_moon.shout.kill")
    }

    override fun onQuit(player: Player) {
        walking.remove(player.uniqueId)
    }

    companion object {
        const val STAND = "stand_c_moon"
        const val HEAVEN = "made_in_heaven"
    }
}
