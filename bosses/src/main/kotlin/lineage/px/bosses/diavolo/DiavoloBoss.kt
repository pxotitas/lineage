package lineage.px.bosses.diavolo

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.BossDef
import lineage.px.bosses.core.Move
import net.kyori.adventure.bossbar.BossBar
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageEvent
import kotlin.random.Random

// Diavolo and King Crimson. He erases time: vanishes and lands behind you, and now and then a hit simply never happened.
// From half health the donut punch joins in.
class DiavoloBoss : BossDef("diavolo") {
    override val stand = "stand_king_crimson"
    override val color = BossBar.Color.RED
    override val melee = 7.0

    override fun moves(): List<Move> = listOf(Chop(), TimeErase(), DonutPunch())

    override fun onSpawn(boss: Boss) = boss.shout("spawn")

    override fun onPhase(boss: Boss, phase: Int) = boss.shout("phase1")

    override fun onHurt(boss: Boss, event: EntityDamageEvent, attacker: Player?) {
        if (attacker == null || !boss.ready("erase_hit") || Random.nextDouble() > 0.2) return
        boss.cooldown("erase_hit", 80)
        event.isCancelled = true
        val body = boss.body
        body.world.spawnParticle(Particle.DUST_COLOR_TRANSITION, body.location.add(0.0, 1.0, 0.0), 30, 0.5, 0.8, 0.5, 0.0,
            Particle.DustTransition(Color.RED, Color.BLACK, 1.2f))
        body.world.playSound(body.location, Sound.ENTITY_ILLUSIONER_MIRROR_MOVE, 1f, 0.7f)
        attacker.sendActionBar(boss.ctx.lang.text(attacker, "bosses.diavolo.shout.erased"))
    }
}
