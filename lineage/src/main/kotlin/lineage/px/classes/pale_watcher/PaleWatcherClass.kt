package lineage.px.classes.pale_watcher

import lineage.px.classes.common.Friends
import lineage.px.classes.common.MinionListener
import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import org.bukkit.Bukkit
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.World
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Pale Guardian. Loose (Solta) when nobody is watching: faster and hits harder. Firm (Firme) when watched: takes less damage.
// Her mark follows one target at a time.
class PaleWatcherClass : LineageClass("pale_watcher") {
    override val icon: Material = Material.PALE_OAK_LOG

    private class Mark(val target: UUID, val until: Int)

    private val playing = HashSet<UUID>()
    private val firm = HashSet<UUID>()
    private val marks = HashMap<UUID, Mark>()
    private val forms = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(PaleCut(this), WatchingEye(this), RootSnare(this), CreakingForm(this), CreakingHeart(this))

    override fun listeners(): List<Listener> = listOf(PaleWatcherListener(this), MinionListener)

    fun playing(player: Player): Boolean = player.uniqueId in playing

    fun markOf(player: Player): LivingEntity? {
        val mark = marks[player.uniqueId] ?: return null
        if (mark.until <= Bukkit.getCurrentTick()) return marks.remove(player.uniqueId).let { null }
        return Bukkit.getEntity(mark.target) as? LivingEntity
    }

    fun marked(player: Player, target: LivingEntity): Boolean = markOf(player)?.uniqueId == target.uniqueId

    fun mark(player: Player, target: LivingEntity, ticks: Int) {
        marks[player.uniqueId] = Mark(target.uniqueId, Bukkit.getCurrentTick() + ticks)
        target.addPotionEffect(PotionEffect(PotionEffectType.GLOWING, ticks, 0))
        target.world.spawnParticle(Particle.DUST, target.eyeLocation.add(0.0, 0.6, 0.0), 12, 0.3, 0.2, 0.3, Particle.DustOptions(Color.fromRGB(210, 205, 195), 1.4f))
        target.world.playSound(target.location, Sound.ENTITY_CREAKING_AMBIENT, 1f, 0.6f)
    }

    fun inForm(player: Player): Boolean = (forms[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()

    fun enterForm(player: Player, ticks: Int) {
        forms[player.uniqueId] = Bukkit.getCurrentTick() + ticks
        player.addPotionEffect(PotionEffect(PotionEffectType.INVISIBILITY, ticks, 0, true, false, false))
        player.addPotionEffect(PotionEffect(PotionEffectType.RESISTANCE, ticks, 1, true, false, true))
        val plugin = context.services.plugin
        val until = forms[player.uniqueId]
        plugin.server.scheduler.runTaskLater(plugin, Runnable {
            if (forms[player.uniqueId] != until || !player.isOnline) return@Runnable
            forms.remove(player.uniqueId)
            player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, param(player, "creaking_form", "exit-ticks", 2.0 * 20).toInt(), 1, true, false, true))
            player.world.spawnParticle(Particle.DUST, player.location.add(0.0, 1.0, 0.0), 20, 0.4, 0.8, 0.4, Particle.DustOptions(Color.fromRGB(190, 185, 175), 1.5f))
        }, ticks.toLong())
    }

    fun watched(player: Player): Boolean {
        val range = passive(player, "watch-range", 24.0)
        return Friends.foes(player, player.location, range).any { looking(it, player) }
    }

    private fun looking(viewer: LivingEntity, target: Player): Boolean {
        if (viewer is Player && viewer.gameMode == org.bukkit.GameMode.SPECTATOR) return false
        val eye = viewer.eyeLocation
        val to = target.eyeLocation.toVector().subtract(eye.toVector())
        if (to.lengthSquared() < 1.0E-4) return true
        return eye.direction.normalize().dot(to.normalize()) >= 0.85 && viewer.hasLineOfSight(target)
    }

    override fun damageMultiplier(player: Player, target: LivingEntity): Double {
        var multiplier = 1.0
        if (player.uniqueId !in firm) multiplier += passive(player, "loose-bonus", 0.15)
        if (marked(player, target)) {
            multiplier += param(player, "watching_eye", "mark-bonus", 0.25)
            if (has(player, "piercing_gaze")) multiplier += 0.25
        }
        return multiplier
    }

    override fun onAttack(player: Player, event: EntityDamageByEntityEvent) {
        if (event.damager != player) return
        if (inForm(player)) {
            event.isCancelled = true
            return
        }
        val target = event.entity as? LivingEntity ?: return
        event.damage = event.damage * damageMultiplier(player, target) + if (marked(player, target)) param(player, "watching_eye", "mark-flat", 2.0) else 0.0
    }

    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        if (player.uniqueId in firm) event.damage *= 1 - passive(player, "firm-reduction", 0.2)
    }

    override fun onTick(player: Player) {
        playing += player.uniqueId
        if (player.ticksLived % 5 != 0) return
        val was = player.uniqueId in firm
        val now = watched(player)
        if (now != was) {
            if (now) firm += player.uniqueId else firm -= player.uniqueId
            player.world.playSound(player.location, Sound.ENTITY_CREAKING_SWAY, 0.8f, if (now) 0.7f else 1.2f)
            player.world.spawnParticle(Particle.DUST, player.location.add(0.0, 1.0, 0.0), 14, 0.4, 0.7, 0.4, Particle.DustOptions(Color.fromRGB(200, 195, 185), 1.2f))
        }
        if (!now) player.addPotionEffect(PotionEffect(PotionEffectType.SPEED, 20, 0, true, false, false))
        val world = player.world
        if (world.environment != World.Environment.NORMAL) return
        if (!world.isDayTime) player.addPotionEffect(PotionEffect(PotionEffectType.STRENGTH, 40, 0, true, false, false))
        else if (!world.hasStorm() && player.location.block.lightFromSky >= 15) player.addPotionEffect(PotionEffect(PotionEffectType.WEAKNESS, 40, 0, true, false, false))
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        val mark = marks[player.uniqueId] ?: return
        if (mark.target != victim.uniqueId) return
        marks.remove(player.uniqueId)
        if (!has(player, "unblinking")) return
        val next = Friends.foes(player, victim.location, 20.0).filter { it != victim && !it.isDead }.minByOrNull { it.location.distanceSquared(victim.location) } ?: return
        mark(player, next, (param(player, "watching_eye", "seconds", 8.0) * 20).toInt())
    }

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
        firm.remove(player.uniqueId)
        marks.remove(player.uniqueId)
        forms.remove(player.uniqueId)
    }

    override fun onDeselect(player: Player) = onQuit(player)
}
