package lineage.px.classes.hamon

import lineage.px.core.ability.Ability
import lineage.px.core.ability.CastContext
import lineage.px.core.combat.DamageKind
import lineage.px.core.lineage.LineageClass
import net.kyori.adventure.text.Component
import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Tag
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Hamon, the Ripple: breathing turned into sunlight. Every technique spends breath; a hard hit knocks the rhythm out.
class HamonClass : LineageClass("hamon") {
    override val icon: Material = Material.SUNFLOWER

    private val breath = HashMap<UUID, Double>()
    private val winded = HashMap<UUID, Int>()
    private val nextLine = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(SunlightOverdrive(this), ZoomPunch(this), Clackers(this), Nigerundayo(this), ScarletOverdrive(this))

    fun maxBreath(player: Player): Double = passive(player, "breath", 100.0)

    fun breath(player: Player): Double = breath[player.uniqueId] ?: maxBreath(player)

    // No Hamon under water; otherwise pay the breath or fail.
    fun spend(context: CastContext): Boolean {
        val player = context.player
        if (player.isUnderWater) return false
        val cost = context.param("breath", 20.0)
        if (breath(player) < cost) return false
        breath[player.uniqueId] = breath(player) - cost
        return true
    }

    fun vulnerable(target: LivingEntity): Boolean =
        Tag.ENTITY_TYPES_SENSITIVE_TO_SMITE.isTagged(target.type) || (target is Player && context.data[target].lineageId in VAMPIRES)

    // A Ripple hit: extra against the undead and vampires, with the yellow spark.
    fun ripple(context: CastContext, target: LivingEntity, damage: Double, kind: DamageKind = DamageKind.MAGIC) {
        val bonus = if (vulnerable(target)) context.param("undead-bonus", 1.0) + 1 else 1.0
        context.services.damage.deal(context.player, target, damage * bonus, kind)
        target.world.spawnParticle(Particle.DUST, target.location.add(0.0, target.height / 2, 0.0), 15, 0.3, 0.4, 0.3, 0.0,
            Particle.DustOptions(Color.fromRGB(255, 220, 60), 1.2f))
    }

    override fun damageMultiplier(player: Player, target: LivingEntity): Double =
        if (vulnerable(target)) 1 + passive(player, "slayer", 0.2) else 1.0

    override fun onTick(player: Player) {
        if (player.ticksLived % 10 != 0) return
        val now = Bukkit.getCurrentTick()
        val sunny = player.location.block.lightFromSky >= 15 && player.world.isDayTime
        if ((winded[player.uniqueId] ?: 0) <= now && !player.isUnderWater) {
            val rate = passive(player, "breath-regen", 6.0) * (if (sunny) 1.5 else 1.0) * (if (player.isSneaking) 2.0 else 1.0)
            breath[player.uniqueId] = (breath(player) + rate / 2).coerceAtMost(maxBreath(player))
        }
        if (player.ticksLived % 40 == 0 && sunny) {
            player.addPotionEffect(PotionEffect(PotionEffectType.REGENERATION, 50, 0, true, false, true))
        }
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        val now = Bukkit.getCurrentTick()
        if (has(player, "next_line") && (nextLine[player.uniqueId] ?: 0) <= now && event.damageSource.causingEntity != null) {
            nextLine[player.uniqueId] = now + (passive(player, "next-line-every", 10.0) * 20).toInt()
            event.damage *= 0.5
            context.services.messages.actionBar(player, "classes.hamon.shout.next-line")
        }
        if (event.finalDamage >= passive(player, "wind-threshold", 4.0) && !has(player, "perfect_breath")) {
            winded[player.uniqueId] = now + 40
        }
    }

    override fun hud(player: Player): Component? {
        val value = breath(player) / maxBreath(player)
        if (value >= 1.0) return null
        val filled = (value * 10).toInt()
        return context.services.messages.text(player, "classes.hamon.hud", "bar" to "▮".repeat(filled) + "▯".repeat(10 - filled))
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.hamon.shout.kill")
    }

    override fun onQuit(player: Player) {
        breath.remove(player.uniqueId)
        winded.remove(player.uniqueId)
        nextLine.remove(player.uniqueId)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    private companion object {
        val VAMPIRES = setOf("stone_mask", "world")
    }
}
