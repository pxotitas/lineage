package lineage.px.classes.crazy_diamond

import lineage.px.classes.common.Barrage
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.lineage.LineageClass
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.attribute.Attribute
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Josuke Higashikata. Crazy Diamond fixes everything except its own user.
class CrazyDiamondClass : LineageClass("crazy_diamond") {
    override val icon: Material = Material.DIAMOND

    private val memory = BlockMemory()
    private val pompadourReady = HashMap<UUID, Int>()

    override val abilities: List<Ability> = listOf(
        Barrage("dorarara", STAND, "classes.crazy_diamond.shout.dora", AbilitySlot.PRIMARY_1),
        Restore(memory),
        Fragment(),
        Fix(),
        AngeloRock(),
    )

    override fun listeners(): List<Listener> = listOf(memory)

    // Pompadour: dropping under 30% health sets Josuke off for a few seconds, on a long cooldown.
    override fun onDamaged(player: Player, event: EntityDamageEvent) {
        val max = player.getAttribute(Attribute.MAX_HEALTH)?.value ?: 20.0
        if (player.health - event.finalDamage >= max * passive(player, "fury-threshold", 0.3)) return
        val now = Bukkit.getCurrentTick()
        if ((pompadourReady[player.uniqueId] ?: 0) > now) return
        pompadourReady[player.uniqueId] = now + (passive(player, "fury-cooldown", 60.0) * 20).toInt()
        player.addPotionEffect(PotionEffect(PotionEffectType.STRENGTH, (passive(player, "fury-duration", 5.0) * 20).toInt(),
            passive(player, "fury-level", 0.0).toInt(), true, true, true))
        player.world.spawnParticle(Particle.ANGRY_VILLAGER, player.location.add(0.0, 2.0, 0.0), 4, 0.3, 0.2, 0.3, 0.0)
        context.services.messages.actionBar(player, "classes.crazy_diamond.shout.hair")
    }

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.crazy_diamond.shout.kill")
    }

    override fun onQuit(player: Player) {
        pompadourReady.remove(player.uniqueId)
    }

    companion object {
        const val STAND = "stand_crazy_diamond"
    }
}
