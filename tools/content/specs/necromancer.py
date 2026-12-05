ID = "necromancer"
HEADER = "# Necromancer. Keeper of Graves: undead ignore her until she hits them, hoe hits add scythe-damage, deaths within soul-range give a Soul (max-souls). Healing potions and Regeneration heal heal-weakness less. Cooldowns are seconds."
ABILITIES = """
passive: { scythe-damage: 3.0, soul-range: 12.0, max-souls: 5, heal-weakness: 0.5 }
soul_scythe: { cooldown: 5.0, range: 4.0, degrees: 120.0, damage: 5.0, lifesteal: 0.25 }
bone_spear: { cooldown: 12.0, windup: 0.3, range: 20.0, width: 0.4, damage: 6.0, slow: 1.5, shard-damage: 3.0 }
corpse_explosion: { cooldown: 18.0, range: 20.0, windup: 0.5, radius: 4.0, damage: 8.0, weakness: 4.0, self-scale: 0.5 }
raise_dead: { cooldown: 30.0, base: 2, max-extra: 3, duration: 20.0 }
soul_valley: { cooldown: 100.0, range: 20.0, radius: 7.0, windup: 1.0, duration: 8.0, interval: 1.0, damage: 3.0, risen-seconds: 15.0 }
"""
STATS = "[{ stat: max-health, add: -2 }]"
BRANCHES = [
    ("reap", "IRON_HOE", {"en": "Reaping", "pt": "Ceifa", "es": "Siega"}),
    ("bones", "BONE", {"en": "Bones", "pt": "Ossos", "es": "Huesos"}),
    ("souls", "SOUL_LANTERN", {"en": "Souls", "pt": "Almas", "es": "Almas"}),
]
NODES = {
    "reap": [
        N("scythe_damage", "IRON_HOE", "Sharp Scythe", "Foice Afiada", "Guadaña Afilada", A("soul_scythe", "damage", 0.5), max=3),
        N("scythe_range", "GOLDEN_HOE", "Long Reach", "Alcance Longo", "Alcance Largo", A("soul_scythe", "range", 0.5)),
        N("lifesteal", "GHAST_TEAR", "Soul Drinker", "Bebedora de Almas", "Bebedora de Almas", A("soul_scythe", "lifesteal", 0.05)),
        N("hoe_damage", "DIAMOND_HOE", "Grim Edge", "Fio Sombrio", "Filo Sombrío", A("passive", "scythe-damage", 0.5)),
        N("spear_damage", "BONE", "Heavy Spear", "Lança Pesada", "Lanza Pesada", A("bone_spear", "damage", 0.5)),
        N("scythe_cooldown", "CLOCK", "Quick Reap", "Ceifa Rápida", "Siega Rápida", A("soul_scythe", "cooldown", -0.5)),
        N("spear_slow", "COBWEB", "Pinning Spear", "Lança Prendedora", "Lanza Clavadora", A("bone_spear", "slow", 0.5)),
        N("scythe_damage_2", "NETHERITE_HOE", "Harvest", "Colheita", "Cosecha", A("soul_scythe", "damage", 0.5), requires=["scythe_damage"]),
        N("spear_cooldown", "COMPASS", "Quick Spear", "Lança Rápida", "Lanza Rápida", A("bone_spear", "cooldown", -1)),
        N("scythe_angle", "SOUL_CAMPFIRE", "Wide Sweep", "Varrida Larga", "Barrido Amplio", A("soul_scythe", "degrees", 20)),
        N("spear_width", "BONE_BLOCK", "Wide Spear", "Lança Larga", "Lanza Ancha", A("bone_spear", "width", 0.2)),
        N("shard_damage", "BONE_MEAL", "Sharp Shards", "Estilhaços Afiados", "Astillas Afiladas", A("bone_spear", "shard-damage", 1)),
        N("ossuary", "SKELETON_SKULL", "Ossuary", "Ossuário", "Osario"),
    ],
    "bones": [
        N("raise_duration", "SKELETON_SPAWN_EGG", "Restless Dead", "Mortos Inquietos", "Muertos Inquietos", A("raise_dead", "duration", 3), max=3),
        N("raise_cooldown", "CLOCK", "Quick Raise", "Erguer Rápido", "Alzar Rápido", A("raise_dead", "cooldown", -2)),
        N("corpse_damage", "TNT", "Volatile Corpse", "Cadáver Volátil", "Cadáver Volátil", A("corpse_explosion", "damage", 0.5)),
        N("corpse_radius", "FIRE_CHARGE", "Wide Blast", "Explosão Larga", "Explosión Amplia", A("corpse_explosion", "radius", 0.5)),
        N("corpse_weakness", "FERMENTED_SPIDER_EYE", "Rotten Blast", "Explosão Podre", "Explosión Podrida", A("corpse_explosion", "weakness", 2)),
        N("corpse_cooldown", "COMPASS", "Quick Blast", "Explosão Rápida", "Explosión Rápida", A("corpse_explosion", "cooldown", -1)),
        N("raise_base", "BOW", "Third Archer", "Terceiro Arqueiro", "Tercer Arquero", A("raise_dead", "base", 1)),
        N("raise_duration_2", "SKELETON_SKULL", "Undying", "Imorredouros", "Imperecederos", A("raise_dead", "duration", 3), requires=["raise_duration"]),
        N("corpse_self", "ROTTEN_FLESH", "Own Bones", "Próprios Ossos", "Huesos Propios", A("corpse_explosion", "self-scale", 0.15)),
        N("corpse_windup", "GUNPOWDER", "Short Fuse", "Pavio Curto", "Mecha Corta", A("corpse_explosion", "windup", -0.15)),
        N("corpse_range", "SPYGLASS", "Far Command", "Comando Distante", "Orden Lejana", A("corpse_explosion", "range", 4)),
        N("cooldowns", "AMETHYST_SHARD", "Old Rites", "Ritos Antigos", "Ritos Antiguos", S("cooldown-reduction", 3)),
        N("lady_of_the_dead", "WITHER_SKELETON_SKULL", "Lady of the Dead", "Senhora dos Mortos", "Señora de los Muertos"),
    ],
    "souls": [
        N("health", "APPLE", "Grave Vigor", "Vigor do Túmulo", "Vigor de la Tumba", S("max-health", 1), max=3),
        N("max_souls", "SOUL_LANTERN", "Soul Jar", "Jarro de Almas", "Jarra de Almas", A("passive", "max-souls", 1)),
        N("soul_range", "SOUL_TORCH", "Wide Harvest", "Colheita Larga", "Cosecha Amplia", A("passive", "soul-range", 4)),
        N("heal_weakness", "GLISTERING_MELON_SLICE", "Living Warmth", "Calor da Vida", "Calor de la Vida", A("passive", "heal-weakness", -0.15)),
        N("valley_damage", "SOUL_CAMPFIRE", "Burning Souls", "Almas Ardentes", "Almas Ardientes", A("soul_valley", "damage", 0.5)),
        N("valley_radius", "SOUL_SAND", "Wide Valley", "Vale Largo", "Valle Amplio", A("soul_valley", "radius", 1)),
        N("valley_duration", "CLOCK", "Long Valley", "Vale Longo", "Valle Largo", A("soul_valley", "duration", 2)),
        N("health_2", "GOLDEN_APPLE", "Deathless", "Sem Morte", "Sin Muerte", S("max-health", 1), requires=["health"]),
        N("armor", "CHAINMAIL_CHESTPLATE", "Bone Plates", "Placas de Osso", "Placas de Hueso", S("armor", 1)),
        N("risen_seconds", "WITHER_ROSE", "Long Return", "Volta Longa", "Regreso Largo", A("soul_valley", "risen-seconds", 5)),
        N("valley_cooldown", "RECOVERY_COMPASS", "Thin Grave", "Cova Rasa", "Tumba Rasa", A("soul_valley", "cooldown", -10)),
        N("max_extra", "SCULK", "Soul Bargain", "Barganha de Almas", "Trato de Almas", A("raise_dead", "max-extra", 1)),
        N("reaper", "NETHERITE_HOE", "Reaper", "Ceifadora", "Segadora"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Necromancer", "summary": "<gray>Keeper of the soul sand valleys. Gathers souls and raises the dead.",
           "abilities": names({"soul_scythe": "Soul Scythe", "bone_spear": "Bone Spear", "corpse_explosion": "Corpse Explosion", "raise_dead": "Raise Dead", "soul_valley": "Soul Valley"}),
           "shout": {"soul_valley": "<aqua><bold>Rise, all of you!", "kill": "<aqua>One more for the valley."},
           "descriptions": {"ossuary": "Bone Spear bursts into 3 shards where it stops.", "lady_of_the_dead": "Your servants are wither skeletons and last twice as long.",
                            "reaper": "Every enemy hit by Soul Scythe gives 1 Soul."}},
    "pt": {"name": "Necromancer", "summary": "<gray>Guardiã dos vales de areia das almas. Junta almas e ergue os mortos.",
           "abilities": names({"soul_scythe": "Foice das Almas", "bone_spear": "Lança de Osso", "corpse_explosion": "Explosão de Cadáver", "raise_dead": "Erguer Mortos", "soul_valley": "Vale das Almas"}),
           "shout": {"soul_valley": "<aqua><bold>Levantem, todos vocês!", "kill": "<aqua>Mais um pro vale."},
           "descriptions": {"ossuary": "A Lança de Osso estoura em 3 estilhaços quando para.", "lady_of_the_dead": "Os servos são esqueletos wither e duram o dobro.",
                            "reaper": "Cada inimigo atingido pela Foice das Almas dá 1 Alma."}},
    "es": {"name": "Necromancer", "summary": "<gray>Guardiana de los valles de arena de almas. Reúne almas y alza a los muertos.",
           "abilities": names({"soul_scythe": "Guadaña de Almas", "bone_spear": "Lanza de Hueso", "corpse_explosion": "Explosión de Cadáver", "raise_dead": "Alzar Muertos", "soul_valley": "Valle de Almas"}),
           "shout": {"soul_valley": "<aqua><bold>¡Levantaos, todos!", "kill": "<aqua>Uno más para el valle."},
           "descriptions": {"ossuary": "La Lanza de Hueso estalla en 3 astillas al detenerse.", "lady_of_the_dead": "Tus siervos son esqueletos wither y duran el doble.",
                            "reaper": "Cada enemigo golpeado por la Guadaña de Almas da 1 Alma."}},
}
PARAMS = {
    "en": {"scythe-damage": "scythe damage", "soul-range": "Soul range", "max-souls": "max Souls", "heal-weakness": "healing penalty", "degrees": "angle", "lifesteal": "lifesteal",
           "windup": "windup (s)", "width": "width", "slow": "slow (s)", "shard-damage": "shard damage", "weakness": "Weakness (s)", "self-scale": "blast without servant",
           "base": "skeletons", "max-extra": "extra skeletons from Souls", "interval": "interval (s)", "risen-seconds": "risen last (s)"},
    "pt": {"scythe-damage": "dano da foice", "soul-range": "alcance das Almas", "max-souls": "Almas máximas", "heal-weakness": "redução de cura", "degrees": "ângulo", "lifesteal": "roubo de vida",
           "windup": "preparo (s)", "width": "largura", "slow": "lentidão (s)", "shard-damage": "dano do estilhaço", "weakness": "Weakness (s)", "self-scale": "explosão sem servo",
           "base": "esqueletos", "max-extra": "esqueletos extras por Alma", "interval": "intervalo (s)", "risen-seconds": "duração dos erguidos (s)"},
    "es": {"scythe-damage": "daño de la guadaña", "soul-range": "alcance de las Almas", "max-souls": "Almas máximas", "heal-weakness": "reducción de curación", "degrees": "ángulo", "lifesteal": "robo de vida",
           "windup": "preparación (s)", "width": "anchura", "slow": "lentitud (s)", "shard-damage": "daño de la astilla", "weakness": "Debilidad (s)", "self-scale": "explosión sin siervo",
           "base": "esqueletos", "max-extra": "esqueletos extra por Alma", "interval": "intervalo (s)", "risen-seconds": "duración de los alzados (s)"},
}
