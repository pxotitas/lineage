package lineage.px.bosses.fugo

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.BossDef
import lineage.px.bosses.core.Move
import net.kyori.adventure.bossbar.BossBar

// Pannacotta Fugo and Purple Haze: virus clouds that stack charges, and a late outbreak that hurts him too.
class FugoBoss : BossDef("fugo") {
    override val stand = "stand_purple_haze"
    override val color = BossBar.Color.PURPLE
    override val phases = listOf(0.5, 0.25)
    override val special = "stand_arrow"

    private val infection = Infection()

    override fun moves(): List<Move> = listOf(Fork(infection), Capsule(infection), Contagion(infection), ViralOutbreak(infection))

    override fun onSpawn(boss: Boss) = boss.shout("spawn")

    override fun onRemove(boss: Boss) = infection.clear()
}
