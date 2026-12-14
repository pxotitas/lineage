package lineage.px.classes.bard

import lineage.px.classes.common.Friends
import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Bard. Every note and every song builds Rhythm; each point of Rhythm makes the next songs a little bigger and longer.
class BardClass : LineageClass("bard") {
    override val icon: Material = Material.GOAT_HORN

    private class Beat(var count: Int, var until: Int)

    private val playing = HashSet<UUID>()
    private val beats = HashMap<UUID, Beat>()

    override val abilities: List<Ability> = listOf(SharpNote(this), WarHymn(this), Dissonance(this), Lullaby(this), Symphony(this))

    override fun listeners(): List<Listener> = listOf(BardListener(this))

    fun playing(player: Player): Boolean = player.uniqueId in playing

    fun rhythm(player: Player): Int {
        val beat = beats[player.uniqueId] ?: return 0
        return if (beat.until > Bukkit.getCurrentTick()) beat.count else 0
    }

    fun cap(player: Player): Int = if (solo(player)) 6 else 4

    fun addRhythm(player: Player) {
        val beat = beats.getOrPut(player.uniqueId) { Beat(0, 0) }
        val current = if (beat.until > Bukkit.getCurrentTick()) beat.count else 0
        beat.count = (current + 1).coerceAtMost(cap(player))
        beat.until = Bukkit.getCurrentTick() + (passive(player, "rhythm-seconds", 8.0) * 20).toInt()
    }

    fun scale(player: Player): Double = 1 + passive(player, "rhythm-bonus", 0.08) * rhythm(player)

    fun solo(player: Player): Boolean = has(player, "solo") && Friends.around(player, player.location, 10.0).none { it != player }

    fun crew(player: Player, center: Location, radius: Double): List<Player> = (Friends.around(player, center, radius) + player).distinct()

    fun foes(player: Player, center: Location, radius: Double): List<LivingEntity> = Friends.foes(player, center, radius)

    fun encore(player: Player, play: (Double) -> Unit) {
        play(1.0)
        if (!has(player, "encore")) return
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable { if (player.isOnline && !player.isDead) play(0.5) }, 60L)
    }

    override fun onTick(player: Player) {
        playing += player.uniqueId
        if (player.ticksLived % 20 == 0) player.addPotionEffect(PotionEffect(PotionEffectType.LUCK, 60, 1, true, false, false))
    }

    override fun hud(player: Player): Component? {
        val count = rhythm(player)
        if (count == 0) return null
        return Component.text("♪".repeat(count), NamedTextColor.LIGHT_PURPLE)
    }

    override fun onQuit(player: Player) {
        playing.remove(player.uniqueId)
        beats.remove(player.uniqueId)
    }

    override fun onDeselect(player: Player) = onQuit(player)
}
