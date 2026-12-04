ID = "echoes"
HEADER = "# Echoes (Koichi Hirose). act_2 and act_3 unlock the next Acts; the FORM bind switches between unlocked Acts."
ABILITIES = """
switch_act: { cooldown: 4.0 }
sound_stick: { cooldown: 7.0, range: 10, hits: 4, damage: 1.0, slow: 0.2, silence: 1.5 }
echo: { cooldown: 6.0, range: 6, damage: 3.0, knockback: 1.0 }
whisper: { cooldown: 14.0, range: 12, duration: 3, silence: 1.5 }
boing: { cooldown: 8.0, range: 10, radius: 1.5, lifetime: 20, ally-heal: 4.0, damage: 2.0, launch: 1.2 }
sizzle: { cooldown: 8.0, range: 10, radius: 1.5, lifetime: 20, ally-heal: 4.0, damage: 3.0, burn: 4 }
whoosh: { cooldown: 8.0, range: 10, radius: 1.5, lifetime: 20, ally-heal: 4.0, damage: 1.0, knockback: 2.0 }
shit_rush: { cooldown: 7.0, duration: 1.5, interval-ticks: 3, range: 3.0, damage: 1.2, finisher-knockback: 0.8 }
three_freeze: { cooldown: 12.0, reach: 4, damage: 3.0, duration: 2.5, slow: 0.6 }
sink: { cooldown: 10.0, reach: 4, damage: 4.0, root: 1.5 }
sonar: { cooldown: 18.0, radius: 16, duration: 5 }
freeze_field: { cooldown: 75.0, radius: 7, duration: 3, damage: 4.0, slow: 0.6 }
"""
STATS = "[{ stat: max-health, add: 1 }, { stat: movement-speed, add: 2 }]"
BRANCHES = [
    ("act_one", "NOTE_BLOCK", {"en": "Act 1", "pt": "Ato 1", "es": "Acto 1"}),
    ("act_two", "BELL", {"en": "Act 2", "pt": "Ato 2", "es": "Acto 2"}),
    ("act_three", "ANVIL", {"en": "Act 3", "pt": "Ato 3", "es": "Acto 3"}),
]
TRAPS = ["boing", "sizzle", "whoosh"]
def all_traps(param, value): return [A(t, param, value) for t in TRAPS]
NODES = {
    "act_one": [
        N("stick_damage", "NOTE_BLOCK", "Louder Sound", "Som Mais Alto", "Sonido Más Fuerte", A("sound_stick", "damage", 0.3), max=3),
        N("stick_hits", "CLOCK", "Lingering Echo", "Eco que Fica", "Eco Persistente", A("sound_stick", "hits", 1)),
        N("stick_range", "SPYGLASS", "Far Sound", "Som Distante", "Sonido Lejano", A("sound_stick", "range", 3)),
        N("echo_damage", "BELL", "Shockwave", "Onda de Choque", "Onda de Choque", A("echo", "damage", 0.8)),
        N("echo_knockback", "PISTON", "Booming Echo", "Eco Estrondoso", "Eco Retumbante", A("echo", "knockback", 0.3)),
        N("whisper_duration", "SCULK_SENSOR", "Nagging Voice", "Voz Insistente", "Voz Insistente", A("whisper", "duration", 1)),
        N("whisper_cooldown", "COMPASS", "Whisper Again", "Sussurrar de Novo", "Susurrar Otra Vez", A("whisper", "cooldown", -2)),
        N("act_2", "TURTLE_EGG", "Act 2", "Ato 2", "Acto 2", S("max-health", 1), cost=2),
        N("stick_cooldown", "AMETHYST_SHARD", "Quick Sticker", "Colante Rápido", "Pegatina Rápida", A("sound_stick", "cooldown", -1)),
        N("echo_range", "GOAT_HORN", "Wide Echo", "Eco Amplo", "Eco Amplio", A("echo", "range", 1.5)),
        N("sonar_radius", "ECHO_SHARD", "Better Ears", "Ouvidos Melhores", "Mejores Oídos", A("sonar", "radius", 6)),
        N("sonar_cooldown", "RECOVERY_COMPASS", "Constant Listening", "Escuta Constante", "Escucha Constante", A("sonar", "cooldown", -4)),
        N("loud_heart", "JUKEBOX", "Loud Heart", "Coração Barulhento", "Corazón Ruidoso"),
    ],
    "act_two": [
        N("trap_damage", "BELL", "Painful Words", "Palavras Dolorosas", "Palabras Dolorosas", *all_traps("damage", 0.6), max=3),
        N("trap_radius", "TRIPWIRE_HOOK", "Big Letters", "Letras Grandes", "Letras Grandes", *all_traps("radius", 0.4)),
        N("trap_lifetime", "CLOCK", "Lasting Ink", "Tinta que Dura", "Tinta Duradera", *all_traps("lifetime", 8)),
        N("boing_launch", "SLIME_BLOCK", "BOING BOING", "BOING BOING", "BOING BOING", A("boing", "launch", 0.3)),
        N("sizzle_burn", "FIRE_CHARGE", "SIZZLE", "SIZZLE", "SIZZLE", A("sizzle", "burn", 2)),
        N("whoosh_knockback", "FEATHER", "WHOOSH", "WHOOSH", "WHOOSH", A("whoosh", "knockback", 0.5)),
        N("trap_range", "SPYGLASS", "Long Tail", "Cauda Longa", "Cola Larga", *all_traps("range", 3)),
        N("trap_cooldown", "COMPASS", "Fast Writer", "Escreve Rápido", "Escribe Rápido", *all_traps("cooldown", -1)),
        N("act_3", "ARMADILLO_SCUTE", "Act 3", "Ato 3", "Acto 3", S("max-health", 1), cost=2, requires=["act_2"]),
        N("ally_heal", "GLISTERING_MELON_SLICE", "Kind Words", "Palavras Gentis", "Palabras Amables", *all_traps("ally-heal", 2)),
        N("speed", "LEATHER_BOOTS", "Small and Quick", "Pequeno e Rápido", "Pequeño y Rápido", S("movement-speed", 3)),
        N("health", "APPLE", "Growing Up", "Crescendo", "Creciendo", S("max-health", 1)),
        N("reliable_koichi", "GOLDEN_APPLE", "Reliable Koichi", "Koichi Confiável", "Koichi Confiable"),
    ],
    "act_three": [
        N("rush_damage", "IRON_INGOT", "S-H-I-T", "S-H-I-T", "S-H-I-T", A("shit_rush", "damage", 0.15), max=3),
        N("rush_duration", "CLOCK", "Longer Rush", "Rajada Mais Longa", "Ráfaga Más Larga", A("shit_rush", "duration", 0.3)),
        N("freeze_duration", "ANVIL", "Heavier", "Mais Pesado", "Más Pesado", A("three_freeze", "duration", 0.5)),
        N("freeze_cooldown", "COMPASS", "3 FREEZE", "3 FREEZE", "3 FREEZE", A("three_freeze", "cooldown", -1.5)),
        N("freeze_slow", "COBWEB", "Crawling", "Rastejando", "Arrastrándose", A("three_freeze", "slow", 0.1)),
        N("sink_damage", "STONE", "Sink", "Afundar", "Hundir", A("sink", "damage", 1)),
        N("sink_root", "IRON_CHAIN", "Pinned", "Preso no Chão", "Clavado", A("sink", "root", 0.4)),
        N("rush_damage_2", "IRON_BLOCK", "Act 3 Fists", "Punhos do Ato 3", "Puños del Acto 3", A("shit_rush", "damage", 0.15), requires=["rush_damage"]),
        N("field_radius", "HEAVY_CORE", "Wide Freeze", "Freeze Amplo", "Freeze Amplio", A("freeze_field", "radius", 1.5)),
        N("field_duration", "OBSIDIAN", "Long Freeze", "Freeze Longo", "Freeze Largo", A("freeze_field", "duration", 0.5)),
        N("field_cooldown", "CRYING_OBSIDIAN", "Freeze Again", "Freeze de Novo", "Freeze Otra Vez", A("freeze_field", "cooldown", -10)),
        N("tenacity", "NETHERITE_SCRAP", "Golden Spirit", "Espírito Dourado", "Espíritu Dorado", S("tenacity", 0.1)),
        N("act_four", "NETHER_STAR", "Act 4", "Ato 4", "Acto 4"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {
        "name": "Echoes (Koichi)", "summary": "<gray>A Stand that grows: sounds, sound traps, then crushing weight.",
        "abilities": names({"switch_act": "Switch Act", "sound_stick": "Sound Sticker", "echo": "Echo", "whisper": "Whisper", "boing": "BOING", "sizzle": "SIZZLE",
                            "whoosh": "WHOOSH", "shit_rush": "S-H-I-T Rush", "three_freeze": "3 FREEZE", "sink": "Sink", "sonar": "Sonar", "freeze_field": "Act 3 FREEZE"}),
        "shout": {"rush": "<green><bold>S-H-I-T! S-H-I-T!", "freeze": "<green><bold>3 FREEZE!", "freeze-field": "<green><bold>ACT 3 FREEZE!",
                  "boing": "<green>BOING BOING!", "sizzle": "<gold>SIZZLE!", "whoosh": "<aqua>WHOOSH!", "kill": "<green>Reliable guy, isn't he?"},
        "hud": "<green>Act <white><act>", "act": "<green>Echoes Act <white><act>", "one-act": "<red>You only have Act 1 so far.",
        "sonar": "<green>Sonar: <white><count></white> heartbeats nearby.",
        "descriptions": {"act_2": "Unlocks Echoes Act 2: sound words you write on the ground.", "act_3": "Unlocks Echoes Act 3: the S-H-I-T rush, 3 FREEZE and Sink.",
                         "loud_heart": "Sound Sticker also silences the target.", "reliable_koichi": "Allies who step on your sound words are healed instead.",
                         "act_four": "Switching Acts has no cooldown."},
    },
    "pt": {
        "name": "Echoes (Koichi)", "summary": "<gray>Um Stand que cresce: sons, armadilhas sonoras e depois peso esmagador.",
        "abilities": names({"switch_act": "Trocar Ato", "sound_stick": "Som Colante", "echo": "Eco", "whisper": "Sussurro", "boing": "BOING", "sizzle": "SIZZLE",
                            "whoosh": "WHOOSH", "shit_rush": "Rajada S-H-I-T", "three_freeze": "3 FREEZE", "sink": "Afundar", "sonar": "Sonar", "freeze_field": "ACT 3 FREEZE"}),
        "shout": {"rush": "<green><bold>S-H-I-T! S-H-I-T!", "freeze": "<green><bold>3 FREEZE!", "freeze-field": "<green><bold>ACT 3 FREEZE!",
                  "boing": "<green>BOING BOING!", "sizzle": "<gold>SIZZLE!", "whoosh": "<aqua>WHOOSH!", "kill": "<green>Cara confiável, né?"},
        "hud": "<green>Ato <white><act>", "act": "<green>Echoes Ato <white><act>", "one-act": "<red>Por enquanto você só tem o Ato 1.",
        "sonar": "<green>Sonar: <white><count></white> batimentos por perto.",
        "descriptions": {"act_2": "Libera o Echoes Ato 2: palavras sonoras que você escreve no chão.", "act_3": "Libera o Echoes Ato 3: a rajada S-H-I-T, o 3 FREEZE e o Afundar.",
                         "loud_heart": "O Som Colante também silencia o alvo.", "reliable_koichi": "Aliados que pisam nas suas palavras sonoras são curados no lugar.",
                         "act_four": "Trocar de Ato não tem recarga."},
    },
    "es": {
        "name": "Echoes (Koichi)", "summary": "<gray>Un Stand que crece: sonidos, trampas sonoras y luego peso aplastante.",
        "abilities": names({"switch_act": "Cambiar Acto", "sound_stick": "Sonido Pegajoso", "echo": "Eco", "whisper": "Susurro", "boing": "BOING", "sizzle": "SIZZLE",
                            "whoosh": "WHOOSH", "shit_rush": "Ráfaga S-H-I-T", "three_freeze": "3 FREEZE", "sink": "Hundir", "sonar": "Sonar", "freeze_field": "ACT 3 FREEZE"}),
        "shout": {"rush": "<green><bold>¡S-H-I-T! ¡S-H-I-T!", "freeze": "<green><bold>¡3 FREEZE!", "freeze-field": "<green><bold>¡ACT 3 FREEZE!",
                  "boing": "<green>¡BOING BOING!", "sizzle": "<gold>¡SIZZLE!", "whoosh": "<aqua>¡WHOOSH!", "kill": "<green>Un tipo confiable, ¿no?"},
        "hud": "<green>Acto <white><act>", "act": "<green>Echoes Acto <white><act>", "one-act": "<red>Por ahora solo tienes el Acto 1.",
        "sonar": "<green>Sonar: <white><count></white> latidos cerca.",
        "descriptions": {"act_2": "Desbloquea Echoes Acto 2: palabras sonoras que escribes en el suelo.", "act_3": "Desbloquea Echoes Acto 3: la ráfaga S-H-I-T, 3 FREEZE y Hundir.",
                         "loud_heart": "El Sonido Pegajoso también silencia al objetivo.", "reliable_koichi": "Los aliados que pisan tus palabras sonoras se curan en su lugar.",
                         "act_four": "Cambiar de Acto no tiene recarga."},
    },
}
PARAMS = {
    "en": {"hits": "hits", "lifetime": "lifetime (s)", "ally-heal": "ally heal", "launch": "launch"},
    "pt": {"hits": "acertos", "lifetime": "duração no chão (s)", "ally-heal": "cura em aliados", "launch": "lançamento"},
    "es": {"hits": "golpes", "lifetime": "duración en el suelo (s)", "ally-heal": "curación a aliados", "launch": "lanzamiento"},
}
