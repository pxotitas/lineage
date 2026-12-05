package lineage.px.classes.druid

import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import lineage.px.core.status.StatusType
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.World
import org.bukkit.attribute.Attribute
import org.bukkit.attribute.AttributeModifier
import org.bukkit.block.data.Ageable
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID
import kotlin.random.Random

// Druid. Forest Keeper: crops around her grow faster, bees leave her alone, she regenerates in flower forests,
// and her hoe hits hard and sometimes slows. Weakness I in the Nether.
class DruidClass : LineageClass("druid") {
    override val icon: Material = Material.FLOWERING_AZALEA

    private val playing = HashSet<UUID>()
    private val rooted = HashMap<UUID, Int>()
    private val bear = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(Thorns(), Roots(this), Bloom(), WildShape(this), AncientGrove())

    override fun listeners(): List<Listener> = listOf(DruidListener(this))

    fun playing(player: Player): Boolean = player.uniqueId in playing

    fun rooted(target: LivingEntity, ticks: Int) {
        rooted[target.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    fun shift(player: Player, ticks: Int) {
        bear[player.uniqueId] = Bukkit.getCurrentTick() + ticks
        val armor = player.getAttribute(Attribute.ARMOR) ?: return
        armor.removeModifier(BEAR)
        armor.addTransientModifier(AttributeModifier(BEAR, param(player, "wild_shape", "armor", 4.0), AttributeModifier.Operation.ADD_NUMBER))
    }

    private fun inBear(player: Player): Boolean = (bear[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()

    override fun damageMultiplier(player: Player, target: LivingEntity): Double =
        if (has(player, "deep_roots") && (rooted[target.uniqueId] ?: 0) > Bukkit.getCurrentTick()) 1 + passive(player, "roots-bonus", 0.2) else 1.0

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager != player) return
        val target = event.entity as? LivingEntity ?: return
        var damage = event.damage * damageMultiplier(player, target)
        val hoe = player.inventory.itemInMainHand.type.name.endsWith("_HOE")
        if (hoe) damage += passive(player, "staff-damage", 3.0)
        if (inBear(player)) {
            damage *= 1 + param(player, "wild_shape", "melee-bonus", 0.3)
            if (has(player, "ancient_bear")) player.heal(param(player, "wild_shape", "bear-heal", 1.0))
        }
        event.damage = damage
        if (hoe && Random.nextDouble() < passive(player, "slow-chance", 0.25)) {
            context.services.status.apply(target, StatusType.SLOW, (passive(player, "slow-seconds", 1.5) * 20).toInt(), player, 0.3)
        }
    }

    override fun onTick(player: Player) {
        playing += player.uniqueId
        if (!inBear(player)) player.getAttribute(Attribute.ARMOR)?.removeModifier(BEAR)
        if (player.ticksLived % 40 != 0) return
        if (player.world.environment == World.Environment.NETHER) player.addPotionEffect(PotionEffect(PotionEffectType.WEAKNESS, 60, 0, true, false, true))
        if (player.location.block.biome.key.key == "flower_forest") player.addPotionEffect(PotionEffect(PotionEffectType.REGENERATION, 60, 0, true, false, true))
        grow(player)
    }

    private fun grow(player: Player) {
        val radius = passive(player, "grow-radius", 6.0).toInt()
        repeat(passive(player, "grow-tries", 4.0).toInt()) {
            val block = player.location.block.getRelative(Random.nextInt(-radius, radius + 1), Random.nextInt(-2, 3), Random.nextInt(-radius, radius + 1))
            val crop = block.blockData as? Ageable ?: return@repeat
            if (block.type == Material.FROSTED_ICE || crop.age >= crop.maximumAge) return@repeat
            crop.age += 1
            block.blockData = crop
        }
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.druid.shout.kill")
    }

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
        bear.remove(player.uniqueId)
        player.getAttribute(Attribute.ARMOR)?.removeModifier(BEAR)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    private companion object {
        val BEAR = NamespacedKey("lineage", "wild_shape")
    }
}
