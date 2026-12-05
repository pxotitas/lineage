package lineage.px.classes.infernal_smith

import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Projectile
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Infernal Smith. Daughter of the Bastion: permanent Fire Resistance, piglins leave her alone.
// Axe hits and abilities build Heat; at 100 the forge lights for a few seconds (burning hits, bonus damage).
// Water and rain hurt her.
class InfernalSmithClass : LineageClass("infernal_smith") {
    override val icon: Material = Material.ANVIL

    class Bastion(val owner: Player, val center: Location, val radius: Double, val until: Int)

    private val playing = HashSet<UUID>()
    private val heat = HashMap<UUID, Int>()
    private val fought = HashMap<UUID, Int>()
    private val forge = HashMap<UUID, Int>()
    private val molten = HashMap<UUID, Int>()
    private val dented = HashMap<UUID, HashMap<UUID, Int>>()
    val bastions = HashMap<UUID, Bastion>()

    override val abilities: List<Ability> = listOf(Hammer(this), ForgeBurst(this), Anvil(this), MoltenArmor(this), BastionForge(this))

    override fun listeners(): List<Listener> = listOf(InfernalSmithListener(this))

    fun playing(player: Player): Boolean = player.uniqueId in playing

    fun lit(player: Player): Boolean = (forge[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()

    fun heat(player: Player, amount: Int) {
        val now = Bukkit.getCurrentTick()
        fought[player.uniqueId] = now
        if (lit(player)) return
        val next = (heat[player.uniqueId] ?: 0) + amount
        if (next < 100) {
            heat[player.uniqueId] = next
            return
        }
        heat[player.uniqueId] = 0
        light(player, (passive(player, "forge-seconds", 6.0) * 20).toInt())
    }

    private fun light(player: Player, ticks: Int) {
        val fresh = !lit(player)
        forge[player.uniqueId] = maxOf(forge[player.uniqueId] ?: 0, Bukkit.getCurrentTick() + ticks)
        if (!fresh) return
        player.world.playSound(player.location, Sound.BLOCK_BLASTFURNACE_FIRE_CRACKLE, 1.2f, 0.7f)
        player.world.spawnParticle(Particle.LAVA, player.location.add(0.0, 1.0, 0.0), 10, 0.4, 0.5, 0.4, 0.0)
    }

    fun dent(player: Player, target: LivingEntity, ticks: Int) {
        dented.getOrPut(player.uniqueId) { HashMap() }[target.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    fun melt(player: Player, ticks: Int) {
        molten[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    private fun isDented(player: Player, target: LivingEntity): Boolean =
        (dented[player.uniqueId]?.get(target.uniqueId) ?: 0) > Bukkit.getCurrentTick()

    fun near(bastion: Bastion, player: Player): Boolean =
        bastion.until > Bukkit.getCurrentTick() && bastion.center.world == player.world &&
            bastion.center.distanceSquared(player.location) <= bastion.radius * bastion.radius

    override fun damageMultiplier(player: Player, target: LivingEntity): Double {
        var multiplier = 1.0
        if (isDented(player, target)) multiplier *= 1 + param(player, "hammer", "dent-bonus", 0.1)
        if (lit(player)) multiplier *= 1 + passive(player, "forge-bonus", 0.25)
        return multiplier
    }

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager != player) return
        val target = event.entity as? LivingEntity ?: return
        if (!player.inventory.itemInMainHand.type.name.endsWith("_AXE")) return
        event.damage = (event.damage + passive(player, "axe-damage", 1.0)) * damageMultiplier(player, target)
        if (lit(player)) target.fireTicks = maxOf(target.fireTicks, (passive(player, "forge-burn", 3.0) * 20).toInt())
        heat(player, passive(player, "axe-heat", 10.0).toInt())
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        if ((molten[player.uniqueId] ?: 0) <= Bukkit.getCurrentTick()) return
        val hit = event as? EntityDamageByEntityEvent ?: return
        val attacker = (hit.damager as? Projectile)?.shooter as? LivingEntity ?: hit.damager as? LivingEntity ?: return
        if (attacker == player) return
        attacker.fireTicks = maxOf(attacker.fireTicks, (param(player, "molten_armor", "burn", 3.0) * 20).toInt())
        context.services.damage.deal(player, attacker, param(player, "molten_armor", "thorns", 2.0))
    }

    override fun onTick(player: Player) {
        playing += player.uniqueId
        val now = Bukkit.getCurrentTick()
        bastions[player.uniqueId]?.let { if (near(it, player)) light(player, 20) }
        if (lit(player) && player.ticksLived % 4 == 0) {
            player.world.spawnParticle(Particle.FLAME, player.location.add(0.0, 1.0, 0.0), 2, 0.3, 0.5, 0.3, 0.01)
        }
        if ((molten[player.uniqueId] ?: 0) > now && player.ticksLived % 5 == 0) {
            player.world.spawnParticle(Particle.DRIPPING_LAVA, player.location.add(0.0, 1.2, 0.0), 3, 0.3, 0.5, 0.3, 0.0)
        }
        if (player.ticksLived % 20 != 0) return
        player.addPotionEffect(PotionEffect(PotionEffectType.FIRE_RESISTANCE, 60, 0, true, false, true))
        if (lit(player) && has(player, "tempered_steel")) player.addPotionEffect(PotionEffect(PotionEffectType.RESISTANCE, 30, 0, true, false, true))
        val current = heat[player.uniqueId] ?: 0
        if (current > 0 && now - (fought[player.uniqueId] ?: 0) > 100) heat[player.uniqueId] = (current - 5).coerceAtLeast(0)
        if (player.ticksLived % 40 == 0 && player.isInWaterOrRain) {
            player.damage(passive(player, "water-damage", 1.0))
            player.world.spawnParticle(Particle.CLOUD, player.location.add(0.0, 1.0, 0.0), 4, 0.3, 0.4, 0.3, 0.02)
        }
    }

    override fun hud(player: Player): Component? {
        if (lit(player)) return Component.text("🔥 FORJA", NamedTextColor.GOLD)
        val current = heat[player.uniqueId] ?: 0
        if (current == 0) return null
        val filled = current / 10
        return Component.text("🔥 ", NamedTextColor.GOLD)
            .append(Component.text("|".repeat(filled), NamedTextColor.RED))
            .append(Component.text("|".repeat(10 - filled), NamedTextColor.DARK_GRAY))
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.infernal_smith.shout.kill")
    }

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
        heat.remove(player.uniqueId)
        fought.remove(player.uniqueId)
        forge.remove(player.uniqueId)
        molten.remove(player.uniqueId)
        dented.remove(player.uniqueId)
        bastions.remove(player.uniqueId)
    }

    override fun onDeselect(player: Player) = onQuit(player)
}
