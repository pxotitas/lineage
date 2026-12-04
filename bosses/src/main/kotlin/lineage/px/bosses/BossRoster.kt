package lineage.px.bosses

import lineage.px.bosses.core.BossDef
import lineage.px.bosses.diavolo.DiavoloBoss
import lineage.px.bosses.dio.DioBoss
import lineage.px.bosses.kars.KarsBoss
import lineage.px.bosses.kira.KiraBoss
import lineage.px.bosses.pucci.PucciBoss
import lineage.px.bosses.valentine.ValentineBoss

object BossRoster {
    fun create(): List<BossDef> = listOf(KarsBoss(), DioBoss(), KiraBoss(), DiavoloBoss(), PucciBoss(), ValentineBoss())
}
