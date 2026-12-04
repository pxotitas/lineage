ID = "d4c"
HEADER = "# D4C (Funny Valentine). Copies of himself from other dimensions. The first hit on someone every napkin-every seconds deals napkin-bonus more. With the whole Saint's Corpse (unlock love_train), Love Train replaces Parallel Army."
ABILITIES = """
passive: { napkin-bonus: 0.3, napkin-every: 30, misfortune: 0.5 }
d4c_strike: { cooldown: 3.5, reach: 3.5, damage: 5.0 }
dimension_hop: { cooldown: 10.0, range: 7, grace: 0.5 }
other_self: { cooldown: 18.0, max-copies: 1, lifetime: 30 }
parallel_swap: { cooldown: 12.0, heal: 0.3 }
parallel_army: { cooldown: 90.0, range: 16, count: 4, damage: 6.0, speed: 0.45, lifetime: 6 }
love_train: { cooldown: 120.0, duration: 6 }
"""
STATS = "[{ stat: max-health, add: 2 }]"
BRANCHES = [
    ("dirty_deeds", "WHITE_BANNER", {"en": "Dirty Deeds", "pt": "Dirty Deeds", "es": "Dirty Deeds"}),
    ("dimensions", "ENDER_PEARL", {"en": "Dimensions", "pt": "Dimensões", "es": "Dimensiones"}),
    ("president", "GOLD_INGOT", {"en": "President", "pt": "Presidente", "es": "Presidente"}),
]
NODES = {
    "dirty_deeds": [
        N("strike_damage", "IRON_SWORD", "Clean Chop", "Golpe Limpo", "Golpe Limpio", A("d4c_strike", "damage", 0.6), max=3),
        N("napkin_bonus", "PAPER", "The First Napkin", "O Primeiro Guardanapo", "La Primera Servilleta", A("passive", "napkin-bonus", 0.1)),
        N("strike_cooldown", "CLOCK", "Quick Deed", "Ação Rápida", "Acción Rápida", A("d4c_strike", "cooldown", -0.4)),
        N("army_count", "ARMOR_STAND", "More of Me", "Mais de Mim", "Más de Mí", A("parallel_army", "count", 1), cost=2),
        N("army_damage", "TNT", "Same Thing Meets", "A Mesma Coisa se Encontra", "Lo Mismo se Encuentra", A("parallel_army", "damage", 1)),
        N("army_speed", "SUGAR", "Rushing Copies", "Cópias Apressadas", "Copias Apresuradas", A("parallel_army", "speed", 0.08)),
        N("army_range", "SPYGLASS", "Wide Reach", "Alcance Amplo", "Alcance Amplio", A("parallel_army", "range", 4)),
        N("strike_damage_2", "DIAMOND_SWORD", "Patriot", "Patriota", "Patriota", A("d4c_strike", "damage", 0.6), requires=["strike_damage"]),
        N("army_cooldown", "RECOVERY_COMPASS", "Endless Worlds", "Mundos sem Fim", "Mundos sin Fin", A("parallel_army", "cooldown", -10)),
        N("napkin_every", "CLOCK", "Always First", "Sempre Primeiro", "Siempre Primero", A("passive", "napkin-every", -8)),
        N("attack_damage", "NETHERITE_SCRAP", "For My Country", "Pelo Meu País", "Por Mi País", S("attack-damage", 0.5)),
        N("attack_speed", "GOLDEN_AXE", "Decisive", "Decisivo", "Decisivo", S("attack-speed", 0.1)),
        N("dirty_deeds_done", "NETHER_STAR", "Done Dirt Cheap", "Done Dirt Cheap", "Done Dirt Cheap", A("parallel_army", "count", 3), A("parallel_army", "damage", 2)),
    ],
    "dimensions": [
        N("hop_range", "ENDER_PEARL", "Further Hop", "Salto Mais Longe", "Salto Más Lejos", A("dimension_hop", "range", 1.5), max=3),
        N("hop_cooldown", "CLOCK", "Between Worlds", "Entre Mundos", "Entre Mundos", A("dimension_hop", "cooldown", -1.5)),
        N("hop_grace", "SHIELD", "Untouched", "Intocado", "Intacto", A("dimension_hop", "grace", 0.25)),
        N("copy_lifetime", "CLOCK", "Patient Copy", "Cópia Paciente", "Copia Paciente", A("other_self", "lifetime", 10)),
        N("copy_cooldown", "COMPASS", "Another Me", "Outro Eu", "Otro Yo", A("other_self", "cooldown", -3)),
        N("max_copies", "ARMOR_STAND", "Two of Me", "Dois de Mim", "Dos de Mí", A("other_self", "max-copies", 1), cost=2),
        N("swap_heal", "GLISTERING_MELON_SLICE", "Fresh Body", "Corpo Novo", "Cuerpo Nuevo", A("parallel_swap", "heal", 0.1)),
        N("hop_range_2", "ENDER_EYE", "Flag Between Worlds", "Bandeira Entre Mundos", "Bandera Entre Mundos", A("dimension_hop", "range", 1.5), requires=["hop_range"]),
        N("swap_cooldown", "RECOVERY_COMPASS", "Swap Again", "Trocar de Novo", "Cambiar Otra Vez", A("parallel_swap", "cooldown", -2)),
        N("speed", "LEATHER_BOOTS", "Quick Step", "Passo Rápido", "Paso Rápido", S("movement-speed", 3)),
        N("cooldowns", "AMETHYST_SHARD", "Dimensional Ease", "Facilidade Dimensional", "Facilidad Dimensional", S("cooldown-reduction", 3)),
        N("tenacity", "OBSIDIAN", "Resolve", "Determinação", "Determinación", S("tenacity", 0.1)),
        N("parallel_life", "TOTEM_OF_UNDYING", "Parallel Life", "Vida Paralela", "Vida Paralela", A("parallel_swap", "heal", 0.4), A("other_self", "max-copies", 1)),
    ],
    "president": [
        N("health", "APPLE", "Presidential Health", "Saúde Presidencial", "Salud Presidencial", S("max-health", 1), max=3),
        N("armor", "IRON_CHESTPLATE", "Fine Suit", "Terno Fino", "Traje Fino", S("armor", 1)),
        N("knockback", "ANVIL", "Unshaken", "Inabalável", "Inquebrantable", S("knockback-resistance", 0.1)),
        N("misfortune", "BLACK_DYE", "Misfortune", "Infortúnio", "Desgracia", A("passive", "misfortune", 0.1)),
        N("love_duration", "GOLD_BLOCK", "Long Train", "Trem Longo", "Tren Largo", A("love_train", "duration", 1)),
        N("love_cooldown", "CLOCK", "Next Train", "Próximo Trem", "Próximo Tren", A("love_train", "cooldown", -15)),
        N("tenacity_2", "CRYING_OBSIDIAN", "For America", "Pela América", "Por América", S("tenacity", 0.1)),
        N("health_2", "GOLDEN_APPLE", "The Corpse's Blessing", "Bênção do Cadáver", "Bendición del Cadáver", S("max-health", 1), requires=["health"]),
        N("armor_2", "CHAINMAIL_CHESTPLATE", "Bodyguards", "Guarda-costas", "Guardaespaldas", S("armor", 1), requires=["armor"]),
        N("misfortune_2", "WITHER_ROSE", "Redirected Fate", "Destino Desviado", "Destino Desviado", A("passive", "misfortune", 0.1), requires=["misfortune"]),
        N("speed_2", "FEATHER", "Statesman's Stride", "Passo de Estadista", "Paso de Estadista", S("movement-speed", 3)),
        N("knockback_2", "IRON_BLOCK", "Steady", "Firme", "Firme", S("knockback-resistance", 0.1)),
        N("my_country", "WHITE_BANNER", "My Country First", "Meu País Primeiro", "Mi País Primero", A("love_train", "duration", 3), A("passive", "misfortune", 0.3)),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
AB = {"en": {"d4c_strike": "D4C Strike", "dimension_hop": "Dimension Hop", "other_self": "Other Self", "parallel_swap": "Parallel Swap", "parallel_army": "Parallel Army", "love_train": "Love Train"},
      "pt": {"d4c_strike": "Golpe D4C", "dimension_hop": "Troca de Dimensão", "other_self": "Outro Eu", "parallel_swap": "Cópia Paralela", "parallel_army": "Exército Paralelo", "love_train": "Love Train"},
      "es": {"d4c_strike": "Golpe D4C", "dimension_hop": "Salto Dimensional", "other_self": "Otro Yo", "parallel_swap": "Cambio Paralelo", "parallel_army": "Ejército Paralelo", "love_train": "Love Train"}}
LANG = {
    "en": {"name": "D4C (Valentine)", "summary": "<gray>Copies of yourself from other dimensions. With the whole Saint's Corpse, the Love Train.", "abilities": names(AB["en"]),
           "shout": {"dojyaaan": "<aqua>Dojyaaan~", "napkin": "<gold>The first napkin always goes to whoever takes it.", "swap": "<aqua>Another me takes over.",
                     "army": "<aqua><bold>Dirty Deeds Done Dirt Cheap!", "love-train": "<gold><bold>LOVE TRAIN!", "kill": "<aqua>For my country."},
           "no-room": "<red>No room in the next dimension.", "no-copy": "<red>There's no other you nearby.",
           "descriptions": {"army_count": "Parallel Army brings one more copy.", "max_copies": "Other Self can keep one more copy around.",
                            "dirty_deeds_done": "Parallel Army brings three more copies and they burst harder.", "parallel_life": "Parallel Swap heals much more and you can keep another copy.",
                            "my_country": "Love Train lasts much longer and sends back more misfortune."}},
    "pt": {"name": "D4C (Valentine)", "summary": "<gray>Cópias de si mesmo de outras dimensões. Com o Cadáver Santo inteiro, o Love Train.", "abilities": names(AB["pt"]),
           "shout": {"dojyaaan": "<aqua>Dojyaaan~", "napkin": "<gold>O primeiro guardanapo é sempre de quem pega.", "swap": "<aqua>Outro eu assume.",
                     "army": "<aqua><bold>Dirty Deeds Done Dirt Cheap!", "love-train": "<gold><bold>LOVE TRAIN!", "kill": "<aqua>Pelo meu país."},
           "no-room": "<red>Sem espaço na outra dimensão.", "no-copy": "<red>Não tem outro você por perto.",
           "descriptions": {"army_count": "O Exército Paralelo traz uma cópia a mais.", "max_copies": "O Outro Eu pode manter uma cópia a mais.",
                            "dirty_deeds_done": "O Exército Paralelo traz três cópias a mais e elas explodem mais forte.", "parallel_life": "A Cópia Paralela cura bem mais e você pode manter outra cópia.",
                            "my_country": "O Love Train dura bem mais e devolve mais infortúnio."}},
    "es": {"name": "D4C (Valentine)", "summary": "<gray>Copias de ti mismo de otras dimensiones. Con el Cadáver Santo completo, el Love Train.", "abilities": names(AB["es"]),
           "shout": {"dojyaaan": "<aqua>Dojyaaan~", "napkin": "<gold>La primera servilleta siempre es de quien la toma.", "swap": "<aqua>Otro yo toma el relevo.",
                     "army": "<aqua><bold>¡Dirty Deeds Done Dirt Cheap!", "love-train": "<gold><bold>¡LOVE TRAIN!", "kill": "<aqua>Por mi país."},
           "no-room": "<red>No hay espacio en la otra dimensión.", "no-copy": "<red>No hay otro tú cerca.",
           "descriptions": {"army_count": "El Ejército Paralelo trae una copia más.", "max_copies": "Otro Yo puede mantener una copia más.",
                            "dirty_deeds_done": "El Ejército Paralelo trae tres copias más y estallan más fuerte.", "parallel_life": "El Cambio Paralelo cura mucho más y puedes mantener otra copia.",
                            "my_country": "Love Train dura mucho más y devuelve más desgracia."}},
}
PARAMS = {
    "en": {"napkin-bonus": "first napkin bonus", "napkin-every": "first napkin every (s)", "misfortune": "misfortune returned", "grace": "grace (s)", "max-copies": "copies", "heal": "heal"},
    "pt": {"napkin-bonus": "bônus do primeiro guardanapo", "napkin-every": "primeiro guardanapo a cada (s)", "misfortune": "infortúnio devolvido", "grace": "proteção (s)", "max-copies": "cópias", "heal": "cura"},
    "es": {"napkin-bonus": "bonus de la primera servilleta", "napkin-every": "primera servilleta cada (s)", "misfortune": "desgracia devuelta", "grace": "protección (s)", "max-copies": "copias", "heal": "curación"},
}
