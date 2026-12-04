package lineage.px.classes.echoes

import lineage.px.classes.common.Barrage
import lineage.px.core.ability.Ability
import lineage.px.core.ability.AbilitySlot
import lineage.px.core.lineage.LineageClass
import net.kyori.adventure.text.Component
import org.bukkit.Material
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import java.util.UUID

// Koichi Hirose. Echoes grows from Act 1 to Act 3 as the tree unlocks each Act; the FORM bind switches between them.
class EchoesClass : LineageClass("echoes") {
    override val icon: Material = Material.NOTE_BLOCK

    private val acts = HashMap<UUID, Int>()

    private val act1 = listOf<Ability>(SoundStick(), Echo(), Whisper())
    private val act2 = listOf<Ability>(Boing(), Sizzle(), Whoosh())
    private val act3 = listOf<Ability>(Barrage("shit_rush", STAND, "classes.echoes.shout.rush", AbilitySlot.PRIMARY_1), ThreeFreeze(), Sink())
    private val shared = listOf<Ability>(Sonar(), FreezeField(this), SwitchAct(this))

    override val abilities: List<Ability> = act1 + shared
    override val variants: List<Ability> = act2 + act3

    fun unlockedActs(player: Player): Int = when {
        has(player, "act_3") -> 3
        has(player, "act_2") -> 2
        else -> 1
    }

    fun act(player: Player): Int = (acts[player.uniqueId] ?: 1).coerceAtMost(unlockedActs(player))

    fun nextAct(player: Player): Int {
        val next = act(player) % unlockedActs(player) + 1
        acts[player.uniqueId] = next
        return next
    }

    override fun activeAbilities(player: Player): List<Ability> = when (act(player)) {
        3 -> act3 + shared
        2 -> act2 + shared
        else -> act1 + shared
    }

    override fun hud(player: Player): Component? =
        if (unlockedActs(player) > 1) context.services.messages.text(player, "classes.echoes.hud", "act" to act(player).toString()) else null

    override fun onKill(player: Player, victim: LivingEntity) {
        if (victim is Player) context.services.messages.actionBar(player, "classes.echoes.shout.kill")
    }

    override fun onQuit(player: Player) {
        acts.remove(player.uniqueId)
    }

    override fun onDeselect(player: Player) = onQuit(player)

    companion object {
        const val STAND = "stand_echoes"
    }
}
