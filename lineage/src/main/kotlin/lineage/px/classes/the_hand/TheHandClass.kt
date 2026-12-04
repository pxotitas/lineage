package lineage.px.classes.the_hand

import lineage.px.classes.common.Spatial
import lineage.px.core.ability.Ability
import lineage.px.core.ability.CastContext
import lineage.px.core.combat.DamageKind
import lineage.px.core.lineage.LineageClass
import lineage.px.core.status.StatusType
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Tag
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageEvent
import java.util.UUID
import kotlin.random.Random

// Okuyasu Nijimura. The Hand's right palm erases whatever it swipes; the gap closes and space snaps shut.
class TheHandClass : LineageClass("the_hand") {
    override val icon: Material = Material.BLUE_DYE

    private val resolveReady = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(Erase(this), ErasePull(this), SpaceSkip(), EraseProjectiles(), ZaHando(this))

    // Only the right hand erases: an empty hand or a weapon.
    fun handFree(player: Player): Boolean {
        val type = player.inventory.itemInMainHand.type
        return type.isAir || Tag.ITEMS_SWORDS.isTagged(type) || Tag.ITEMS_AXES.isTagged(type)
    }

    // An erasing hit: part of the damage skips armour, and the target is left off balance.
    fun erase(context: CastContext, target: LivingEntity, damage: Double) {
        if (Spatial.immune(target)) {
            target.world.spawnParticle(Particle.ENCHANTED_HIT, target.location.add(0.0, 1.0, 0.0), 10, 0.3, 0.4, 0.3, 0.1)
            return
        }
        val through = passive(context.player, "armor-pierce", 0.3)
        context.services.damage.deal(context.player, target, damage * (1 - through))
        context.services.damage.deal(context.player, target, damage * through, DamageKind.MAGIC, ignoreInvulnerability = true)
        context.services.status.apply(target, StatusType.SLOW, (passive(context.player, "unstable", 1.0) * 20).toInt(), context.player, 0.3)
        target.world.spawnParticle(Particle.REVERSE_PORTAL, target.location.add(0.0, target.height / 2, 0.0), 20, 0.3, 0.4, 0.3, 0.05)
    }

    // I'm Not Smart (keystone): every cooldown is either halved or full, at random.
    override fun cooldownScale(player: Player): Double = if (has(player, "not_smart") && Random.nextBoolean()) 0.5 else 1.0

    // Okuyasu's Resolve (keystone): once in a while a lethal hit leaves him standing on half a heart.
    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        if (!has(player, "resolve") || event.finalDamage < player.health) return
        val now = Bukkit.getCurrentTick()
        if ((resolveReady[player.uniqueId] ?: 0) > now) return
        resolveReady[player.uniqueId] = now + (passive(player, "resolve-cooldown", 120.0) * 20).toInt()
        event.damage = (player.health - 1).coerceAtLeast(0.0)
        context.services.messages.actionBar(player, "classes.the_hand.shout.resolve")
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.the_hand.shout.kill")
    }

    override fun onQuit(player: Player) {
        resolveReady.remove(player.uniqueId)
    }

    companion object {
        const val STAND = "stand_the_hand"
    }
}
