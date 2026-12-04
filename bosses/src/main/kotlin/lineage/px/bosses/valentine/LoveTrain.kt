package lineage.px.bosses.valentine

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Fx
import org.bukkit.Color
import org.bukkit.Sound
import org.bukkit.damage.DamageType
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageEvent

// Love Train: 12 seconds on, 8 off. While it runs he takes a fifth of the damage, and half of each hit
// comes back to the attacker as misfortune. The light around him shows when it's up.
object LoveTrain {
    private const val ON = 240
    private const val OFF = 160

    fun start(boss: Boss) {
        boss.shout("love_train", 64.0)
        boss.flags["train_until"] = boss.now + ON
        boss.body.world.playSound(boss.body.location, Sound.BLOCK_BEACON_POWER_SELECT, 1.5f, 0.6f)
    }

    fun active(boss: Boss): Boolean = boss.now < (boss.flags["train_until"] as? Int ?: 0)

    fun tick(boss: Boss) {
        val until = boss.flags["train_until"] as? Int ?: return
        if (boss.now == until) boss.title("train_off")
        if (boss.now >= until + OFF) start(boss)
        if (active(boss) && boss.now % 4 == 0) {
            Fx.dust(Fx.ring(boss.body.location.add(0.0, 0.2, 0.0), 1.3, 18), Color.fromRGB(255, 250, 200), 1.2f)
            Fx.dust(Fx.ring(boss.body.location.add(0.0, 2.2, 0.0), 0.8, 12), Color.fromRGB(255, 250, 200), 1f)
        }
    }

    fun redirect(boss: Boss, event: EntityDamageEvent, attacker: Player?) {
        if (!active(boss)) return
        val original = event.damage
        event.damage = original * 0.2
        if (attacker != null && attacker.location.distance(boss.body.location) < 48) boss.hit(attacker, original * 0.5, DamageType.MAGIC)
    }
}
