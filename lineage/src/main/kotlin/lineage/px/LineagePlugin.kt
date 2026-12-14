package lineage.px

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents
import lineage.px.api.LineageApi
import lineage.px.classes.Roster
import lineage.px.core.Services
import lineage.px.core.ability.AbilityCaster
import lineage.px.core.ability.Cooldowns
import lineage.px.core.binds.BindDispatcher
import lineage.px.core.binds.CombatMode
import lineage.px.core.binds.InputListener
import lineage.px.core.combat.AbilityDamage
import lineage.px.core.combat.Bleed
import lineage.px.core.combat.Duels
import lineage.px.core.combatlog.CombatLogListener
import lineage.px.core.combatlog.CombatTag
import lineage.px.core.command.DebugCommand
import lineage.px.core.command.LineageCommand
import lineage.px.core.config.ResourceYaml
import lineage.px.core.config.Settings
import lineage.px.core.corpse.CorpseConfig
import lineage.px.core.corpse.CorpseItems
import lineage.px.core.corpse.CorpseListener
import lineage.px.core.corpse.CorpsePart
import lineage.px.core.corpse.CorpseRegistry
import lineage.px.core.corpse.CorpseService
import lineage.px.core.data.PlayerDataStore
import lineage.px.core.hud.AbilityHud
import lineage.px.core.lineage.ClassContext
import lineage.px.core.lineage.ClassHookListener
import lineage.px.core.lineage.ClassParams
import lineage.px.core.lineage.ClassRegistry
import lineage.px.core.lineage.ClassService
import lineage.px.core.lineage.ClassSwitcher
import lineage.px.core.lineage.RebirthStar
import lineage.px.core.lineage.ParamStore
import lineage.px.core.locale.Messages
import lineage.px.core.menu.MenuKit
import lineage.px.core.menu.MenuListener
import lineage.px.core.model.ModelInstaller
import lineage.px.core.model.StandFollower
import lineage.px.core.mount.GoldenRotation
import lineage.px.core.mount.MountService
import lineage.px.core.progression.DamageLedger
import lineage.px.core.progression.FarmGuard
import lineage.px.core.progression.HuntLedger
import lineage.px.core.progression.HuntListener
import lineage.px.core.progression.Progression
import lineage.px.core.progression.XpListener
import lineage.px.core.progression.XpRules
import lineage.px.core.projectile.Shots
import lineage.px.core.status.StatusEnforcer
import lineage.px.core.status.StatusListener
import lineage.px.core.status.StatusManager
import lineage.px.core.tree.StatApplier
import lineage.px.core.tree.StatKind
import lineage.px.core.tree.TreeDef
import lineage.px.core.tree.TreeListener
import lineage.px.core.tree.TreeRules
import lineage.px.core.tree.TreeService
import lineage.px.core.timestop.TimeStopEngine
import lineage.px.core.timestop.TimeStopListener
import lineage.px.core.vfx.DisplayFx
import lineage.px.core.vfx.Rigs
import lineage.px.core.vfx.Telegraph
import lineage.px.core.vfx.Vfx
import lineage.px.core.vfx.VfxKit
import net.kyori.adventure.text.Component
import org.bukkit.Color
import org.bukkit.Location
import org.bukkit.entity.Entity
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack
import org.bukkit.util.Vector
import lineage.px.core.status.StatusType
import lineage.px.classes.gold_experience_requiem.GoldExperienceRequiemClass
import java.io.File
import org.bukkit.event.Listener
import org.bukkit.plugin.ServicePriority
import org.bukkit.plugin.java.JavaPlugin

class LineagePlugin : JavaPlugin(), LineageApi {
    private lateinit var settings: Settings
    private lateinit var treeRules: TreeRules
    private lateinit var xpRules: XpRules
    private lateinit var data: PlayerDataStore
    private lateinit var classService: ClassService
    private lateinit var rebirthStar: RebirthStar
    private lateinit var progression: Progression
    private lateinit var services: Services
    private lateinit var registry: ClassRegistry
    private lateinit var corpseConfig: CorpseConfig
    private lateinit var corpse: CorpseService

