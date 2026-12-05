package lineage.px.classes.samurai

import lineage.px.core.ability.Ability
import lineage.px.core.combat.Allies
import lineage.px.core.combat.DamageKind
import lineage.px.core.lineage.LineageClass
import lineage.px.core.status.StatusType
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Projectile
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import java.util.UUID

// Samurai. Bushido: faster swings, and hitting the same target again and again opens a bleeding wound.
class SamuraiClass : LineageClass("samurai") {
    override val icon: Material = Material.NETHERITE_SWORD

    private class Combo(val target: UUID, var hits: Int, var last: Int)

    private val guards = HashMap<UUID, Int>()
    private val mushinReady = HashMap<UUID, Int>()
    private val focused = HashMap<UUID, Int>()
    private val combos = HashMap<UUID, Combo>()

    override val abilities: List<Ability> = listOf(TsubameGaeshi(), IaiCounter(this), PetalStorm(), LightStep(this), ThousandCuts())

    fun guard(player: Player, ticks: Int) {
        guards[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    fun focus(player: Player, ticks: Int) {
        focused[player.uniqueId] = Bukkit.getCurrentTick() + ticks
    }

    private fun ronin(player: Player): Boolean =
        has(player, "ronin") && player.inventory.chestplate.let { it == null || it.type.isAir }

    override fun damageMultiplier(player: Player, target: LivingEntity): Double =
        if (ronin(player)) 1 + passive(player, "ronin-bonus", 0.15) else 1.0

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager != player) return
        val target = event.entity as? LivingEntity ?: return
        val now = Bukkit.getCurrentTick()
        var damage = event.damage * damageMultiplier(player, target)
        if ((focused.remove(player.uniqueId) ?: 0) > now) {
            damage *= passive(player, "focus-crit", 1.5)
            target.world.spawnParticle(Particle.CRIT, target.location.add(0.0, target.height / 2, 0.0), 14, 0.3, 0.4, 0.3, 0.3)
        }
        event.damage = damage
        val window = (passive(player, "combo-window", 3.0) * 20).toInt()
        val last = combos[player.uniqueId]
        val combo = if (last != null && last.target == target.uniqueId && now - last.last <= window) last.also { it.hits++; it.last = now }
        else Combo(target.uniqueId, 1, now).also { combos[player.uniqueId] = it }
        if (combo.hits >= passive(player, "combo-hits", 3.0).toInt()) {
            combos.remove(player.uniqueId)
            context.services.bleed.apply(player, target, passive(player, "bleed", 1.0), passive(player, "bleed-hits", 3.0).toInt())
            target.world.spawnParticle(Particle.CHERRY_LEAVES, target.location.add(0.0, 1.0, 0.0), 12, 0.3, 0.4, 0.3, 0.0)
        }
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        val by = event as? EntityDamageByEntityEvent ?: return
        val attacker = by.damager as? LivingEntity ?: ((by.damager as? Projectile)?.shooter as? LivingEntity) ?: return
        if (attacker == player || (attacker is Player && Allies.allied(player, attacker))) return
        val now = Bukkit.getCurrentTick()
        val guarded = (guards[player.uniqueId] ?: 0) > now
        val mushin = !guarded && has(player, "mushin") && (mushinReady[player.uniqueId] ?: 0) <= now
        if (!guarded && !mushin) return
        guards.remove(player.uniqueId)
        if (mushin) mushinReady[player.uniqueId] = now + (passive(player, "mushin-cooldown", 30.0) * 20).toInt()
        event.isCancelled = true
        counter(player, attacker)
    }

    private fun counter(player: Player, attacker: LivingEntity) {
        context.services.damage.deal(player, attacker, param(player, "iai_counter", "damage", 6.0), DamageKind.PHYSICAL, ignoreInvulnerability = true)
        context.services.status.apply(attacker, StatusType.STUN, (param(player, "iai_counter", "stun", 0.5) * 20).toInt(), player)
        attacker.world.spawnParticle(Particle.SWEEP_ATTACK, attacker.location.add(0.0, 1.0, 0.0), 3, 0.3, 0.2, 0.3, 0.0)
        attacker.world.spawnParticle(Particle.CHERRY_LEAVES, attacker.location.add(0.0, 1.0, 0.0), 20, 0.5, 0.5, 0.5, 0.0)
        player.world.playSound(player.location, Sound.ITEM_TRIDENT_RETURN, 1f, 1.6f)
        context.services.messages.actionBar(player, "classes.samurai.shout.counter")
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.samurai.shout.kill")
    }

    override fun onQuit(player: Player) {
        guards.remove(player.uniqueId)
        mushinReady.remove(player.uniqueId)
        focused.remove(player.uniqueId)
        combos.remove(player.uniqueId)
    }

    override fun onDeselect(player: Player) = onQuit(player)
}
