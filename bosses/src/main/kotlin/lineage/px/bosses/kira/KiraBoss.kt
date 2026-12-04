package lineage.px.bosses.kira

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.BossDef
import lineage.px.bosses.core.Move
import net.kyori.adventure.bossbar.BossBar
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.entity.Mannequin
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.LeatherArmorMeta
import java.util.UUID

// Yoshikage Kira and Killer Queen: bombs under your feet and Sheer Heart Attack hunting you.
// The first time he should die, Bites the Dust sends everyone back a few seconds and he gets back up.
class KiraBoss : BossDef("kira") {
    override val stand = "stand_killer_queen"
    override val color = BossBar.Color.PINK
    override val melee = 6.0

    private val history = HashMap<UUID, ArrayDeque<Location>>()

    override fun moves(): List<Move> = listOf(TouchBomb(), BombField(), SheerHeartAttack())

    override fun equip(body: Mannequin) {
        body.equipment.setChestplate(ItemStack(Material.LEATHER_CHESTPLATE).apply {
            editMeta(LeatherArmorMeta::class.java) { it.setColor(Color.fromRGB(120, 60, 140)) }
        })
    }

    override fun onSpawn(boss: Boss) = boss.shout("spawn")

    override fun onTick(boss: Boss) {
        if (boss.now % 20 != 0) return
        boss.nearby(40.0).forEach {
            val trail = history.getOrPut(it.uniqueId) { ArrayDeque() }
            trail.addLast(it.location)
            if (trail.size > 5) trail.removeFirst()
        }
    }

    override fun onLethal(boss: Boss, event: EntityDamageEvent): Boolean {
        if (boss.flags.containsKey("bitten")) return false
        boss.flags["bitten"] = true
        BitesTheDust.trigger(boss, history)
        return true
    }

    override fun onRemove(boss: Boss) = history.clear()
}
