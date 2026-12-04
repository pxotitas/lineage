package lineage.px.core.corpse

import lineage.px.core.combatlog.CombatTag
import lineage.px.core.data.PlayerDataStore
import lineage.px.core.lineage.ClassService
import lineage.px.core.locale.Messages
import lineage.px.core.mount.MountService
import lineage.px.core.tree.StatKind
import lineage.px.core.tree.TreeService
import org.bukkit.Bukkit
import org.bukkit.NamespacedKey
import org.bukkit.Particle
import org.bukkit.attribute.Attribute
import org.bukkit.attribute.AttributeModifier
import org.bukkit.entity.Player
import org.bukkit.inventory.EquipmentSlotGroup
import org.bukkit.inventory.ItemStack
import org.bukkit.plugin.Plugin
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import java.util.UUID

// Who carries which parts, and what that's worth. Bonuses only count for the Steel Ball Run lineages in corpse.yml,
// but anyone can carry (and steal) a part. Copies that don't match the registry are removed on sight.
class CorpseService(
    private val plugin: Plugin,
    private val config: () -> CorpseConfig,
    val items: CorpseItems,
    val registry: CorpseRegistry,
    private val data: PlayerDataStore,
    private val classes: ClassService,
    private val tree: TreeService,
    private val mounts: MountService,
    private val tag: CombatTag,
    private val messages: Messages,
) {
    private val held = HashMap<UUID, Set<CorpsePart>>()
    private val horseKey = NamespacedKey(plugin, "corpse_legs")

    init {
        plugin.server.scheduler.runTaskTimer(plugin, Runnable { plugin.server.onlinePlayers.forEach(::scan) }, 40L, 40L)
        plugin.server.scheduler.runTaskTimer(plugin, Runnable { plugin.server.onlinePlayers.forEach(::tick) }, 20L, 20L)
    }

    fun parts(player: Player): Set<CorpsePart> = held[player.uniqueId].orEmpty()

    private fun counts(player: Player): Boolean = classes.current(player)?.id in config().classes

    fun full(player: Player): Boolean = counts(player) && parts(player).size == CorpsePart.entries.size

    fun stat(player: Player, kind: StatKind): Double {
        if (!counts(player)) return 0.0
        val parts = parts(player)
        val c = config()
        return when (kind) {
            StatKind.MAX_HEALTH -> parts.size * c.perPartHealth
            StatKind.COOLDOWN_REDUCTION -> parts.size * c.perPartCooldown
            StatKind.TENACITY -> if (CorpsePart.SPINE in parts) c.spineTenacity else 0.0
            else -> 0.0
        }
    }

    fun xpMultiplier(player: Player): Double {
        if (!counts(player)) return 1.0
        return 1 + parts(player).size * config().perPartXp + if (full(player)) config().fullXp else 0.0
    }

    fun damageMultiplier(player: Player): Double = if (full(player)) 1 + config().fullDamage else 1.0

    fun rotationBoost(player: Player): Double = if (full(player)) 1 + config().fullRotation else 1.0

    // Hands out a part that isn't in the world yet. Used by the API (bosses) and debug.
    fun award(player: Player, part: CorpsePart? = null): Boolean {
        val chosen = part ?: registry.available(config().onePerServer).randomOrNull() ?: return false
        if (config().onePerServer && chosen !in registry.available(true)) return false
        val item = items.make(chosen, registry.issue(chosen), player)
        player.inventory.addItem(item).values.forEach { player.world.dropItemNaturally(player.location, it) }
        scan(player)
        return true
    }

    fun newPart(viewer: Player?): ItemStack? {
        val part = registry.available(config().onePerServer).randomOrNull() ?: return null
        return items.make(part, registry.issue(part), viewer)
    }

    fun scan(player: Player) {
        val found = HashSet<CorpsePart>()
        val seen = HashSet<UUID>()
        val inventory = player.inventory
        for (slot in 0 until inventory.size) {
            val (part, id) = items.read(inventory.getItem(slot)) ?: continue
            if (!registry.valid(part, id, config().onePerServer) || !seen.add(id)) {
                inventory.setItem(slot, null)
                continue
            }
            found += part
        }
        val before = held.put(player.uniqueId, found).orEmpty()
        if (before == found) return
        tree.refresh(player)
        if (found.isNotEmpty() && "corpse_chosen" !in data[player].unlocks) {
            data[player].unlocks += "corpse_chosen"
            messages.send(player, "corpse.chosen")
        }
        if (full(player) && before.size < CorpsePart.entries.size) {
            messages.send(player, "corpse.full")
            if (classes.current(player)?.id == "d4c" && data[player].unlocks.add("love_train")) messages.send(player, "corpse.love-train")
        }
    }

    private fun tick(player: Player) {
        val parts = parts(player)
        legs(player, counts(player) && CorpsePart.LEGS in parts)
        if (parts.isEmpty() || !counts(player)) return
        if (CorpsePart.HEART in parts && !tag.tagged(player)) {
            player.addPotionEffect(PotionEffect(PotionEffectType.REGENERATION, 30, config().heartRegenLevel, true, false, true))
        }
        if (CorpsePart.EYES in parts) {
            Bukkit.getOnlinePlayers().filter { it != player && it.world == player.world && parts(it).isNotEmpty() && it.location.distanceSquared(player.location) < 64 * 64 }.forEach {
                player.spawnParticle(Particle.END_ROD, it.location.add(0.0, 2.6, 0.0), 6, 0.1, 0.3, 0.1, 0.0)
            }
        }
    }

    private fun legs(player: Player, active: Boolean) {
        val horse = mounts.mount(player) ?: return
        val instance = horse.getAttribute(Attribute.MOVEMENT_SPEED) ?: return
        val current = instance.getModifier(horseKey)
        if (active && current == null) instance.addTransientModifier(AttributeModifier(horseKey, config().legsMountSpeed, AttributeModifier.Operation.ADD_SCALAR, EquipmentSlotGroup.ANY))
        if (!active && current != null) instance.removeModifier(current)
    }

    fun forget(player: Player) {
        held.remove(player.uniqueId)
    }
}
