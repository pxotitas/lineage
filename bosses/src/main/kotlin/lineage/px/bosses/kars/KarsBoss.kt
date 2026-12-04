package lineage.px.bosses.kars

import lineage.px.bosses.core.Boss
import lineage.px.bosses.core.BossDef
import lineage.px.bosses.core.Move
import net.kyori.adventure.bossbar.BossBar
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.entity.Mannequin
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.inventory.ItemStack

// Kars, the Ultimate Lifeform. Light blades from his arms; at half health he becomes perfect and starts flying.
// Hamon hurts him twice as much, and the sun burns him.
class KarsBoss : BossDef("kars") {
    override val stand: String? = null
    override val color = BossBar.Color.WHITE
    override val speed = 0.3
    override val melee = 8.0

    override fun moves(): List<Move> = listOf(LightBlades(), BladeDash(), FeatherDive())

    override fun equip(body: Mannequin) {
        body.equipment.setItemInMainHand(ItemStack(Material.IRON_SWORD))
        body.equipment.setItemInOffHand(ItemStack(Material.IRON_SWORD))
    }

    override fun onPhase(boss: Boss, phase: Int) {
        boss.shout("ultimate")
        boss.heal(boss.maxHealth * 0.15)
        boss.body.equipment.setChestplate(ItemStack(Material.ELYTRA))
        boss.body.world.spawnParticle(Particle.END_ROD, boss.body.location.add(0.0, 1.0, 0.0), 80, 0.6, 1.0, 0.6, 0.15)
        boss.body.world.playSound(boss.body.location, Sound.ENTITY_PHANTOM_FLAP, 1.5f, 0.6f)
    }

    override fun onTick(boss: Boss) {
        val body = boss.body
        if (boss.now % 40 == 0 && boss.phase >= 1) boss.heal(boss.maxHealth * 0.01)
        if (boss.now % 20 == 0 && body.world.isDayTime && body.location.block.lightFromSky >= 15 && !body.world.hasStorm()) {
            body.fireTicks = 40
            body.damage(boss.maxHealth * 0.01)
        }
    }

    override fun onHurt(boss: Boss, event: EntityDamageEvent, attacker: Player?) {
        if (attacker != null && boss.ctx.api.lineageOf(attacker) == "hamon") event.damage *= 2.0
    }
}
