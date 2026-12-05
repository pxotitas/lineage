package lineage.px.classes.necromancer

import lineage.px.classes.common.Minions
import lineage.px.core.combat.Allies
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player
import org.bukkit.entity.WitherSkeleton
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDeathEvent
import org.bukkit.event.entity.EntityTargetLivingEntityEvent

// Undead leave the necromancer alone until she hits them. Deaths nearby give Souls, and whoever dies
// inside her Soul Valley rises as her wither skeleton.
class NecromancerListener(private val owner: NecromancerClass) : Listener {
    @EventHandler(ignoreCancelled = true)
    fun onTarget(event: EntityTargetLivingEntityEvent) {
        val player = event.target as? Player ?: return
        if (!owner.playing(player) || !owner.undead(event.entity) || owner.provoked(player, event.entity)) return
        if (Minions.masterOf(event.entity as? org.bukkit.entity.LivingEntity ?: return) != null) return
        event.isCancelled = true
    }

    @EventHandler(priority = EventPriority.MONITOR)
    fun onDeath(event: EntityDeathEvent) {
        val victim = event.entity
        val master = Minions.masterOf(victim)
        victim.world.players.filter {
            owner.playing(it) && it != victim && it != master && it.location.distanceSquared(victim.location) <= range(it)
        }.forEach { owner.gainSoul(it, victim.location) }
        if (master != null) return
        val valley = owner.inValley(victim) ?: return
        val necro = valley.owner
        if (!necro.isOnline || victim == necro || (victim is Player && Allies.allied(necro, victim))) return
        val ticks = (owner.param(necro, "soul_valley", "risen-seconds", 15.0) * 20).toInt()
        Minions.spawn(owner.context.services.plugin, necro, victim.location, WitherSkeleton::class.java, ticks) { it.setShouldBurnInDay(false) }
        victim.world.spawnParticle(Particle.SOUL_FIRE_FLAME, victim.location.add(0.0, 1.0, 0.0), 20, 0.3, 0.6, 0.3, 0.05)
        victim.world.playSound(victim.location, Sound.ENTITY_WITHER_SKELETON_AMBIENT, 1f, 0.7f)
    }

    private fun range(player: Player): Double {
        val r = owner.passive(player, "soul-range", 12.0)
        return r * r
    }
}
