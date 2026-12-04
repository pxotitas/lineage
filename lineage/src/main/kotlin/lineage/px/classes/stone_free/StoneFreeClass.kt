package lineage.px.classes.stone_free

import lineage.px.classes.common.Barrage
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.lineage.LineageClass
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.attribute.Attribute
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Jolyne Cujoh. Stone Free unravels her body into string: traps, pulls, nets and the Möbius strip.
class StoneFreeClass : LineageClass("stone_free") {
    override val icon: Material = Material.STRING

    private val nets = HashMap<UUID, Int>()
    private val mobius = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(
        Barrage("ora_rush", STAND, "classes.stone_free.shout.ora", AbilitySlot.PRIMARY_1),
        StringTrap(),
        StringPull(),
        StringNet(this),
        Mobius(this),
    )

    fun netUntil(player: Player, ticks: Int) {
        nets[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    fun mobiusUntil(player: Player, ticks: Int) {
        mobius[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    private fun active(map: Map<UUID, Int>, player: Player) = (map[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        if (event.cause == EntityDamageEvent.DamageCause.FALL && active(nets, player)) {
            event.isCancelled = true
            return
        }
        if (active(mobius, player)) event.damage *= 1 - param(player, "mobius", "reduction", 0.6)
    }

    // Adrenaline: low on health, Jolyne gets faster and stronger. Yare Yare Dawa (keystone) kicks it in earlier.
    override fun onTick(player: Player) {
        if (player.ticksLived % 20 != 0) return
        val max = player.getAttribute(Attribute.MAX_HEALTH)?.value ?: 20.0
        val threshold = if (has(player, "yare_yare_dawa")) 0.5 else passive(player, "adrenaline", 0.35)
        if (player.health > max * threshold) return
        player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, 30, 0, true, false, true))
        player.addPotionEffect(PotionEffect(PotionEffectType.STRENGTH, 30, passive(player, "adrenaline-level", 0.0).toInt(), true, false, true))
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.stone_free.shout.kill")
    }

    override fun onQuit(player: Player) {
        nets.remove(player.uniqueId)
        mobius.remove(player.uniqueId)
    }

    companion object {
        const val STAND = "stand_stone_free"
    }
}