    override fun onEnable() {
        saveDefaultConfig()
        reloadSettings()
        ModelInstaller(this).install(BUNDLED_MODELS)

        data = PlayerDataStore(this)
        val messages = Messages(this) { data[it].locale }.also { it.load() }
        val status = StatusManager { settings }
        val damage = AbilityDamage { settings }
        val vfx = Vfx(this) { settings.vfxBudgetPerTick }
        val kit = VfxKit(vfx, Telegraph(vfx), DisplayFx(this), Rigs(this))
        val stands = StandFollower(this)
        val cooldowns = Cooldowns()
        val timeStop = TimeStopEngine(this, status)
        val shots = Shots(this).also { it.frozenAt = timeStop::frozenAt }
        val mounts = MountService(this, messages)
        services = Services(this, damage, status, timeStop, kit, stands, shots, Bleed(this, damage), messages, cooldowns, mounts, GoldenRotation(mounts))

        val tree = TreeService(data, StatApplier(this)) { treeRules }
        status.tenacity = { tree.stat(it, StatKind.TENACITY) }
        val params = ParamStore()
        registry = ClassRegistry(Roster.create())
        registry.all.forEach { lineage ->
            val yaml = ResourceYaml.load(this, "classes/${lineage.id}.yml", copy = false)
            val problems = mutableListOf<String>()
            tree.register(lineage.id, TreeDef.parse(yaml, problems))
            params[lineage.id] = ClassParams.from(yaml.getConfigurationSection("abilities"))
            problems.forEach { logger.warning("classes/${lineage.id}.yml: $it") }
        }
        registry.bind(ClassContext(services, tree, params, data))
        classService = ClassService(data, registry, tree, cooldowns)
        val combatTag = CombatTag({ settings }, messages)
        corpse = CorpseService(this, { corpseConfig }, CorpseItems(messages), CorpseRegistry(File(dataFolder, "corpse-state.yml")),
            data, classService, tree, mounts, combatTag, messages)
        tree.bonus = corpse::stat
        services.rotation.boost = corpse::rotationBoost
        damage.multiplier = { source, target ->
            Duels.multiplier(source, target) * corpse.damageMultiplier(source) * (classService.current(source)?.damageMultiplier(source, target) ?: 1.0)
        }

        timeStop.resistance = { player -> classService.current(player)?.let { (it.passive(player, "time-resist", 0.0) * 20).toInt() } ?: 0 }

        progression = Progression(data, classService, { settings }, messages).also { it.multiplier = corpse::xpMultiplier }
        val combat = CombatMode(data, messages)
        val caster = AbilityCaster(data, registry, params, services, tree, cooldowns, messages, listOf(status))
        AbilityHud(this, classService, cooldowns, messages, listOf(combatTag))
        StatusEnforcer(this, status)

        rebirthStar = RebirthStar(messages)
        val switcher = ClassSwitcher(classService, registry, data, rebirthStar)
        val menus = MenuKit(messages, data, registry, classService, switcher, tree, combat, progression::needed)
        val debug = DebugCommand(data, registry, classService, tree, progression, cooldowns)
        debug.extra["star"] = { player, _ -> player.inventory.addItem(rebirthStar.make(player)) }
        debug.extra["corpse"] = { player, args ->
            when (val arg = args.firstOrNull()) {
                "reset" -> corpse.registry.reset()
                "all" -> CorpsePart.entries.forEach { corpse.award(player, it) }
                null -> corpse.award(player)
                else -> CorpsePart.byKey(arg)?.let { corpse.award(player, it) } ?: player.sendMessage(Component.text("parts: ${CorpsePart.entries.joinToString { it.key }}"))
            }
        }
        lifecycleManager.registerEventHandler(LifecycleEvents.COMMANDS) { event ->
            event.registrar().register("lineage", "Lineage menu and commands", listOf("lin"), LineageCommand(menus, debug))
        }

        val listeners = mutableListOf<Listener>(
            data, stands, mounts, MenuListener(), TimeStopListener(timeStop), TreeListener(this, tree), StatusListener(status),
            InputListener(BindDispatcher(data, caster, combat)), ClassHookListener(this, classService),
            CombatLogListener(combatTag), FarmGuard(), XpListener(progression) { xpRules },
            HuntListener(classService, tree, progression, DamageLedger(), HuntLedger()) { settings.huntXp },
            CorpseListener(corpse) { corpseConfig },
        )
        registry.all.forEach { listeners += it.listeners() }
        listeners.forEach { server.pluginManager.registerEvents(it, this) }

        server.servicesManager.register(LineageApi::class.java, this, this, ServicePriority.Normal)
        server.onlinePlayers.forEach { tree.refresh(it) }
    }

