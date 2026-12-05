package lineage.px.classes.stormcaller

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import lineage.px.core.vfx.Shapes
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.attribute.Attribute
import org.bukkit.attribute.AttributeModifier
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Stormcaller. Lightning Rod: lightning barely hurts her, Speed I in storms, the rod hits hard and spends Charge.
// Every ability stores a Charge; the next rod hit releases them all as damage that jumps between enemies.
// Water conducts: she takes 25% more damage in water.
class StormcallerClass : LineageClass("stormcaller") {
    override val icon: Material = Material.LIGHTNING_ROD

    private class Charge(var count: Int, var until: Int)

    private val charges = HashMap<UUID, Charge>()

    override val abilities: List<Ability> = listOf(LightningLance(this), Thunderclap(this), Tailwind(this), LightningLeap(this), EyeOfTheStorm(this))

    private fun max(player: Player): Int = passive(player, "max-charge", 3.0).toInt() + if (has(player, "supercharge")) 2 else 0

    fun count(player: Player): Int {
        val state = charges[player.uniqueId] ?: return 0
        return if (state.until > Bukkit.getCurrentTick()) state.count else 0
    }

    fun charge(player: Player, amount: Int = 1) {
        val now = Bukkit.getCurrentTick()
        val next = (count(player) + amount).coerceAtMost(max(player))
        charges[player.uniqueId] = Charge(next, now + (passive(player, "charge-seconds", 8.0) * 20).toInt())
        player.world.spawnParticle(Particle.ELECTRIC_SPARK, player.location.add(0.0, 1.2, 0.0), 6 * next, 0.3, 0.5, 0.3, 0.05)
        speed(player)
    }

    fun fill(player: Player) = charge(player, max(player))

    private fun speed(player: Player) {
        val attribute = player.getAttribute(Attribute.MOVEMENT_SPEED) ?: return
        attribute.removeModifier(SPEED)
        val count = count(player)
        if (has(player, "supercharge") && count > 0) {
            attribute.addTransientModifier(AttributeModifier(SPEED, 0.05 * count, AttributeModifier.Operation.ADD_SCALAR))
        }
    }

    fun spark(from: Location, to: Location) {
        Shapes.line(from, to, 0.3).forEach { it.world.spawnParticle(Particle.ELECTRIC_SPARK, it, 1, 0.03, 0.03, 0.03, 0.0) }
    }

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager != player || player.inventory.itemInMainHand.type != Material.LIGHTNING_ROD) return
        val target = event.entity as? LivingEntity ?: return
        event.damage += passive(player, "rod-damage", 2.0)
        val stored = count(player)
        if (stored <= 0) return
        charges.remove(player.uniqueId)
        speed(player)
        event.damage += passive(player, "charge-damage", 2.0) * stored
        var from = target
        val struck = hashSetOf(target.uniqueId)
        repeat(stored) {
            val next = Friends.foes(player, from.location, passive(player, "jump-range", 5.0)).filter { it.uniqueId !in struck }
                .minByOrNull { it.location.distanceSquared(from.location) } ?: return@repeat
            struck += next.uniqueId
            spark(from.location.add(0.0, 1.0, 0.0), next.location.add(0.0, 1.0, 0.0))
            context.services.damage.deal(player, next, passive(player, "jump-damage", 3.0))
            from = next
        }
        target.world.playSound(target.location, Sound.ENTITY_LIGHTNING_BOLT_IMPACT, 0.8f, 1.6f)
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        if (event.cause == EntityDamageEvent.DamageCause.LIGHTNING) event.damage *= 1 - passive(player, "lightning-resist", 0.8)
        else if (player.isInWater) event.damage *= 1 + passive(player, "water-weakness", 0.25)
    }

    override fun onTick(player: Player) {
        if (player.ticksLived % 20 != 0) return
        if (count(player) == 0) speed(player)
        if (player.world.hasStorm() && player.location.block.lightFromSky >= 14) {
            player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, 40, 0, true, false, true))
        }
    }

    override fun hud(player: Player): Component? {
        val count = count(player)
        if (count == 0) return null
        return Component.text("⚡".repeat(count), NamedTextColor.YELLOW)
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.stormcaller.shout.kill")
    }

    override fun onQuit(player: Player) {
        charges.remove(player.uniqueId)
        player.getAttribute(Attribute.MOVEMENT_SPEED)?.removeModifier(SPEED)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    private companion object {
        val SPEED = NamespacedKey("lineage", "supercharge")
    }
}
