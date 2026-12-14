package lineage.px.bosses.weather

import lineage.px.bosses.core.Boss
import org.bukkit.entity.LivingEntity

// Weather Report is stronger while it rains: his hits carry +10% and he takes 30% less.
object Sky {
    fun raining(boss: Boss): Boolean = boss.body.world.hasStorm()

    fun hit(boss: Boss, target: LivingEntity, amount: Double): Boolean =
        boss.hit(target, if (raining(boss)) amount * 1.1 else amount)
}
