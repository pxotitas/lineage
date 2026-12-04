package lineage.px.bosses.dio

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.BossDef
import lineage.px.bosses.core.Move
import net.kyori.adventure.bossbar.BossBar
import org.bukkit.Color
import org.bukkit.Material
import org.bukkit.entity.Mannequin
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.LeatherArmorMeta

// DIO and The World. Knives and MUDA rushes; from 60% he stops time, and below 25% the road roller comes down.
// The sun burns him: sunlight doubles the damage he takes.
class DioBoss : BossDef("dio") {
    override val stand = "stand_the_world"
    override val color = BossBar.Color.YELLOW
    override val phases = listOf(0.6, 0.25)
    override val speed = 0.3
    override val melee = 7.0

    override fun moves(): List<Move> = listOf(KnifeFan(), MudaRush(), ZaWarudo(), RoadRoller())

    override fun equip(body: Mannequin) {
        body.equipment.setChestplate(ItemStack(Material.LEATHER_CHESTPLATE).apply {
            editMeta(LeatherArmorMeta::class.java) { it.setColor(Color.fromRGB(230, 200, 60)) }
        })
    }

    override fun onSpawn(boss: Boss) = boss.shout("spawn")

    override fun onPhase(boss: Boss, phase: Int) = boss.shout(if (phase == 1) "phase1" else "phase2")

    override fun onHurt(boss: Boss, event: EntityDamageEvent, attacker: Player?) {
        val body = boss.body
        if (body.world.isDayTime && body.location.block.lightFromSky >= 15 && !body.world.hasStorm()) event.damage *= 2.0
    }
}
