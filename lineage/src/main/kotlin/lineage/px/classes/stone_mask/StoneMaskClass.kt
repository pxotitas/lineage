package lineage.px.classes.stone_mask

import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import lineage.px.core.vfx.Rig
import org.bukkit.Material
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// A vampire made by the Stone Mask: drains blood, freezes flesh, fires pressurised eye fluids. The sun burns them
// unless their head is covered. The mask itself sits on their face (other players see it; they don't).
class StoneMaskClass : LineageClass("stone_mask") {
    override val icon: Material = Material.CARVED_PUMPKIN

    private val masks = HashMap<UUID, Rig>()
    val servants = Servants()

    override val abilities: List<Ability> = listOf(BloodDrain(), FreezeTouch(), StingyEyes(), WallClimb(), Zombify(this))

    override fun huntXpMultiplier(player: Player): Double = passive(player, "hunt", 1.0)

    override fun onTick(player: Player) {
        if (masks[player.uniqueId]?.valid != true && !player.isDead) {
            masks.remove(player.uniqueId)?.let { context.services.vfx.rigs.detach(it) }
            masks[player.uniqueId] = context.services.vfx.rigs.attach(StoneMaskRig.SPEC, player, head = true)
        }
        if (player.ticksLived % 20 != 0) return
        val world = player.world
        val exposed = world.isDayTime && !world.hasStorm() && player.location.block.lightFromSky >= 15 && !player.isInWater
        if (exposed && player.equipment.getItem(EquipmentSlot.HEAD).isEmpty && !has(player, "ultimate_being")) {
            player.fireTicks = maxOf(player.fireTicks, 40)
        }
        if (!world.isDayTime) player.addPotionEffect(PotionEffect(PotionEffectType.REGENERATION, 30, passive(player, "night-regen-level", 0.0).toInt(), true, false, true))
        if (!world.isDayTime) player.addPotionEffect(PotionEffect(PotionEffectType.NIGHT_VISION, 400, 0, true, false, false))
    }

    override fun listeners(): List<Listener> = listOf(ServantListener(servants))

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.stone_mask.shout.kill")
    }

    private fun removeMask(player: Player) {
        masks.remove(player.uniqueId)?.let { context.services.vfx.rigs.detach(it) }
    }

    override fun onQuit(player: Player) {
        removeMask(player)
        servants.dismiss(player)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    override fun onDeath(player: Player) = removeMask(player)
}
