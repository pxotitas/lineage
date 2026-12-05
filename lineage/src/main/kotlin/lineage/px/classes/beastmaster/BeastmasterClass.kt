package lineage.px.classes.beastmaster

import lineage.px.classes.common.Pack
import lineage.px.classes.common.SummonSteed
import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import lineage.px.core.mount.MountSpec
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Horse
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import java.util.UUID

// Beastmaster. Tamer: horses tame at once, her own horse is faster and tougher, and she takes less damage riding.
// On foot her sword hits a little softer.
class BeastmasterClass : LineageClass("beastmaster") {
    override val icon: Material = Material.SADDLE

    private class Prey(val hunter: UUID, val until: Int)

    private val playing = HashSet<UUID>()
    private val prey = HashMap<UUID, Prey>()
    private val nextKick = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(BeastLeap(this), CallHerd(), Whip(), SummonSteed("whistle", SAVANNA), Stampede())

    override fun listeners(): List<Listener> = listOf(BeastmasterListener(this))

    fun playing(player: Player): Boolean = player.uniqueId in playing

    fun markPrey(player: Player, target: LivingEntity, ticks: Int) {
        prey[target.uniqueId] = Prey(player.uniqueId, Bukkit.getCurrentTick() + ticks)
    }

    // Savanna Queen: the leap's cooldown resets when its target dies soon after, whoever lands the kill.
    fun preyDied(entity: LivingEntity) {
        val mark = prey.remove(entity.uniqueId) ?: return
        val player = Bukkit.getPlayer(mark.hunter) ?: return
        if (mark.until < Bukkit.getCurrentTick() || !has(player, "savanna_queen")) return
        context.services.cooldowns.start(player.uniqueId, "beast_leap", 0)
        player.playSound(player.location, Sound.ENTITY_CAT_HISS, 0.8f, 0.8f)
    }

    override fun onTick(player: Player) {
        playing += player.uniqueId
        if (player.ticksLived % 200 == 0) prey.values.removeIf { it.until < Bukkit.getCurrentTick() }
    }

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager != player) return
        val target = event.entity as? LivingEntity ?: return
        if (player.vehicle == null) event.damage *= 1 - passive(player, "foot-penalty", 0.1)
        if (!has(player, "war_horse")) return
        val horse = context.services.mounts.mount(player) ?: return
        val now = Bukkit.getCurrentTick()
        if (horse.world != target.world || horse.location.distanceSquared(target.location) > 36 || (nextKick[player.uniqueId] ?: 0) > now) return
        nextKick[player.uniqueId] = now + 20
        context.services.damage.deal(player, target, passive(player, "war-horse-damage", 2.0), direct = horse)
        target.world.spawnParticle(Particle.CLOUD, target.location.add(0.0, 0.5, 0.0), 6, 0.2, 0.2, 0.2, 0.02)
        horse.world.playSound(horse.location, Sound.ENTITY_HORSE_ANGRY, 1f, 1f)
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        if (player.vehicle != null) event.damage *= 1 - passive(player, "mounted-reduction", 0.15)
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.beastmaster.shout.kill")
    }

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
        nextKick.remove(player.uniqueId)
        Pack.dismiss(player)
    }

    override fun onDeselect(player: Player) {
        onQuit(player)
        context.services.mounts.dismiss(player)
    }

    companion object {
        val SAVANNA = MountSpec("savanna", Horse.Color.CHESTNUT, Horse.Style.WHITE_DOTS, "classes.beastmaster.horse")
    }
}
