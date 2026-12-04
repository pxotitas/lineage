package lineage.px.classes.gyro

import lineage.px.classes.common.SummonSteed
import lineage.px.core.ability.Ability
import lineage.px.core.lineage.LineageClass
import lineage.px.core.mount.MountSpec
import net.kyori.adventure.text.Component
import org.bukkit.Material
import org.bukkit.entity.Horse
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player

// Gyro Zeppeli. The Spin through steel balls, Zeppeli medicine, and Valkyrie. Riding fills the Golden Rotation.
class GyroClass : LineageClass("gyro") {
    override val icon: Material = Material.SLIME_BALL

    override val abilities: List<Ability> = listOf(
        SteelBall(this),
        SpinHeal(),
        SpinShield(),
        SummonSteed("valkyrie", VALKYRIE),
        BallBreaker(this),
    )

    override fun onTick(player: Player) {
        context.services.rotation.ride(player, passive(player, "rotation-per-block", 0.6))
    }

    override fun hud(player: Player): Component? =
        context.services.messages.text(player, "classes.gyro.hud", "rotation" to context.services.rotation.charge(player).toInt().toString())

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.gyro.shout.kill")
    }

    override fun onQuit(player: Player) = context.services.rotation.forget(player)

    companion object {
        val VALKYRIE = MountSpec("valkyrie", Horse.Color.BROWN, Horse.Style.WHITE, "classes.gyro.horse")
    }
}
