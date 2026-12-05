package lineage.px.classes.apiarist

import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import org.bukkit.Material
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.event.player.PlayerItemConsumeEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Apiarist. Hive Keeper: bees never attack her, honey bottles heal a lot, Regeneration in meadows,
// honeycomb in hand hits harder. Fire burns her 25% more.
class ApiaristClass : LineageClass("apiarist") {
    override val icon: Material = Material.BEEHIVE

    private val playing = HashSet<UUID>()

    override val abilities: List<Ability> = listOf(Stinger(), Swarm(this), RoyalJelly(), HiveMind(), FuriousHive(this))

    override fun listeners(): List<Listener> = listOf(ApiaristListener(this))

    fun playing(player: Player): Boolean = player.uniqueId in playing

    fun sting(player: Player): Double = param(player, "swarm", "sting", 2.0)

    fun beeSeconds(player: Player): Double = param(player, "swarm", "duration", 12.0)

    override fun damageMultiplier(player: Player, target: LivingEntity): Double =
        if (Bees.marked(player) == target) 1 + param(player, "hive_mind", "bonus", 0.2) else 1.0

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        val target = event.entity as? LivingEntity ?: return
        var damage = event.damage * damageMultiplier(player, target)
        if (event.damager == player && player.inventory.itemInMainHand.type == Material.HONEYCOMB) damage += passive(player, "staff-damage", 3.0)
        event.damage = damage
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        if (event.cause in FIRE) event.damage *= 1 + passive(player, "fire-weakness", 0.25)
    }

    override fun onConsume(player: Player, event: PlayerItemConsumeEvent) {
        if (event.item.type != Material.HONEY_BOTTLE) return
        player.heal(passive(player, "honey-heal", 6.0))
    }

    override fun onTick(player: Player) {
        playing += player.uniqueId
        Bees.tick(player, passive(player, "leash", 12.0), has(player, "eternal_swarm"))
        if (player.ticksLived % 40 == 0 && player.location.block.biome.key.key == "meadow") {
            player.addPotionEffect(PotionEffect(PotionEffectType.REGENERATION, 60, 0, true, false, true))
        }
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.apiarist.shout.kill")
    }

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
        Bees.dismiss(player)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    private companion object {
        val FIRE = setOf(EntityDamageEvent.DamageCause.FIRE, EntityDamageEvent.DamageCause.FIRE_TICK, EntityDamageEvent.DamageCause.LAVA, EntityDamageEvent.DamageCause.HOT_FLOOR)
    }
}
