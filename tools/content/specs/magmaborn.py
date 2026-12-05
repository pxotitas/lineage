ID = "magmaborn"
HEADER = "# Magmaborn. Magma Blood: immune to fire and lava, Strength I in the Nether, magma cream hits add cream-damage. Abilities leave Magma Pools (particles): enemies on them burn for pool-burn, she gets Speed I. In water: Slowness II and extra air-loss per second. Cooldowns are seconds."
ABILITIES = """
passive: { cream-damage: 4.0, pool-burn: 3.0, air-loss: 10 }
magma_spit: { cooldown: 5.0, speed: 1.1, gravity: 0.05, radius: 2.0, damage: 5.0, burn: 2.0, pool-seconds: 3.0 }
eruption: { cooldown: 12.0, range: 16.0, radius: 2.5, windup: 0.6, damage: 6.0, burn: 3.0, lift: 0.9, fissure-gap: 6 }
magma_shell: { cooldown: 22.0, duration: 6.0, absorption: 4.0, burn: 3.0, reflect: 0.3 }
bounce: { cooldown: 8.0, windup-ticks: 4, leap: 1.0, height: 1.0, radius: 3.0, damage: 5.0, burn: 3.0, pool-seconds: 3.0, heart-cooldown: 2.0, cubs: 2, cub-seconds: 8.0 }
volcano_heart: { cooldown: 100.0, duration: 10.0, scale: 0.5, health: 6.0, interval: 1.0, pool-radius: 2.0, pool-seconds: 3.0 }
"""
STATS = "[{ stat: max-health, add: 2 }, { stat: movement-speed, add: -3 }]"
BRANCHES = [
    ("eruption", "MAGMA_BLOCK", {"en": "Eruption", "pt": "Erupção", "es": "Erupción"}),
    ("basalt", "BASALT", {"en": "Basalt", "pt": "Basalto", "es": "Basalto"}),
    ("cube", "MAGMA_CREAM", {"en": "Cube", "pt": "Cubo", "es": "Cubo"}),
]
NODES = {
    "eruption": [
        N("spit_damage", "FIRE_CHARGE", "Hot Spit", "Cuspe Quente", "Escupitajo Caliente", A("magma_spit", "damage", 0.5), max=3),
        N("spit_radius", "MAGMA_BLOCK", "Wide Splash", "Respingo Largo", "Salpicadura Amplia", A("magma_spit", "radius", 0.5)),
        N("spit_speed", "BLAZE_ROD", "Hard Throw", "Arremesso Forte", "Lanzamiento Fuerte", A("magma_spit", "speed", 0.2)),
        N("eruption_damage", "LAVA_BUCKET", "Big Geyser", "Gêiser Grande", "Géiser Grande", A("eruption", "damage", 0.5)),
        N("eruption_radius", "CAMPFIRE", "Wide Geyser", "Gêiser Largo", "Géiser Amplio", A("eruption", "radius", 0.5)),
        N("spit_cooldown", "CLOCK", "Quick Spit", "Cuspe Rápido", "Escupitajo Rápido", A("magma_spit", "cooldown", -0.5)),
        N("eruption_range", "SPYGLASS", "Far Geyser", "Gêiser Distante", "Géiser Lejano", A("eruption", "range", 4)),
        N("spit_damage_2", "BLAZE_POWDER", "Molten Spit", "Cuspe Derretido", "Escupitajo Fundido", A("magma_spit", "damage", 0.5), requires=["spit_damage"]),
        N("eruption_cooldown", "COMPASS", "Restless Ground", "Chão Inquieto", "Suelo Inquieto", A("eruption", "cooldown", -1)),
        N("eruption_lift", "PISTON", "Upheaval", "Levante", "Levantamiento", A("eruption", "lift", 0.2)),
        N("eruption_windup", "FLINT_AND_STEEL", "Quick Boil", "Fervura Rápida", "Hervor Rápido", A("eruption", "windup", -0.15)),
        N("eruption_burn", "SOUL_CAMPFIRE", "Searing Geyser", "Gêiser Escaldante", "Géiser Abrasador", A("eruption", "burn", 1)),
        N("fissure", "CRYING_OBSIDIAN", "Fissure", "Fissura", "Fisura"),
    ],
    "basalt": [
        N("health", "APPLE", "Thick Skin", "Pele Grossa", "Piel Gruesa", S("max-health", 1), max=3),
        N("armor", "IRON_CHESTPLATE", "Stony", "Pedregosa", "Pedregosa", S("armor", 1)),
        N("shell_duration", "BASALT", "Long Shell", "Casca Longa", "Caparazón Largo", A("magma_shell", "duration", 1)),
        N("shell_absorption", "GOLDEN_APPLE", "Thick Shell", "Casca Grossa", "Caparazón Grueso", A("magma_shell", "absorption", 4)),
        N("shell_burn", "MAGMA_BLOCK", "Scalding Skin", "Pele Escaldante", "Piel Abrasadora", A("magma_shell", "burn", 1)),
        N("shell_cooldown", "CLOCK", "Quick Shell", "Casca Rápida", "Caparazón Rápido", A("magma_shell", "cooldown", -1)),
        N("cream_damage", "MAGMA_CREAM", "Hard Core", "Núcleo Duro", "Núcleo Duro", A("passive", "cream-damage", 0.5)),
        N("health_2", "ENCHANTED_GOLDEN_APPLE", "Volcanic Blood", "Sangue Vulcânico", "Sangre Volcánica", S("max-health", 1), requires=["health"]),
        N("armor_2", "POLISHED_BASALT", "Basalt Plates", "Placas de Basalto", "Placas de Basalto", S("armor", 1), requires=["armor"]),
        N("air", "TURTLE_HELMET", "Deep Breath", "Fôlego", "Aliento", A("passive", "air-loss", -4)),
        N("pool_burn", "FIRE_CORAL", "Hot Pools", "Poças Quentes", "Charcos Calientes", A("passive", "pool-burn", 1)),
        N("cooldowns", "AMETHYST_SHARD", "Slow Cooling", "Resfriamento Lento", "Enfriamiento Lento", S("cooldown-reduction", 3)),
        N("living_basalt", "SMOOTH_BASALT", "Living Basalt", "Basalto Vivo", "Basalto Vivo"),
    ],
    "cube": [
        N("bounce_damage", "SLIME_BALL", "Heavy Landing", "Queda Pesada", "Caída Pesada", A("bounce", "damage", 0.5), max=3),
        N("bounce_radius", "MAGMA_CREAM", "Wide Landing", "Queda Larga", "Caída Amplia", A("bounce", "radius", 0.5)),
        N("bounce_leap", "RABBIT_FOOT", "Long Bounce", "Quique Longo", "Rebote Largo", A("bounce", "leap", 0.2)),
        N("bounce_cooldown", "CLOCK", "Quick Bounce", "Quique Rápido", "Rebote Rápido", A("bounce", "cooldown", -1)),
        N("speed", "LEATHER_BOOTS", "Springy", "Elástica", "Elástica", S("movement-speed", 3)),
        N("pool_seconds", "LAVA_BUCKET", "Lasting Pools", "Poças Duradouras", "Charcos Duraderos", A("bounce", "pool-seconds", 1)),
        N("heart_duration", "CLOCK", "Long Eruption", "Erupção Longa", "Erupción Larga", A("volcano_heart", "duration", 2)),
        N("bounce_damage_2", "MAGMA_BLOCK", "Crushing Landing", "Queda Esmagadora", "Caída Aplastante", A("bounce", "damage", 0.5), requires=["bounce_damage"]),
        N("heart_health", "GOLDEN_APPLE", "Burning Heart", "Coração Ardente", "Corazón Ardiente", A("volcano_heart", "health", 2)),
        N("heart_scale", "MAGMA_BLOCK", "Colossal", "Colossal", "Colosal", A("volcano_heart", "scale", 0.15)),
        N("heart_cooldown", "RECOVERY_COMPASS", "Active Volcano", "Vulcão Ativo", "Volcán Activo", A("volcano_heart", "cooldown", -10)),
        N("heart_pools", "FIRE_CHARGE", "Wide Pools", "Poças Largas", "Charcos Amplios", A("volcano_heart", "pool-radius", 0.5)),
        N("cubs", "SPAWNER", "Cubs", "Filhotes", "Crías"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Magmaborn", "summary": "<gray>Born from the basalt deltas. Leaves magma wherever she lands.",
           "abilities": names({"magma_spit": "Magma Spit", "eruption": "Eruption", "magma_shell": "Magma Shell", "bounce": "Bounce", "volcano_heart": "Volcano Heart"}),
           "shout": {"volcano_heart": "<red><bold>The volcano wakes!", "kill": "<red>Melted."},
           "descriptions": {"fissure": "Eruption fires three geysers in a line, one after another.", "living_basalt": "Magma Shell returns 30% of the melee damage you take.",
                            "cubs": "Landing from Bounce releases 2 small magma cubes that fight for you for 8s."}},
    "pt": {"name": "Magmaborn", "summary": "<gray>Nascida nos deltas de basalto. Deixa magma onde cai.",
           "abilities": names({"magma_spit": "Cuspe de Magma", "eruption": "Erupção", "magma_shell": "Casca de Magma", "bounce": "Quique", "volcano_heart": "Coração do Vulcão"}),
           "shout": {"volcano_heart": "<red><bold>O vulcão acordou!", "kill": "<red>Derretido."},
           "descriptions": {"fissure": "A Erupção solta 3 gêiseres em linha, um depois do outro.", "living_basalt": "A Casca de Magma devolve 30% do dano corpo a corpo que você leva.",
                            "cubs": "Ao cair do Quique, 2 cubos de magma pequenos lutam do seu lado por 8s."}},
    "es": {"name": "Magmaborn", "summary": "<gray>Nacida en los deltas de basalto. Deja magma donde cae.",
           "abilities": names({"magma_spit": "Escupitajo de Magma", "eruption": "Erupción", "magma_shell": "Caparazón de Magma", "bounce": "Rebote", "volcano_heart": "Corazón del Volcán"}),
           "shout": {"volcano_heart": "<red><bold>¡El volcán despierta!", "kill": "<red>Fundido."},
           "descriptions": {"fissure": "La Erupción lanza 3 géiseres en línea, uno tras otro.", "living_basalt": "El Caparazón de Magma devuelve el 30% del daño cuerpo a cuerpo que recibes.",
                            "cubs": "Al caer del Rebote, 2 cubos de magma pequeños luchan a tu lado 8s."}},
}
PARAMS = {
    "en": {"cream-damage": "magma cream damage", "pool-burn": "pool burn (s)", "air-loss": "extra air loss", "speed": "speed", "gravity": "gravity", "burn": "burn (s)",
           "pool-seconds": "pool lasts (s)", "windup": "windup (s)", "lift": "lift", "fissure-gap": "fissure gap (ticks)", "absorption": "absorption", "reflect": "reflect",
           "windup-ticks": "windup (ticks)", "leap": "leap", "height": "height", "heart-cooldown": "cooldown in Volcano Heart (s)", "cubs": "cubs", "cub-seconds": "cubs last (s)",
           "scale": "size", "health": "max health", "interval": "interval (s)", "pool-radius": "pool radius"},
    "pt": {"cream-damage": "dano do creme de magma", "pool-burn": "queimadura da poça (s)", "air-loss": "perda extra de ar", "speed": "velocidade", "gravity": "gravidade", "burn": "queimadura (s)",
           "pool-seconds": "duração da poça (s)", "windup": "preparo (s)", "lift": "impulso", "fissure-gap": "intervalo da fissura (ticks)", "absorption": "absorção", "reflect": "devolução",
           "windup-ticks": "preparo (ticks)", "leap": "salto", "height": "altura", "heart-cooldown": "recarga no Coração do Vulcão (s)", "cubs": "filhotes", "cub-seconds": "duração dos filhotes (s)",
           "scale": "tamanho", "health": "vida máxima", "interval": "intervalo (s)", "pool-radius": "raio da poça"},
    "es": {"cream-damage": "daño de la crema de magma", "pool-burn": "quemadura del charco (s)", "air-loss": "pérdida extra de aire", "speed": "velocidad", "gravity": "gravedad", "burn": "quemadura (s)",
           "pool-seconds": "duración del charco (s)", "windup": "preparación (s)", "lift": "impulso", "fissure-gap": "intervalo de la fisura (ticks)", "absorption": "absorción", "reflect": "reflejo",
           "windup-ticks": "preparación (ticks)", "leap": "salto", "height": "altura", "heart-cooldown": "recarga en Corazón del Volcán (s)", "cubs": "crías", "cub-seconds": "duración de las crías (s)",
           "scale": "tamaño", "health": "vida máxima", "interval": "intervalo (s)", "pool-radius": "radio del charco"},
}
