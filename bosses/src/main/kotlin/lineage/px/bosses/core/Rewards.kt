package lineage.px.bosses.core

import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack
import kotlin.random.Random

// Shares the loot by damage: XP in proportion, each loot roll goes to a contributor weighted by damage,
// and the boss's special reward goes to whoever did the most. Below `min-share` you get nothing.
class Rewards(private val ctx: BossContext) {
    fun give(boss: Boss) {
        val total = boss.damage.values.sum()
        if (total <= 0) return
        val shares = boss.damage.mapNotNull { (id, dealt) -> Bukkit.getPlayer(id)?.let { it to dealt / total } }
        val eligible = shares.filter { it.second >= ctx.settings.minShare }
        shares.filter { it.second < ctx.settings.minShare }.forEach { ctx.lang.send(it.first, "bosses.reward.none") }
        if (eligible.isEmpty()) return
        val sum = eligible.sumOf { it.second }
        eligible.forEach { (player, share) ->
            val xp = (boss.entry.xp * share / sum).toInt().coerceAtLeast(1)
            ctx.api.giveXp(player, xp)
            ctx.lang.send(player, "bosses.reward.xp", "share" to "%.0f".format(share * 100), "xp" to xp.toString())
        }
        boss.entry.loot.forEach { loot ->
            if (Random.nextDouble() > loot.chance) return@forEach
            give(pick(eligible), ItemStack(loot.material, loot.amount))
        }
        special(boss, eligible.maxBy { it.second }.first)
    }

    private fun special(boss: Boss, top: Player) {
        when (boss.def.special) {
            "corpse_part" -> if (ctx.api.awardCorpsePart(top)) ctx.lang.send(top, "bosses.reward.corpse")
            "rebirth_star" -> ctx.api.item("rebirth_star", top)?.let {
                give(top, it)
                ctx.lang.send(top, "bosses.reward.star")
            }
            "stand_arrow" -> ctx.api.item("stand_arrow", top)?.let {
                give(top, it)
                ctx.lang.send(top, "bosses.reward.arrow")
            }
        }
    }

    private fun pick(eligible: List<Pair<Player, Double>>): Player {
        var roll = Random.nextDouble() * eligible.sumOf { it.second }
        return eligible.firstOrNull { roll -= it.second; roll <= 0 }?.first ?: eligible.last().first
    }

    private fun give(player: Player, item: ItemStack) {
        player.inventory.addItem(item).values.forEach { player.world.dropItemNaturally(player.location, it) }
    }
}
