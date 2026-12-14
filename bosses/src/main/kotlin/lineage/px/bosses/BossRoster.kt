package lineage.px.bosses

import lineage.px.bosses.core.BossDef
import lineage.px.bosses.diavolo.DiavoloBoss
import lineage.px.bosses.diego.DiegoBoss
import lineage.px.bosses.dio.DioBoss
import lineage.px.bosses.fugo.FugoBoss
import lineage.px.bosses.kars.KarsBoss
import lineage.px.bosses.kira.KiraBoss
import lineage.px.bosses.pucci.PucciBoss
import lineage.px.bosses.ringo.RingoBoss
import lineage.px.bosses.valentine.ValentineBoss
import lineage.px.bosses.weather.WeatherBoss

object BossRoster {
    fun create(): List<BossDef> = listOf(KarsBoss(), DioBoss(), KiraBoss(), DiavoloBoss(), PucciBoss(), ValentineBoss(),
        RingoBoss(), DiegoBoss(), FugoBoss(), WeatherBoss())
}
