package lineage.px.bosses.valentine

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

// Funny Valentine and D4C. He hops between dimensions and brings another Valentine back with him.
// Below 25% the Love Train arrives: while it runs, most damage misses him and the misfortune falls on whoever hit.
// The top damage dealer gets a Saint's Corpse part, if one is still out there.
class ValentineBoss : BossDef("valentine") {
    override val stand = "stand_d4c"
    override val color = BossBar.Color.BLUE
    override val phases = listOf(0.5, 0.25)
    override val special = "corpse_part"
    override val melee = 7.0

    private val clones = Clones()

    override fun moves(): List<Move> = listOf(Revolver(), FlagWrap(), DimensionHop(clones))

    override fun equip(body: Mannequin) {
        body.equipment.setChestplate(ItemStack(Material.LEATHER_CHESTPLATE).apply {
            editMeta(LeatherArmorMeta::class.java) { it.setColor(Color.fromRGB(40, 70, 160)) }
        })
    }

    override fun onSpawn(boss: Boss) = boss.shout("spawn")

    override fun onPhase(boss: Boss, phase: Int) {
        if (phase == 1) boss.shout("phase1") else LoveTrain.start(boss)
    }

    override fun onTick(boss: Boss) {
        clones.tick(boss)
        if (boss.phase >= 2) LoveTrain.tick(boss)
    }

    override fun onHurt(boss: Boss, event: EntityDamageEvent, attacker: Player?) = LoveTrain.redirect(boss, event, attacker)

    override fun onRemove(boss: Boss) = clones.clear()
}
