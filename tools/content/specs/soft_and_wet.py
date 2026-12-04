ID = "soft_and_wet"
HEADER = "# Soft & Wet (Josuke Higashikata, Gappy). Slow bubbles that steal friction, sight or sound; water-speed multiplies their speed under water."
ABILITIES = """
passive: { water-speed: 2.0, plunder-heal: 1.5 }
steal_friction: { cooldown: 6.0, speed: 0.35, bubbles: 1, lifetime-ticks: 60, duration: 2, slide: 0.45 }
steal_sight: { cooldown: 12.0, speed: 0.35, bubbles: 1, lifetime-ticks: 60, duration: 2 }
steal_sound: { cooldown: 14.0, speed: 0.35, bubbles: 1, lifetime-ticks: 60, duration: 2 }
bubble_float: { cooldown: 12.0, duration: 3, lift: 1 }
go_beyond: { cooldown: 90.0, range: 30, damage: 14.0 }
"""
STATS = "[{ stat: max-health, add: 1 }, { stat: movement-speed, add: 2 }]"
BRANCHES = [
    ("plunder", "HEART_OF_THE_SEA", {"en": "Plunder", "pt": "Roubo", "es": "Robo"}),
    ("bubbles", "PRISMARINE_CRYSTALS", {"en": "Bubbles", "pt": "Bolhas", "es": "Burbujas"}),
    ("go_beyond", "NAUTILUS_SHELL", {"en": "Go Beyond", "pt": "Go Beyond", "es": "Go Beyond"}),
]
BUBBLES = ["steal_friction", "steal_sight", "steal_sound"]
def every(param, value): return [A(b, param, value) for b in BUBBLES]
NODES = {
    "plunder": [
        N("friction_duration", "ICE", "Slippery", "Escorregadio", "Resbaladizo", A("steal_friction", "duration", 0.4), max=3),
        N("sight_duration", "INK_SAC", "Total Darkness", "Escuridão Total", "Oscuridad Total", A("steal_sight", "duration", 0.5)),
        N("sound_duration", "SCULK_SENSOR", "Deafening Silence", "Silêncio Ensurdecedor", "Silencio Ensordecedor", A("steal_sound", "duration", 0.5)),
        N("slide", "PACKED_ICE", "No Grip", "Sem Atrito", "Sin Agarre", A("steal_friction", "slide", 0.1)),
        N("friction_cooldown", "CLOCK", "Quick Theft", "Roubo Rápido", "Robo Rápido", A("steal_friction", "cooldown", -0.8)),
        N("sight_cooldown", "COMPASS", "Lights Out", "Luzes Apagadas", "Luces Fuera", A("steal_sight", "cooldown", -1.5)),
        N("sound_cooldown", "NOTE_BLOCK", "Hush", "Psiu", "Shh", A("steal_sound", "cooldown", -1.5)),
        N("friction_duration_2", "BLUE_ICE", "Ice Rink", "Pista de Gelo", "Pista de Hielo", A("steal_friction", "duration", 0.4), requires=["friction_duration"]),
        N("plunder_heal", "GLISTERING_MELON_SLICE", "Spoils", "Despojos", "Botín", A("passive", "plunder-heal", 0.5)),
        N("sight_duration_2", "BLACK_DYE", "Pitch Black", "Breu", "Negro Absoluto", A("steal_sight", "duration", 0.5), requires=["sight_duration"]),
        N("tenacity", "OBSIDIAN", "Gappy's Grit", "Garra do Gappy", "Garra de Gappy", S("tenacity", 0.1)),
        N("plunder", "GOLD_INGOT", "Thief's Reward", "Recompensa do Ladrão", "Recompensa del Ladrón", cost=2),
        N("double_steal", "NETHER_STAR", "Double Steal", "Roubo Duplo", "Robo Doble"),
    ],
    "bubbles": [
        N("bubble_speed", "PRISMARINE_CRYSTALS", "Faster Bubbles", "Bolhas Mais Rápidas", "Burbujas Más Rápidas", *every("speed", 0.05), max=3),
        N("bubble_lifetime", "CLOCK", "Sturdy Bubbles", "Bolhas Resistentes", "Burbujas Resistentes", *every("lifetime-ticks", 20)),
        N("water_speed", "WATER_BUCKET", "In My Element", "No Meu Elemento", "En Mi Elemento", A("passive", "water-speed", 0.5)),
        N("friction_bubbles", "SLIME_BALL", "Friction Swarm", "Enxame de Atrito", "Enjambre de Fricción", A("steal_friction", "bubbles", 1), cost=2),
        N("sight_bubbles", "INK_SAC", "Blinding Swarm", "Enxame Cegante", "Enjambre Cegador", A("steal_sight", "bubbles", 1), cost=2),
        N("sound_bubbles", "AMETHYST_SHARD", "Silent Swarm", "Enxame Silencioso", "Enjambre Silencioso", A("steal_sound", "bubbles", 1), cost=2),
        N("float_duration", "FEATHER", "Long Float", "Flutuar Mais", "Flotar Más", A("bubble_float", "duration", 1)),
        N("bubble_speed_2", "PRISMARINE_SHARD", "Bubble Jet", "Jato de Bolhas", "Chorro de Burbujas", *every("speed", 0.05), requires=["bubble_speed"]),
        N("float_cooldown", "COMPASS", "Up and Away", "Pra Cima", "Arriba y Lejos", A("bubble_float", "cooldown", -2)),
        N("float_lift", "PHANTOM_MEMBRANE", "Higher", "Mais Alto", "Más Alto", A("bubble_float", "lift", 1)),
        N("speed", "LEATHER_BOOTS", "Sailor Steps", "Passos de Marinheiro", "Pasos de Marinero", S("movement-speed", 3)),
        N("health", "APPLE", "Wall Eyes Survivor", "Sobrevivente dos Olhos da Parede", "Superviviente de los Ojos del Muro", S("max-health", 1)),
        N("bubble_barrier", "TURTLE_HELMET", "Bubble Barrier", "Barreira de Bolhas", "Barrera de Burbujas", S("armor", 2), S("knockback-resistance", 0.1)),
    ],
    "go_beyond": [
        N("beyond_damage", "NAUTILUS_SHELL", "Spinning Line", "Linha Girando", "Línea Giratoria", A("go_beyond", "damage", 1.5), max=3),
        N("beyond_range", "SPYGLASS", "Far Beyond", "Muito Além", "Mucho Más Allá", A("go_beyond", "range", 6)),
        N("beyond_cooldown", "CLOCK", "Again Beyond", "Além de Novo", "Más Allá Otra Vez", A("go_beyond", "cooldown", -8)),
        N("attack_damage", "IRON_SWORD", "Rotating Fists", "Punhos Giratórios", "Puños Giratorios", S("attack-damage", 0.5)),
        N("attack_speed", "GOLDEN_AXE", "Swift Hands", "Mãos Ligeiras", "Manos Ligeras", S("attack-speed", 0.1)),
        N("cooldowns", "AMETHYST_SHARD", "Focus", "Foco", "Enfoque", S("cooldown-reduction", 3)),
        N("knockback", "ANVIL", "Grounded", "Firme no Chão", "Firme en el Suelo", S("knockback-resistance", 0.1)),
        N("beyond_damage_2", "HEART_OF_THE_SEA", "The Rotation", "A Rotação", "La Rotación", A("go_beyond", "damage", 1.5), requires=["beyond_damage"]),
        N("beyond_cooldown_2", "RECOVERY_COMPASS", "Beyond Again", "Além Outra Vez", "Más Allá de Nuevo", A("go_beyond", "cooldown", -8), requires=["beyond_cooldown"]),
        N("health_2", "GOLDEN_APPLE", "Two Memories", "Duas Memórias", "Dos Memorias", S("max-health", 1)),
        N("armor", "IRON_CHESTPLATE", "Morioh Jacket", "Jaqueta de Morioh", "Chaqueta de Morioh", S("armor", 1)),
        N("tenacity_2", "NETHERITE_SCRAP", "Hard Head", "Cabeça Dura", "Cabeza Dura", S("tenacity", 0.1)),
        N("doesnt_exist", "ENDER_PEARL", "It Doesn't Exist", "Não Existe", "No Existe"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Soft & Wet (Gappy)", "summary": "<gray>Slow bubbles that steal friction, sight or sound. Go Beyond can't be seen coming.",
           "abilities": names({"steal_friction": "Steal Friction", "steal_sight": "Steal Sight", "steal_sound": "Steal Sound", "bubble_float": "Bubble Float", "go_beyond": "Go Beyond"}),
           "shout": {"beyond": "<aqua><bold>Soft & Wet: Go Beyond.", "kill": "<aqua>Plundered."},
           "descriptions": {"plunder": "Every theft heals you a little.", "double_steal": "Each bubble also steals the next thing: friction, then sight, then sound.",
                            "doesnt_exist": "Go Beyond goes through walls.", "friction_bubbles": "Steal Friction fires one more bubble.",
                            "sight_bubbles": "Steal Sight fires one more bubble.", "sound_bubbles": "Steal Sound fires one more bubble."}},
    "pt": {"name": "Soft & Wet (Gappy)", "summary": "<gray>Bolhas lentas que roubam atrito, visão ou som. O Go Beyond não dá pra ver chegando.",
           "abilities": names({"steal_friction": "Roubar Atrito", "steal_sight": "Roubar Visão", "steal_sound": "Roubar Som", "bubble_float": "Bolha Flutuante", "go_beyond": "Go Beyond"}),
           "shout": {"beyond": "<aqua><bold>Soft & Wet: Go Beyond.", "kill": "<aqua>Roubado."},
           "descriptions": {"plunder": "Cada roubo te cura um pouco.", "double_steal": "Cada bolha também rouba a próxima coisa: atrito, depois visão, depois som.",
                            "doesnt_exist": "O Go Beyond atravessa paredes.", "friction_bubbles": "O Roubar Atrito solta uma bolha a mais.",
                            "sight_bubbles": "O Roubar Visão solta uma bolha a mais.", "sound_bubbles": "O Roubar Som solta uma bolha a mais."}},
    "es": {"name": "Soft & Wet (Gappy)", "summary": "<gray>Burbujas lentas que roban fricción, vista o sonido. Go Beyond no se ve venir.",
           "abilities": names({"steal_friction": "Robar Fricción", "steal_sight": "Robar Vista", "steal_sound": "Robar Sonido", "bubble_float": "Burbuja Flotante", "go_beyond": "Go Beyond"}),
           "shout": {"beyond": "<aqua><bold>Soft & Wet: Go Beyond.", "kill": "<aqua>Robado."},
           "descriptions": {"plunder": "Cada robo te cura un poco.", "double_steal": "Cada burbuja también roba lo siguiente: fricción, luego vista, luego sonido.",
                            "doesnt_exist": "Go Beyond atraviesa paredes.", "friction_bubbles": "Robar Fricción lanza una burbuja más.",
                            "sight_bubbles": "Robar Vista lanza una burbuja más.", "sound_bubbles": "Robar Sonido lanza una burbuja más."}},
}
PARAMS = {
    "en": {"water-speed": "speed under water", "plunder-heal": "heal per theft", "bubbles": "bubbles", "lifetime-ticks": "bubble lifetime (ticks)", "slide": "slide", "lift": "lift"},
    "pt": {"water-speed": "velocidade debaixo d'água", "plunder-heal": "cura por roubo", "bubbles": "bolhas", "lifetime-ticks": "vida da bolha (ticks)", "slide": "deslize", "lift": "subida"},
    "es": {"water-speed": "velocidad bajo el agua", "plunder-heal": "curación por robo", "bubbles": "burbujas", "lifetime-ticks": "vida de la burbuja (ticks)", "slide": "deslizamiento", "lift": "elevación"},
}
