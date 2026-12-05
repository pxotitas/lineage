package lineage.px.classes.necromancer

import lineage.px.classes.common.MinionListener
import lineage.px.classes.common.Minions
import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.entity.AbstractSkeleton
import org.bukkit.entity.Entity
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Phantom
import org.bukkit.entity.Player
import org.bukkit.entity.SkeletonHorse
import org.bukkit.entity.Wither
import org.bukkit.entity.Zoglin
import org.bukkit.entity.Zombie
import org.bukkit.entity.ZombieHorse
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityRegainHealthEvent
import java.util.UUID

// Necromancer. Keeper of Graves: undead ignore her until she hits them, the hoe scythe hits hard,
// and every death nearby gives a Soul (spent by Raise Dead). Healing potions and Regeneration heal her half as much.
class NecromancerClass : LineageClass("necromancer") {
    override val icon: Material = Material.WITHER_SKELETON_SKULL

    class Valley(val owner: Player, val center: Location, val radius: Double, val until: Int)

    private val playing = HashSet<UUID>()
    private val souls = HashMap<UUID, Int>()
    private val provoked = HashMap<UUID, MutableSet<UUID>>()
    val valleys = HashMap<UUID, Valley>()

    override val abilities: List<Ability> = listOf(SoulScythe(this), BoneSpear(this), CorpseExplosion(), RaiseDead(this), SoulValley(this))

    override fun listeners(): List<Listener> = listOf(NecromancerListener(this), MinionListener)

    fun playing(player: Player): Boolean = player.uniqueId in playing

    fun souls(player: Player): Int = souls[player.uniqueId] ?: 0

    fun gainSoul(player: Player, at: Location) {
        val max = passive(player, "max-souls", 5.0).toInt()
        if (souls(player) >= max) return
        souls[player.uniqueId] = souls(player) + 1
        at.world.spawnParticle(Particle.SOUL, at.clone().add(0.0, 1.0, 0.0), 6, 0.2, 0.4, 0.2, 0.02)
        player.world.spawnParticle(Particle.SCULK_SOUL, player.location.add(0.0, 1.5, 0.0), 3, 0.2, 0.2, 0.2, 0.02)
    }

    fun spendSouls(player: Player, amount: Int): Int {
        val spent = amount.coerceAtMost(souls(player))
        souls[player.uniqueId] = souls(player) - spent
        return spent
    }

    fun provoked(player: Player, mob: Entity): Boolean = provoked[player.uniqueId]?.contains(mob.uniqueId) == true

    fun undead(entity: Entity): Boolean =
        entity is Zombie || entity is AbstractSkeleton || entity is Phantom || entity is Wither || entity is Zoglin ||
            entity is ZombieHorse || entity is SkeletonHorse

    fun inValley(entity: Entity): Valley? {
        val now = Bukkit.getCurrentTick()
        return valleys.values.firstOrNull {
            it.until > now && it.center.world == entity.world && it.center.distanceSquared(entity.location) <= it.radius * it.radius
        }
    }

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager != player) return
        val target = event.entity as? LivingEntity ?: return
        if (undead(target) && Minions.masterOf(target) != player) provoked.getOrPut(player.uniqueId) { HashSet() } += target.uniqueId
        if (player.inventory.itemInMainHand.type.name.endsWith("_HOE")) event.damage += passive(player, "scythe-damage", 3.0)
    }

    override fun onHeal(player: Player, event: EntityRegainHealthEvent) {
        if (event.regainReason == EntityRegainHealthEvent.RegainReason.MAGIC || event.regainReason == EntityRegainHealthEvent.RegainReason.MAGIC_REGEN) {
            event.amount *= 1 - passive(player, "heal-weakness", 0.5)
        }
    }

    override fun onTick(player: Player) {
        playing += player.uniqueId
        if (player.ticksLived % 100 == 0) {
            provoked[player.uniqueId]?.removeIf { Bukkit.getEntity(it)?.isValid != true }
        }
    }

    override fun hud(player: Player): Component? {
        val count = souls(player)
        if (count == 0) return null
        return Component.text("☠".repeat(count), NamedTextColor.AQUA)
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.necromancer.shout.kill")
    }

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
        souls.remove(player.uniqueId)
        provoked.remove(player.uniqueId)
        valleys.remove(player.uniqueId)
        Minions.dismiss(player)
    }

    override fun onDeselect(player: Player) = onQuit(player)
}
