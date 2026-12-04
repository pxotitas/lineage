package lineage.px.classes.made_in_heaven

import lineage.px.classes.common.KnifeFan
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.lineage.LineageClass
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Enrico Pucci, after the new moon. Made in Heaven accelerates time; it keeps every C-Moon passive and weakness.
class MadeInHeavenClass : LineageClass("made_in_heaven") {
    override val icon: Material = Material.CLOCK
    override val requiresUnlock: String = "made_in_heaven"

    private val accelerated = HashMap<UUID, Int>()
    private val untouchable = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(
        AfterimageRush(this),
        HeavensStep(),
        KnifeFan("accelerated_knives", AbilitySlot.PRIMARY_3),
        OwnSpeed(),
        Accelerate(this),
    )

    fun accelerate(player: Player, ticks: Int) {
        accelerated[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    fun isAccelerated(player: Player): Boolean = (accelerated[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()

    fun shield(player: Player, ticks: Int) {
        untouchable[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    override fun cooldownScale(player: Player): Double =
        if (isAccelerated(player)) param(player, "accelerate", "cooldowns", 0.5).coerceIn(0.1, 1.0) else 1.0

    override fun onTick(player: Player) {
        if (Bukkit.getCurrentTick() % 20 != 0) return
        player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, 40, passive(player, "speed-level", 0.0).toInt(), true, false, true))
    }

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager == player && player.inventory.itemInMainHand.type.isAir) event.damage += passive(player, "fist", 3.0)
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        if ((untouchable[player.uniqueId] ?: 0) > Bukkit.getCurrentTick() && event.cause != EntityDamageEvent.DamageCause.VOID) {
            event.isCancelled = true
            return
        }
        when (event.cause) {
            EntityDamageEvent.DamageCause.FALL -> event.damage *= passive(player, "fall", 0.5).coerceAtLeast(0.0)
            EntityDamageEvent.DamageCause.ENTITY_EXPLOSION, EntityDamageEvent.DamageCause.BLOCK_EXPLOSION ->
                event.damage *= passive(player, "explosion", 1.3)
            else -> {}
        }
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.made_in_heaven.shout.kill")
    }

    override fun onDeselect(player: Player) = forget(player)

    override fun onQuit(player: Player) = forget(player)

    private fun forget(player: Player) {
        accelerated.remove(player.uniqueId)
        untouchable.remove(player.uniqueId)
        player.resetPlayerTime()
    }

    companion object {
        const val STAND = "stand_made_in_heaven"
    }
}
