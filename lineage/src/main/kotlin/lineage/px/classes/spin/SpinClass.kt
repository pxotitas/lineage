package lineage.px.classes.spin

import lineage.px.classes.common.SummonSteed
import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import lineage.px.core.mount.MountSpec
import net.kyori.adventure.text.Component
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.NamespacedKey
import org.bukkit.attribute.Attribute
import org.bukkit.attribute.AttributeModifier
import org.bukkit.entity.Horse
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.inventory.EquipmentSlotGroup
import java.util.UUID

// Johnny Joestar and Tusk. Nails fired with the Spin; each Act (unlocked in the tree) opens a new move.
// Off the horse Johnny drags himself along; on Slow Dancer he fills the Golden Rotation.
class SpinClass : LineageClass("spin") {
    override val icon: Material = Material.PRISMARINE_SHARD

    private val nails = HashMap<UUID, Int>()
    private val reloadAt = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(
        NailShot(this),
        GoldenHole(this),
        Wormhole(this),
        SummonSteed("slow_dancer", SLOW_DANCER),
        InfiniteRotation(this),
    )

    fun act(player: Player): Int = when {
        has(player, "act_4") -> 4
        has(player, "act_3") -> 3
        has(player, "act_2") -> 2
        else -> 1
    }

    fun maxNails(player: Player): Int = passive(player, "nails", 10.0).toInt()

    fun nails(player: Player): Int = nails[player.uniqueId] ?: maxNails(player)

    fun spend(player: Player, amount: Int): Boolean {
        if (nails(player) < amount) return false
        nails[player.uniqueId] = nails(player) - amount
        reloadAt[player.uniqueId] = Bukkit.getCurrentTick() + (passive(player, "regrow", 2.0) * 20).toInt()
        return true
    }

    override fun damageMultiplier(player: Player, target: LivingEntity): Double =
        if (context.services.mounts.riding(player) != null) 1 + passive(player, "mounted-bonus", 0.15) else 1.0

    override fun onTick(player: Player) {
        val now = Bukkit.getCurrentTick()
        if (nails(player) < maxNails(player) && (reloadAt[player.uniqueId] ?: 0) <= now) {
            nails[player.uniqueId] = nails(player) + 1
            reloadAt[player.uniqueId] = now + (passive(player, "regrow", 2.0) * 20).toInt()
        }
        context.services.rotation.ride(player, passive(player, "rotation-per-block", 0.6))
        if (player.ticksLived % 10 == 0) crawl(player, context.services.mounts.riding(player) == null && !has(player, "walk_again"))
    }

    private fun crawl(player: Player, slow: Boolean) {
        val instance = player.getAttribute(Attribute.MOVEMENT_SPEED) ?: return
        val key = NamespacedKey(context.services.plugin, "johnny_legs")
        val current = instance.getModifier(key)
        if (slow && current == null) instance.addTransientModifier(AttributeModifier(key, -passive(player, "crawl", 0.15), AttributeModifier.Operation.ADD_SCALAR, EquipmentSlotGroup.ANY))
        if (!slow && current != null) instance.removeModifier(current)
    }

    override fun hud(player: Player): Component? = context.services.messages.text(player, "classes.spin.hud",
        "act" to act(player).toString(), "ammo" to nails(player).toString(), "max" to maxNails(player).toString(),
        "rotation" to context.services.rotation.charge(player).toInt().toString())

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.spin.shout.kill")
    }

    override fun onQuit(player: Player) {
        nails.remove(player.uniqueId)
        reloadAt.remove(player.uniqueId)
        crawl(player, false)
        context.services.rotation.forget(player)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    companion object {
        val SLOW_DANCER = MountSpec("slow_dancer", Horse.Color.WHITE, Horse.Style.WHITE_DOTS, "classes.spin.horse")
    }
}
