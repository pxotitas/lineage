ID = "magicians_red"
HEADER = "# Magician's Red (Muhammad Avdol). Immune to fire and lava; rain or water weaken every flame by rain-weakness."
ABILITIES = """
passive: { rain-weakness: 0.4, fortune: 0.15 }
flame_beam: { cooldown: 4.0, range: 12, damage: 4.0, burn: 3, pierce: 3, yes-cooldown: 1.0 }
crossfire_hurricane: { cooldown: 9.0, speed: 1.1, damage: 5.0, burn: 4, cross-length: 4, cross-damage: 3.0 }
red_bind: { cooldown: 14.0, range: 8, root: 2.0, damage: 2.0, burn: 3 }
life_detector: { cooldown: 20.0, radius: 20, duration: 6 }
crossfire_special: { cooldown: 70.0, range: 14, count: 6, damage: 4.0, burn: 4, homing: 0.25 }
"""
STATS = "[{ stat: max-health, add: 2 }]"
BRANCHES = [
    ("flames", "BLAZE_POWDER", {"en": "Flames", "pt": "Chamas", "es": "Llamas"}),
    ("ankh", "TOTEM_OF_UNDYING", {"en": "Ankh", "pt": "Ankh", "es": "Ankh"}),
    ("fortune", "ENDER_EYE", {"en": "Fortune Teller", "pt": "Vidente", "es": "Adivino"}),
]
NODES = {
    "flames": [
        N("beam_damage", "BLAZE_POWDER", "Hotter Beam", "Jato Mais Quente", "Chorro Más Caliente", A("flame_beam", "damage", 0.6), max=3),
        N("beam_range", "SPYGLASS", "Long Flame", "Chama Longa", "Llama Larga", A("flame_beam", "range", 2)),
        N("beam_burn", "FIRE_CHARGE", "Lingering Fire", "Fogo que Fica", "Fuego Persistente", A("flame_beam", "burn", 1)),
        N("beam_cooldown", "CLOCK", "Quick Flame", "Chama Rápida", "Llama Rápida", A("flame_beam", "cooldown", -0.5)),
        N("beam_pierce", "ARROW", "Through the Crowd", "Atravessa a Multidão", "A Través de la Multitud", A("flame_beam", "pierce", 1)),
        N("rain_weakness", "WATER_BUCKET", "Fire in the Rain", "Fogo na Chuva", "Fuego bajo la Lluvia", A("passive", "rain-weakness", -0.1)),
        N("bind_root", "IRON_CHAIN", "Tight Ropes", "Cordas Apertadas", "Cuerdas Apretadas", A("red_bind", "root", 0.4)),
        N("beam_damage_2", "MAGMA_BLOCK", "Desert Heat", "Calor do Deserto", "Calor del Desierto", A("flame_beam", "damage", 0.6), requires=["beam_damage"]),
        N("bind_damage", "LAVA_BUCKET", "Burning Ropes", "Cordas em Brasa", "Cuerdas Ardientes", A("red_bind", "damage", 1)),
        N("bind_cooldown", "COMPASS", "Red Bind", "Red Bind", "Red Bind", A("red_bind", "cooldown", -2)),
        N("bind_range", "LEAD", "Long Ropes", "Cordas Longas", "Cuerdas Largas", A("red_bind", "range", 2)),
        N("fire_armor", "IRON_CHESTPLATE", "Born of Fire", "Nascido do Fogo", "Nacido del Fuego", S("armor", 1)),
        N("yes_i_am", "BLAZE_ROD", "YES I AM!", "YES I AM!", "¡YES I AM!"),
    ],
    "ankh": [
        N("cross_damage", "TOTEM_OF_UNDYING", "Burning Cross", "Cruz em Chamas", "Cruz Ardiente", A("crossfire_hurricane", "damage", 0.8), max=3),
        N("cross_length", "END_ROD", "Wide Cross", "Cruz Larga", "Cruz Ancha", A("crossfire_hurricane", "cross-length", 1)),
        N("cross_speed", "FEATHER", "Fast Ankh", "Ankh Rápido", "Ankh Rápido", P("crossfire_hurricane", "speed", 15)),
        N("cross_cooldown", "CLOCK", "Crossfire", "Crossfire", "Crossfire", A("crossfire_hurricane", "cooldown", -1)),
        N("cross_arms", "BLAZE_POWDER", "Searing Arms", "Braços Escaldantes", "Brazos Abrasadores", A("crossfire_hurricane", "cross-damage", 0.6)),
        N("cross_burn", "FIRE_CHARGE", "Ankh of Ashes", "Ankh de Cinzas", "Ankh de Cenizas", A("crossfire_hurricane", "burn", 1)),
        N("special_count", "GOLD_INGOT", "More Ankhs", "Mais Ankhs", "Más Ankhs", A("crossfire_special", "count", 1), cost=2),
        N("special_damage", "GOLD_BLOCK", "Hurricane Special", "Hurricane Special", "Hurricane Special", A("crossfire_special", "damage", 0.8)),
        N("special_homing", "COMPASS", "Seeking Flames", "Chamas que Perseguem", "Llamas que Persiguen", A("crossfire_special", "homing", 0.08)),
        N("special_cooldown", "SUNFLOWER", "Endless Fire", "Fogo sem Fim", "Fuego sin Fin", A("crossfire_special", "cooldown", -8)),
        N("special_range", "SPYGLASS", "Wide Hurricane", "Furacão Amplo", "Huracán Amplio", A("crossfire_special", "range", 3)),
        N("health", "APPLE", "Avdol's Resolve", "Determinação do Avdol", "Determinación de Avdol", S("max-health", 1)),
        N("eternal_ankh", "NETHER_STAR", "Eternal Ankh", "Ankh Eterno", "Ankh Eterno"),
    ],
    "fortune": [
        N("detector_radius", "ENDER_EYE", "Wide Sight", "Visão Ampla", "Visión Amplia", A("life_detector", "radius", 5), max=3),
        N("detector_duration", "GLOWSTONE_DUST", "Long Glow", "Brilho Longo", "Brillo Largo", A("life_detector", "duration", 2)),
        N("detector_cooldown", "CLOCK", "Constant Watch", "Vigia Constante", "Vigilancia Constante", A("life_detector", "cooldown", -4)),
        N("fortune_bonus", "EMERALD", "Read the Future", "Ler o Futuro", "Leer el Futuro", A("passive", "fortune", 0.05)),
        N("tenacity", "OBSIDIAN", "Calm Mind", "Mente Calma", "Mente Tranquila", S("tenacity", 0.1)),
        N("speed", "LEATHER_BOOTS", "Desert Walker", "Andarilho do Deserto", "Caminante del Desierto", S("movement-speed", 3)),
        N("cooldowns", "AMETHYST_SHARD", "Foresight", "Previsão", "Previsión", S("cooldown-reduction", 3)),
        N("knockback", "ANVIL", "Planted Feet", "Pés Plantados", "Pies Plantados", S("knockback-resistance", 0.1)),
        N("health_2", "GOLDEN_APPLE", "Strong Spirit", "Espírito Forte", "Espíritu Fuerte", S("max-health", 1)),
        N("armor", "CHAINMAIL_CHESTPLATE", "Robes of Cairo", "Túnica do Cairo", "Túnica de El Cairo", S("armor", 1)),
        N("attack_speed", "GOLDEN_AXE", "Swift Hands", "Mãos Ágeis", "Manos Ágiles", S("attack-speed", 0.1)),
        N("tarot", "PAPER", "Tarot Reader", "Leitor de Tarô", "Lector de Tarot", A("life_detector", "radius", 5)),
        N("fortune_teller", "ENCHANTED_BOOK", "Fortune Teller", "Vidente", "Adivino"),
    ],
}
LANG = {
    "en": {
        "name": "Magician's Red (Avdol)", "summary": "<gray>Fire that can't burn its master. Weak in the rain.",
        "abilities": {"flame_beam": {"name": "Flame Beam"}, "crossfire_hurricane": {"name": "Crossfire Hurricane"}, "red_bind": {"name": "Red Bind"},
                      "life_detector": {"name": "Life Detector"}, "crossfire_special": {"name": "Crossfire Hurricane Special"}},
        "shout": {"crossfire": "<red><bold>CROSSFIRE HURRICANE!", "special": "<red><bold>CROSSFIRE HURRICANE SPECIAL!", "yes_i_am": "<gold><bold>YES I AM!",
                  "kill": "<red>The fire of Magician's Red has judged you."},
        "detected": "<gold>Life Detector: <white><count></white> lives nearby.",
        "descriptions": {"yes_i_am": "The Flame Beam comes back almost instantly when it hits someone already burning.",
                         "eternal_ankh": "Each ankh of the Special bursts into a small cross of fire on hit.",
                         "fortune_teller": "Glowing targets (like the ones the Life Detector found) take extra damage from you.",
                         "special_count": "The Special throws one more ankh."},
    },
    "pt": {
        "name": "Magician's Red (Avdol)", "summary": "<gray>Fogo que não queima o dono. Fraco na chuva.",
        "abilities": {"flame_beam": {"name": "Jato de Chamas"}, "crossfire_hurricane": {"name": "Crossfire Hurricane"}, "red_bind": {"name": "Red Bind"},
                      "life_detector": {"name": "Detector de Vida"}, "crossfire_special": {"name": "Crossfire Hurricane Special"}},
        "shout": {"crossfire": "<red><bold>CROSSFIRE HURRICANE!", "special": "<red><bold>CROSSFIRE HURRICANE SPECIAL!", "yes_i_am": "<gold><bold>YES I AM!",
                  "kill": "<red>O fogo do Magician's Red te julgou."},
        "detected": "<gold>Detector de Vida: <white><count></white> vidas por perto.",
        "descriptions": {"yes_i_am": "O Jato de Chamas volta quase na hora quando acerta alguém que já está pegando fogo.",
                         "eternal_ankh": "Cada ankh do Special explode numa pequena cruz de fogo ao acertar.",
                         "fortune_teller": "Alvos brilhando (como os achados pelo Detector de Vida) levam dano extra de você.",
                         "special_count": "O Special lança um ankh a mais."},
    },
    "es": {
        "name": "Magician's Red (Avdol)", "summary": "<gray>Fuego que no quema a su dueño. Débil bajo la lluvia.",
        "abilities": {"flame_beam": {"name": "Chorro de Llamas"}, "crossfire_hurricane": {"name": "Crossfire Hurricane"}, "red_bind": {"name": "Red Bind"},
                      "life_detector": {"name": "Detector de Vida"}, "crossfire_special": {"name": "Crossfire Hurricane Special"}},
        "shout": {"crossfire": "<red><bold>¡CROSSFIRE HURRICANE!", "special": "<red><bold>¡CROSSFIRE HURRICANE SPECIAL!", "yes_i_am": "<gold><bold>¡YES I AM!",
                  "kill": "<red>El fuego de Magician's Red te ha juzgado."},
        "detected": "<gold>Detector de Vida: <white><count></white> vidas cerca.",
        "descriptions": {"yes_i_am": "El Chorro de Llamas vuelve casi al instante cuando golpea a alguien que ya arde.",
                         "eternal_ankh": "Cada ankh del Special estalla en una pequeña cruz de fuego al golpear.",
                         "fortune_teller": "Los objetivos brillantes (como los que halló el Detector de Vida) reciben daño extra de ti.",
                         "special_count": "El Special lanza un ankh más."},
    },
}
PARAMS = {
    "en": {"rain-weakness": "rain weakness", "fortune": "damage on glowing targets", "pierce": "targets pierced", "yes-cooldown": "YES I AM cooldown",
           "cross-length": "cross length", "cross-damage": "cross damage", "homing": "homing"},
    "pt": {"rain-weakness": "fraqueza na chuva", "fortune": "dano em alvos brilhando", "pierce": "alvos atravessados", "yes-cooldown": "recarga do YES I AM",
           "cross-length": "tamanho da cruz", "cross-damage": "dano da cruz", "homing": "perseguição"},
    "es": {"rain-weakness": "debilidad en la lluvia", "fortune": "daño a objetivos brillantes", "pierce": "objetivos atravesados", "yes-cooldown": "recarga del YES I AM",
           "cross-length": "largo de la cruz", "cross-damage": "daño de la cruz", "homing": "persecución"},
}
