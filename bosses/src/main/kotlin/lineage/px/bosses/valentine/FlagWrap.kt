package lineage.px.bosses.valentine

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.Move
import lineage.px.bosses.core.Steering
import org.bukkit.Color
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Player

// The flag wraps around whoever stays in the circle: stuck in place and hurt.
class FlagWrap : Move("flag_wrap", 180, range = 14.0) {
    override fun use(boss: Boss, target: Player) {
        val spot = Steering.ground(target.location)
        boss.busy(20)
        boss.circle(spot, 3.0, 22, Color.fromRGB(200, 40, 50)) {
            boss.around(spot, 3.0).forEach {
                boss.status(it, "ROOT", 30)
                boss.hit(it, 7.0)
            }
            spot.world.spawnParticle(Particle.DUST, spot.clone().add(0.0, 1.0, 0.0), 40, 1.2, 0.8, 1.2, 0.0, Particle.DustOptions(Color.WHITE, 1.2f))
            spot.world.playSound(spot, Sound.ITEM_ARMOR_EQUIP_LEATHER, 1.2f, 0.8f)
        }
    }
}
