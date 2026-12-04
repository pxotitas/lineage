ID = "hamon"
HEADER = "# Hamon (the Ripple). Every technique spends breath; breath refills faster in the sun and while sneaking, and a big hit knocks the rhythm out."
ABILITIES = """
passive: { breath: 100, breath-regen: 6, slayer: 0.2, wind-threshold: 4, next-line-every: 10 }
sunlight_overdrive: { cooldown: 6.0, breath: 25, reach: 3.5, damage: 6.0, undead-bonus: 1.0, chain-range: 4 }
zoom_punch: { cooldown: 5.0, breath: 15, range: 6, damage: 5.0 }
clackers: { cooldown: 8.0, breath: 20, speed: 1.3, damage: 3.0 }
nigerundayo: { cooldown: 16.0, breath: 10, duration: 4, speed-level: 2 }
scarlet_overdrive: { cooldown: 40.0, breath: 50, reach: 4, damage: 10.0, burn: 4, stun: 1.0, undead-stun: 2.5 }
"""
STATS = "[{ stat: max-health, add: 2 }, { stat: movement-speed, add: 3 }]"
BRANCHES = [
    ("sunlight", "SUNFLOWER", {"en": "Sunlight", "pt": "Luz do Sol", "es": "Luz Solar"}),
    ("breathing", "GLASS_BOTTLE", {"en": "Breathing", "pt": "Respiração", "es": "Respiración"}),
    ("tricks", "SLIME_BALL", {"en": "Joestar Tricks", "pt": "Truques Joestar", "es": "Trucos Joestar"}),
]
NODES = {
    "sunlight": [
        N("overdrive_damage", "SUNFLOWER", "Brighter Overdrive", "Overdrive Mais Brilhante", "Overdrive Más Brillante", A("sunlight_overdrive", "damage", 0.6), max=3),
        N("overdrive_reach", "STICK", "Long Stance", "Postura Longa", "Postura Larga", A("sunlight_overdrive", "reach", 0.5)),
        N("zoom_range", "BONE", "Dislocated Shoulder", "Ombro Deslocado", "Hombro Dislocado", A("zoom_punch", "range", 1.5)),
        N("overdrive_cooldown", "CLOCK", "Steady Rhythm", "Ritmo Constante", "Ritmo Constante", A("sunlight_overdrive", "cooldown", -0.8)),
        N("zoom_damage", "IRON_INGOT", "Zoom Punch", "Zoom Punch", "Zoom Punch", A("zoom_punch", "damage", 0.8)),
        N("undead_bonus", "ROTTEN_FLESH", "Bane of the Dead", "Ruína dos Mortos", "Perdición de los Muertos", A("sunlight_overdrive", "undead-bonus", 0.25)),
        N("slayer", "GOLDEN_SWORD", "Vampire Hunter", "Caçador de Vampiros", "Cazavampiros", A("passive", "slayer", 0.1)),
        N("overdrive_damage_2", "GLOWSTONE", "Sun in the Fist", "Sol no Punho", "Sol en el Puño", A("sunlight_overdrive", "damage", 0.6), requires=["overdrive_damage"]),
        N("scarlet_damage", "BLAZE_POWDER", "Scarlet Overdrive", "Scarlet Overdrive", "Scarlet Overdrive", A("scarlet_overdrive", "damage", 1.5)),
        N("scarlet_burn", "FIRE_CHARGE", "Burning Blood", "Sangue Fervente", "Sangre Ardiente", A("scarlet_overdrive", "burn", 1.5)),
        N("scarlet_cooldown", "MAGMA_CREAM", "Second Wind", "Segundo Fôlego", "Segundo Aliento", A("scarlet_overdrive", "cooldown", -6)),
        N("undead_stun", "WITHER_SKELETON_SKULL", "Paralysing Light", "Luz Paralisante", "Luz Paralizante", A("scarlet_overdrive", "undead-stun", 0.5)),
        N("ripple_chain", "LIGHTNING_ROD", "Ripple Conductor", "Condutor do Hamon", "Conductor del Hamon"),
    ],
    "breathing": [
        N("breath_max", "GLASS_BOTTLE", "Deep Lungs", "Pulmões Fundos", "Pulmones Profundos", A("passive", "breath", 15), max=3),
        N("breath_regen", "POTION", "Calm Breathing", "Respiração Calma", "Respiración Tranquila", A("passive", "breath-regen", 1.5)),
        N("wind", "FEATHER", "Hard to Wind", "Difícil de Sufocar", "Difícil de Ahogar", A("passive", "wind-threshold", 2)),
        N("overdrive_breath", "SUGAR", "Light Overdrive", "Overdrive Leve", "Overdrive Ligero", A("sunlight_overdrive", "breath", -4)),
        N("zoom_breath", "STRING", "Light Zoom", "Zoom Leve", "Zoom Ligero", A("zoom_punch", "breath", -3)),
        N("scarlet_breath", "GUNPOWDER", "Controlled Flame", "Chama Controlada", "Llama Controlada", A("scarlet_overdrive", "breath", -8)),
        N("lungs", "LEATHER_CHESTPLATE", "Trained Body", "Corpo Treinado", "Cuerpo Entrenado", S("max-health", 1)),
        N("breath_max_2", "EXPERIENCE_BOTTLE", "Mask of Breath", "Máscara de Respiração", "Máscara de Respiración", A("passive", "breath", 20), requires=["breath_max"]),
        N("breath_regen_2", "HONEY_BOTTLE", "Ripple Meditation", "Meditação do Hamon", "Meditación del Hamon", A("passive", "breath-regen", 2), requires=["breath_regen"]),
        N("tenacity", "OBSIDIAN", "Steel Will", "Vontade de Aço", "Voluntad de Acero", S("tenacity", 0.1)),
        N("armor", "IRON_CHESTPLATE", "Ripple Skin", "Pele de Hamon", "Piel de Hamon", S("armor", 1)),
        N("knockback", "ANVIL", "Rooted Feet", "Pés Firmes", "Pies Firmes", S("knockback-resistance", 0.1)),
        N("perfect_breath", "HEART_OF_THE_SEA", "Perfect Breathing", "Respiração Perfeita", "Respiración Perfecta"),
    ],
    "tricks": [
        N("clackers_damage", "IRON_NUGGET", "Heavy Clackers", "Clackers Pesados", "Clackers Pesados", A("clackers", "damage", 0.6), max=3),
        N("clackers_speed", "ARROW", "Fast Spin", "Giro Rápido", "Giro Rápido", P("clackers", "speed", 15)),
        N("clackers_cooldown", "CLOCK", "Clacker Volley", "Rajada de Clackers", "Ráfaga de Clackers", A("clackers", "cooldown", -1)),
        N("run_duration", "LEATHER_BOOTS", "Run Longer", "Correr Mais", "Correr Más", A("nigerundayo", "duration", 1)),
        N("run_cooldown", "SUGAR", "Always Ready to Flee", "Sempre Pronto pra Fugir", "Siempre Listo para Huir", A("nigerundayo", "cooldown", -3)),
        N("run_speed", "RABBIT_FOOT", "Joestar Legs", "Pernas de Joestar", "Piernas de Joestar", A("nigerundayo", "speed-level", 1), cost=2),
        N("zoom_cooldown", "COMPASS", "Snap Back", "Volta Rápida", "Vuelta Rápida", A("zoom_punch", "cooldown", -0.8)),
        N("next_line_every", "WRITABLE_BOOK", "Predicted Moves", "Movimentos Previstos", "Movimientos Previstos", A("passive", "next-line-every", -2)),
        N("speed", "FEATHER", "Light on Your Feet", "Pés Leves", "Pies Ligeros", S("movement-speed", 3)),
        N("attack_speed", "GOLDEN_AXE", "Quick Hands", "Mãos Rápidas", "Manos Rápidas", S("attack-speed", 0.1)),
        N("tricky", "TRIPWIRE_HOOK", "Tricky Fighter", "Lutador Trapaceiro", "Luchador Tramposo", A("clackers", "breath", -4)),
        N("cooldowns", "AMETHYST_SHARD", "Old Tricks", "Truques Antigos", "Viejos Trucos", S("cooldown-reduction", 3)),
        N("next_line", "NAME_TAG", "Your Next Line Is...", "Sua Próxima Fala Será...", "Tu Próxima Frase Será..."),
    ],
}
ABIL = {"sunlight_overdrive": "Sunlight Yellow Overdrive", "zoom_punch": "Zoom Punch", "clackers": "Clackers", "nigerundayo": "NIGERUNDAYO", "scarlet_overdrive": "Scarlet Overdrive"}
LANG = {
    "en": {
        "name": "Hamon", "summary": "<gray>Breathe sunlight. Bane of the undead and of vampires.",
        "abilities": {k: {"name": v} for k, v in ABIL.items()},
        "shout": {"overdrive": "<gold><bold>SUNLIGHT YELLOW OVERDRIVE!", "run": "<yellow><bold>NIGERUNDAYO!", "scarlet": "<red><bold>SCARLET OVERDRIVE!",
                  "next-line": "<gold>Your next line is... \"how did he see that coming?!\"", "kill": "<gold>The Ripple flows on."},
        "hud": "<gold>Breath <yellow><bar>", "underwater": "<red>You can't breathe the Ripple under water.", "no-breath": "<red>Out of breath.",
        "descriptions": {"ripple_chain": "Sunlight Yellow Overdrive jumps to a second nearby enemy for half damage.",
                         "perfect_breath": "Big hits no longer interrupt your breathing.",
                         "next_line": "Every few seconds, the next hit you take is halved.", "run_speed": "NIGERUNDAYO gives one more level of Speed."},
    },
    "pt": {
        "name": "Hamon", "summary": "<gray>Respire luz do sol. O terror dos mortos-vivos e dos vampiros.",
        "abilities": {k: {"name": v} for k, v in ABIL.items()},
        "shout": {"overdrive": "<gold><bold>SUNLIGHT YELLOW OVERDRIVE!", "run": "<yellow><bold>NIGERUNDAYO!", "scarlet": "<red><bold>SCARLET OVERDRIVE!",
                  "next-line": "<gold>Sua próxima fala será... \"como ele previu isso?!\"", "kill": "<gold>O Hamon continua fluindo."},
        "hud": "<gold>Fôlego <yellow><bar>", "underwater": "<red>Não dá pra respirar o Hamon debaixo d'água.", "no-breath": "<red>Sem fôlego.",
        "descriptions": {"ripple_chain": "O Sunlight Yellow Overdrive pula pra um segundo inimigo perto com metade do dano.",
                         "perfect_breath": "Golpes fortes não interrompem mais sua respiração.",
                         "next_line": "A cada poucos segundos, o próximo golpe que você leva causa metade do dano.", "run_speed": "O NIGERUNDAYO dá um nível a mais de Velocidade."},
    },
    "es": {
        "name": "Hamon", "summary": "<gray>Respira luz solar. El terror de los no muertos y los vampiros.",
        "abilities": {k: {"name": v} for k, v in ABIL.items()},
        "shout": {"overdrive": "<gold><bold>¡SUNLIGHT YELLOW OVERDRIVE!", "run": "<yellow><bold>¡NIGERUNDAYO!", "scarlet": "<red><bold>¡SCARLET OVERDRIVE!",
                  "next-line": "<gold>Tu próxima frase será... \"¡¿cómo lo vio venir?!\"", "kill": "<gold>El Hamon sigue fluyendo."},
        "hud": "<gold>Aliento <yellow><bar>", "underwater": "<red>No puedes respirar el Hamon bajo el agua.", "no-breath": "<red>Sin aliento.",
        "descriptions": {"ripple_chain": "El Sunlight Yellow Overdrive salta a un segundo enemigo cercano con la mitad del daño.",
                         "perfect_breath": "Los golpes fuertes ya no interrumpen tu respiración.",
                         "next_line": "Cada pocos segundos, el siguiente golpe que recibes hace la mitad de daño.", "run_speed": "NIGERUNDAYO da un nivel más de Velocidad."},
    },
}
PARAMS = {
    "en": {"breath": "breath", "breath-regen": "breath regen", "slayer": "undead damage", "wind-threshold": "hit to lose breath", "next-line-every": "next line every (s)",
           "undead-bonus": "undead bonus", "chain-range": "chain range", "speed-level": "speed level", "undead-stun": "undead stun (s)"},
    "pt": {"breath": "fôlego", "breath-regen": "recuperação de fôlego", "slayer": "dano contra mortos-vivos", "wind-threshold": "golpe pra perder o fôlego", "next-line-every": "próxima fala a cada (s)",
           "undead-bonus": "bônus contra mortos-vivos", "chain-range": "alcance do salto", "speed-level": "nível de velocidade", "undead-stun": "atordoamento em mortos-vivos (s)"},
    "es": {"breath": "aliento", "breath-regen": "recuperación de aliento", "slayer": "daño a no muertos", "wind-threshold": "golpe para perder aliento", "next-line-every": "próxima frase cada (s)",
           "undead-bonus": "bonus contra no muertos", "chain-range": "alcance del salto", "speed-level": "nivel de velocidad", "undead-stun": "aturdimiento a no muertos (s)"},
}