    override fun onDisable() {
        if (::data.isInitialized) data.saveAll(server.onlinePlayers)
        if (::services.isInitialized) {
            server.onlinePlayers.forEach { player -> classService.current(player)?.onQuit(player) }
            services.stands.dismissAll()
            services.mounts.dismissAll()
            services.shots.clear()
            services.timeStop.clear()
            services.vfx.rigs.clear()
        }
    }

    private fun reloadSettings() {
        reloadConfig()
        settings = Settings.from(config)
        treeRules = TreeRules.from(ResourceYaml.load(this, "tree.yml"))
        xpRules = XpRules.from(config.getConfigurationSection("xp"))
        corpseConfig = CorpseConfig.from(ResourceYaml.load(this, "corpse.yml"))
    }

    override fun lineageOf(player: Player): String? = data[player].lineageId

    override fun level(player: Player): Int = data[player].level

    override fun giveXp(player: Player, amount: Int) = progression.give(player, amount)

    override fun hasUnlock(player: Player, id: String): Boolean = id in data[player].unlocks

    override fun unlock(player: Player, id: String) {
        data[player].unlocks += id
    }

    override fun awardCorpsePart(player: Player): Boolean = corpse.award(player)

    override fun locale(player: Player): String = services.messages.locale(player)

    override fun applyStatus(target: LivingEntity, status: String, ticks: Int, source: Entity?, magnitude: Double): Boolean {
        val type = StatusType.entries.firstOrNull { it.name.equals(status, true) } ?: return false
        return services.status.apply(target, type, ticks, source, magnitude) > 0
    }

    override fun clearStatus(target: LivingEntity, status: String?) =
        services.status.clear(target, status?.let { name -> StatusType.entries.firstOrNull { it.name.equals(name, true) } })

    override fun isControlled(entity: Entity): Boolean = services.status.isControlled(entity) || services.timeStop.isFrozen(entity)

    override fun telegraphCircle(center: Location, radius: Double, ticks: Int, color: Color, onDone: () -> Unit) =
        services.vfx.telegraph.circle(center, radius, ticks, color, onDone)

    override fun telegraphLine(from: Location, direction: Vector, length: Double, ticks: Int, color: Color, onDone: () -> Unit) =
        services.vfx.telegraph.line(from, direction, length, ticks, color, onDone)

    override fun telegraphCone(origin: Location, direction: Vector, length: Double, degrees: Double, ticks: Int, color: Color, onDone: () -> Unit) =
        services.vfx.telegraph.cone(origin, direction, length, degrees, ticks, color, onDone)

    override fun excludeFromXp(entity: Entity) = FarmGuard.mark(entity)

    override fun item(id: String, player: Player?): ItemStack? = when (id) {
        "rebirth_star" -> rebirthStar.make(player)
        "stand_arrow" -> registry.all.filterIsInstance<GoldExperienceRequiemClass>().firstOrNull()?.arrow?.make(player)
        else -> null
    }

    companion object {
        val BUNDLED_MODELS = listOf(
            "stand_the_world", "stand_star_platinum", "stand_king_crimson", "stand_killer_queen", "stand_crazy_diamond", "stand_d4c",
            "stand_echoes", "stand_magicians_red", "stand_purple_haze", "stand_soft_and_wet", "stand_soft_and_wet_go_beyond", "stand_the_hand", "stand_stone_free",
            "stand_gold_experience", "stand_gold_experience_requiem", "stand_c_moon", "stand_made_in_heaven", "stand_weather_report", "stand_mandom",
            "knife", "sheer_heart_attack", "steel_ball", "steel_ball_golden", "tusk_nail", "tusk_nail_golden",
        )
    }
}
