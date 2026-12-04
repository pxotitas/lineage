package lineage.px.classes.king_crimson

import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import lineage.px.core.vfx.Rig
import net.kyori.adventure.text.Component
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.attribute.Attribute
import org.bukkit.attribute.AttributeModifier
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.inventory.EquipmentSlotGroup
import java.util.UUID

// Diavolo and King Crimson. The FORM bind swaps to Doppio: faster, weaker, and Epitaph shows on his forehead.
class KingCrimsonClass : LineageClass("king_crimson") {
    override val icon: Material = Material.RED_DYE

    private val doppio = HashSet<UUID>()
    private val faces = HashMap<UUID, Rig>()
    val epitaphUntil = HashMap<UUID, Int>()
    val erasedUntil = HashMap<UUID, Int>()
    val eraseBonusUntil = HashMap<UUID, Int>()

    private val epitaph = Epitaph(this)
    private val toggle = ToggleDoppio(this)
    private val blood = BloodBlind()
    private val diavoloSet = listOf(Chop(), epitaph, DonutPunch(), blood, TimeErase(this), toggle)
    private val doppioSet = listOf(QuickSlash(), epitaph, ArmOfKingCrimson(), blood, toggle)

    override val abilities: List<Ability> = diavoloSet
    override val variants: List<Ability> = listOf(doppioSet[0], doppioSet[2])

    fun isDoppio(player: Player): Boolean = player.uniqueId in doppio

    override fun activeAbilities(player: Player): List<Ability> = if (isDoppio(player)) doppioSet else diavoloSet

    fun toggleDoppio(player: Player): Boolean {
        val now = if (doppio.remove(player.uniqueId)) false else doppio.add(player.uniqueId)
        speed(player, if (now) passive(player, "doppio-speed", 0.15) else 0.0)
        if (!now) hideFace(player)
        return now
    }

    fun showEpitaphFace(player: Player, ticks: Int) {
        if (!isDoppio(player)) return
        hideFace(player)
        faces[player.uniqueId] = context.services.vfx.rigs.attach(EpitaphFaceRig.SPEC, player, head = true)
        context.services.plugin.server.scheduler.runTaskLater(context.services.plugin, Runnable { hideFace(player) }, ticks.toLong())
    }

    private fun hideFace(player: Player) {
        faces.remove(player.uniqueId)?.let { context.services.vfx.rigs.detach(it) }
    }

    private fun speed(player: Player, amount: Double) {
        val instance = player.getAttribute(Attribute.MOVEMENT_SPEED) ?: return
        val key = NamespacedKey(context.services.plugin, "doppio_speed")
        instance.getModifier(key)?.let(instance::removeModifier)
        if (amount > 0) instance.addTransientModifier(AttributeModifier(key, amount, AttributeModifier.Operation.ADD_SCALAR, EquipmentSlotGroup.ANY))
    }

    override fun damageMultiplier(player: Player, target: LivingEntity): Double {
        var multiplier = if (isDoppio(player)) passive(player, "doppio-damage", 0.8) else 1.0
        if ((eraseBonusUntil[player.uniqueId] ?: 0) > Bukkit.getCurrentTick()) multiplier *= 1 + passive(player, "erase-bonus", 0.5)
        return multiplier
    }

    override fun huntXpMultiplier(player: Player): Double = if (has(player, "predator")) passive(player, "hunt", 0.75) else 0.0

    override fun hud(player: Player): Component? =
        if (isDoppio(player)) context.services.messages.text(player, "classes.king_crimson.hud-doppio") else null

    override fun listeners() = listOf(EpitaphListener(this))

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.king_crimson.shout.kill")
    }

    override fun onQuit(player: Player) {
        if (doppio.remove(player.uniqueId)) speed(player, 0.0)
        hideFace(player)
        TimeErase.reveal(context.services.plugin, player)
        epitaphUntil.remove(player.uniqueId)
        erasedUntil.remove(player.uniqueId)
        eraseBonusUntil.remove(player.uniqueId)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    override fun onDeath(player: Player) = hideFace(player)

    companion object {
        const val STAND = "stand_king_crimson"
    }
}
