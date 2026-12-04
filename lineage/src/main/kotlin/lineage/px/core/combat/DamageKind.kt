package lineage.px.core.combat

import org.bukkit.damage.DamageType

enum class DamageKind(val type: DamageType) {
    PHYSICAL(DamageType.PLAYER_ATTACK),
    PROJECTILE(DamageType.ARROW),
    MAGIC(DamageType.INDIRECT_MAGIC),
    FIRE(DamageType.IN_FIRE),
}
