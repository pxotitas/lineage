package lineage.px.core

import lineage.px.core.ability.Cooldowns
import lineage.px.core.combat.AbilityDamage
import lineage.px.core.combat.Bleed
import lineage.px.core.locale.Messages
import lineage.px.core.model.StandFollower
import lineage.px.core.mount.GoldenRotation
import lineage.px.core.mount.MountService
import lineage.px.core.projectile.Shots
import lineage.px.core.status.StatusManager
import lineage.px.core.timestop.TimeStopEngine
import lineage.px.core.vfx.VfxKit
import org.bukkit.plugin.Plugin

class Services(
    val plugin: Plugin,
    val damage: AbilityDamage,
    val status: StatusManager,
    val timeStop: TimeStopEngine,
    val vfx: VfxKit,
    val stands: StandFollower,
    val shots: Shots,
    val bleed: Bleed,
    val messages: Messages,
    val cooldowns: Cooldowns,
    val mounts: MountService,
    val rotation: GoldenRotation,
)
