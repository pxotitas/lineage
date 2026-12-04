package lineage.px.core.status

enum class StatusType(val hard: Boolean, val blocksMove: Boolean, val blocksCast: Boolean, val blocksAttack: Boolean) {
    STUN(hard = true, blocksMove = true, blocksCast = true, blocksAttack = true),
    ROOT(hard = true, blocksMove = true, blocksCast = false, blocksAttack = false),
    GRAB(hard = true, blocksMove = true, blocksCast = true, blocksAttack = true),
    TIME_STOP(hard = true, blocksMove = true, blocksCast = true, blocksAttack = true),
    SLOW(hard = false, blocksMove = false, blocksCast = false, blocksAttack = false),
    SILENCE(hard = false, blocksMove = false, blocksCast = true, blocksAttack = false),

    // Cannot regain health from any source while it lasts.
    ANTI_HEAL(hard = false, blocksMove = false, blocksCast = false, blocksAttack = false),

    // Crushing weight (Echoes' 3 FREEZE): no jumping and pulled to the ground. Pair it with SLOW.
    HEAVY(hard = true, blocksMove = false, blocksCast = false, blocksAttack = false),

    // Heavy Weather's snails: no jumping and no attacking. Pair it with SLOW.
    SNAIL(hard = true, blocksMove = false, blocksCast = false, blocksAttack = true),
    ;

    val blocksJump: Boolean get() = blocksMove || this == HEAVY || this == SNAIL
}
