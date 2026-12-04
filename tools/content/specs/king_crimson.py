ID = "king_crimson"
HEADER = "# King Crimson (Diavolo). FORM swaps to Doppio (faster, weaker, Epitaph shows on his forehead). Time Erase makes him untouchable and boosts his next hits."
ABILITIES = """
passive: { doppio-speed: 0.15, doppio-damage: 0.8, dodge-heal: 2.0, erase-bonus: 0.5, hunt: 0.75 }
chop: { cooldown: 4.0, reach: 3.5, damage: 6.0, knockback: 0.4, slow: 0.3, slow-duration: 1.5 }
epitaph: { cooldown: 12.0, duration: 2.0 }
donut_punch: { cooldown: 12.0, reach: 3.0, damage: 9.0, bleed: 1.0, bleed-hits: 4 }
blood_blind: { cooldown: 14.0, range: 8, duration: 2.5, self-cost: 1.0 }
time_erase: { cooldown: 80.0, duration: 4, bonus-window: 2.0 }
toggle_doppio: { cooldown: 3.0 }
quick_slash: { cooldown: 2.5, reach: 3.0, damage: 3.5 }
arm_of_king_crimson: { cooldown: 9.0, reach: 3.5, damage: 6.0, knockback: 0.6 }
"""
STATS = "[{ stat: max-health, add: 2 }, { stat: attack-damage, add: 0.5 }]"
BRANCHES = [
    ("king", "RED_DYE", {"en": "King", "pt": "Rei", "es": "Rey"}),
    ("epitaph", "PINK_DYE", {"en": "Epitaph", "pt": "Epitaph", "es": "Epitaph"}),
    ("doppio", "SPYGLASS", {"en": "Doppio", "pt": "Doppio", "es": "Doppio"}),
]
NODES = {
    "king": [
        N("chop_damage", "RED_DYE", "Crimson Chop", "Golpe Carmesim", "Golpe Carmesí", A("chop", "damage", 0.8), max=3),
        N("chop_slow", "COBWEB", "Reeling", "Cambaleando", "Tambaleando", A("chop", "slow", 0.1)),
        N("chop_cooldown", "CLOCK", "Swift Judgement", "Julgamento Rápido", "Juicio Rápido", A("chop", "cooldown", -0.6)),
        N("donut_damage", "IRON_SWORD", "Straight Through", "De Lado a Lado", "De Lado a Lado", A("donut_punch", "damage", 1.2)),
        N("donut_bleed", "REDSTONE", "Open Wound", "Ferida Aberta", "Herida Abierta", A("donut_punch", "bleed", 0.4)),
        N("donut_cooldown", "COMPASS", "Again", "De Novo", "Otra Vez", A("donut_punch", "cooldown", -1.5)),
        N("attack_damage", "NETHERITE_SCRAP", "The Boss", "O Chefe", "El Jefe", S("attack-damage", 0.5)),
        N("chop_damage_2", "REDSTONE_BLOCK", "Executioner", "Carrasco", "Verdugo", A("chop", "damage", 0.8), requires=["chop_damage"]),
        N("erase_duration", "CLOCK", "Erased Seconds", "Segundos Apagados", "Segundos Borrados", A("time_erase", "duration", 0.5)),
        N("erase_bonus", "DIAMOND_SWORD", "After the Erasure", "Depois do Apagão", "Tras el Borrado", A("passive", "erase-bonus", 0.15)),
        N("erase_cooldown", "RECOVERY_COMPASS", "King of Time", "Rei do Tempo", "Rey del Tiempo", A("time_erase", "cooldown", -8)),
        N("predator", "CROSSBOW", "Predator", "Predador", "Depredador", cost=2),
        N("kings_dominion", "NETHER_STAR", "The King's Dominion", "O Domínio do Rei", "El Dominio del Rey", A("time_erase", "duration", 2), A("time_erase", "bonus-window", 1)),
    ],
    "epitaph": [
        N("epitaph_duration", "PINK_DYE", "See Further", "Ver Mais Longe", "Ver Más Lejos", A("epitaph", "duration", 0.4), max=3),
        N("epitaph_cooldown", "CLOCK", "Constant Vision", "Visão Constante", "Visión Constante", A("epitaph", "cooldown", -1.5)),
        N("dodge_heal", "GLISTERING_MELON_SLICE", "Untouched", "Intocado", "Intacto", A("passive", "dodge-heal", 1)),
        N("blood_duration", "INK_SAC", "Blood in the Eyes", "Sangue nos Olhos", "Sangre en los Ojos", A("blood_blind", "duration", 0.8)),
        N("blood_cooldown", "COMPASS", "Bleed Freely", "Sangrar à Vontade", "Sangrar Libremente", A("blood_blind", "cooldown", -2)),
        N("blood_range", "SPYGLASS", "Long Flick", "Respingo Longo", "Salpicadura Larga", A("blood_blind", "range", 3)),
        N("blood_cost", "APPLE", "Cheap Blood", "Sangue Barato", "Sangre Barata", A("blood_blind", "self-cost", -0.5)),
        N("epitaph_duration_2", "AMETHYST_CLUSTER", "The Future Is Set", "O Futuro Está Decidido", "El Futuro Está Decidido", A("epitaph", "duration", 0.4), requires=["epitaph_duration"]),
        N("health", "GOLDEN_APPLE", "Hidden Boss", "Chefe Escondido", "Jefe Oculto", S("max-health", 1)),
        N("tenacity", "OBSIDIAN", "Paranoia", "Paranoia", "Paranoia", S("tenacity", 0.1)),
        N("armor", "IRON_CHESTPLATE", "Passione", "Passione", "Passione", S("armor", 1)),
        N("knockback", "ANVIL", "Unshaken", "Inabalável", "Inquebrantable", S("knockback-resistance", 0.1)),
        N("epitaph_vision", "ENDER_EYE", "Epitaph's Vision", "Visão do Epitaph", "Visión de Epitaph", A("epitaph", "duration", 1), A("passive", "dodge-heal", 3)),
    ],
    "doppio": [
        N("doppio_speed", "FEATHER", "Running Errands", "Fazendo Recados", "Haciendo Recados", A("passive", "doppio-speed", 0.03), max=3),
        N("doppio_damage", "IRON_SWORD", "Not So Harmless", "Nem Tão Inofensivo", "No Tan Inofensivo", A("passive", "doppio-damage", 0.05)),
        N("slash_damage", "SHEARS", "Sharp Edge", "Lâmina Afiada", "Filo Afilado", A("quick_slash", "damage", 0.6)),
        N("slash_cooldown", "CLOCK", "Quick Hands", "Mãos Rápidas", "Manos Rápidas", A("quick_slash", "cooldown", -0.4)),
        N("arm_damage", "RED_DYE", "Borrowed Arm", "Braço Emprestado", "Brazo Prestado", A("arm_of_king_crimson", "damage", 1)),
        N("arm_cooldown", "COMPASS", "Boss on the Line", "Chefe na Linha", "El Jefe al Teléfono", A("arm_of_king_crimson", "cooldown", -1.5)),
        N("toggle_cooldown", "LEVER", "Quick Swap", "Troca Rápida", "Cambio Rápido", A("toggle_doppio", "cooldown", -1)),
        N("doppio_damage_2", "DIAMOND_SWORD", "Boss's Strength", "Força do Chefe", "Fuerza del Jefe", A("passive", "doppio-damage", 0.05), requires=["doppio_damage"]),
        N("speed", "LEATHER_BOOTS", "Always Running", "Sempre Correndo", "Siempre Corriendo", S("movement-speed", 3)),
        N("attack_speed", "GOLDEN_AXE", "Nervous Hands", "Mãos Nervosas", "Manos Nerviosas", S("attack-speed", 0.1)),
        N("cooldowns", "AMETHYST_SHARD", "Frog Phone", "Telefone de Sapo", "Teléfono Rana", S("cooldown-reduction", 3)),
        N("health_2", "APPLE", "Two Souls", "Duas Almas", "Dos Almas", S("max-health", 1)),
        N("doppio_call", "BELL", "Doppio, My Dear Doppio", "Doppio, Meu Querido Doppio", "Doppio, Mi Querido Doppio", A("passive", "doppio-damage", 0.2), A("passive", "doppio-speed", 0.1)),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
AB = {"en": {"chop": "Chop", "epitaph": "Epitaph", "donut_punch": "Donut Punch", "blood_blind": "Blood Blind", "time_erase": "King Crimson", "toggle_doppio": "Doppio", "quick_slash": "Quick Slash", "arm_of_king_crimson": "Arm of King Crimson"},
      "pt": {"chop": "Golpe", "epitaph": "Epitaph", "donut_punch": "Soco Rosquinha", "blood_blind": "Cegar com Sangue", "time_erase": "King Crimson", "toggle_doppio": "Doppio", "quick_slash": "Corte Rápido", "arm_of_king_crimson": "Braço do King Crimson"},
      "es": {"chop": "Golpe", "epitaph": "Epitaph", "donut_punch": "Puñetazo Rosquilla", "blood_blind": "Cegar con Sangre", "time_erase": "King Crimson", "toggle_doppio": "Doppio", "quick_slash": "Corte Rápido", "arm_of_king_crimson": "Brazo de King Crimson"}}
LANG = {
    "en": {"name": "King Crimson (Diavolo)", "summary": "<gray>Erase time, see the future with Epitaph, and hide as Doppio.", "abilities": names(AB["en"]),
           "shout": {"epitaph": "<light_purple>Epitaph shows what's coming.", "erase": "<dark_red><bold>King Crimson! <red>Time has been erased.", "doppio": "<light_purple>Doppio takes over.",
                     "diavolo": "<dark_red>The boss is back.", "kill": "<dark_red>Only I remain at the top."},
           "hud-doppio": "<light_purple>Doppio",
           "descriptions": {"predator": "You earn XP from killing players, like a predator.", "kings_dominion": "Time Erase lasts two seconds longer and its bonus lingers.",
                            "epitaph_vision": "Epitaph sees much further ahead and dodging heals more.", "doppio_call": "Doppio hits much harder and runs even faster."}},
    "pt": {"name": "King Crimson (Diavolo)", "summary": "<gray>Apague o tempo, veja o futuro com o Epitaph e se esconda como Doppio.", "abilities": names(AB["pt"]),
           "shout": {"epitaph": "<light_purple>O Epitaph mostra o que vem aí.", "erase": "<dark_red><bold>King Crimson! <red>O tempo foi apagado.", "doppio": "<light_purple>O Doppio assume.",
                     "diavolo": "<dark_red>O chefe voltou.", "kill": "<dark_red>Só eu fico no topo."},
           "hud-doppio": "<light_purple>Doppio",
           "descriptions": {"predator": "Você ganha XP matando jogadores, como um predador.", "kings_dominion": "O apagão de tempo dura dois segundos a mais e o bônus fica mais tempo.",
                            "epitaph_vision": "O Epitaph vê bem mais longe e a esquiva cura mais.", "doppio_call": "O Doppio bate bem mais forte e corre ainda mais rápido."}},
    "es": {"name": "King Crimson (Diavolo)", "summary": "<gray>Borra el tiempo, ve el futuro con Epitaph y escóndete como Doppio.", "abilities": names(AB["es"]),
           "shout": {"epitaph": "<light_purple>Epitaph muestra lo que viene.", "erase": "<dark_red><bold>¡King Crimson! <red>El tiempo ha sido borrado.", "doppio": "<light_purple>Doppio toma el control.",
                     "diavolo": "<dark_red>El jefe ha vuelto.", "kill": "<dark_red>Solo yo sigo en la cima."},
           "hud-doppio": "<light_purple>Doppio",
           "descriptions": {"predator": "Ganas XP matando jugadores, como un depredador.", "kings_dominion": "El borrado del tiempo dura dos segundos más y su bonus dura más.",
                            "epitaph_vision": "Epitaph ve mucho más adelante y esquivar cura más.", "doppio_call": "Doppio golpea mucho más fuerte y corre aún más rápido."}},
}
PARAMS = {
    "en": {"doppio-speed": "Doppio speed", "doppio-damage": "Doppio damage", "dodge-heal": "dodge heal", "erase-bonus": "damage after erasing", "bleed": "bleed damage", "bleed-hits": "bleed hits", "self-cost": "own blood cost", "bonus-window": "bonus window (s)", "slow-duration": "slow (s)"},
    "pt": {"doppio-speed": "velocidade do Doppio", "doppio-damage": "dano do Doppio", "dodge-heal": "cura por esquiva", "erase-bonus": "dano depois do apagão", "bleed": "dano do sangramento", "bleed-hits": "acertos do sangramento", "self-cost": "custo de sangue próprio", "bonus-window": "janela do bônus (s)", "slow-duration": "lentidão (s)"},
    "es": {"doppio-speed": "velocidad de Doppio", "doppio-damage": "daño de Doppio", "dodge-heal": "curación por esquiva", "erase-bonus": "daño tras el borrado", "bleed": "daño de sangrado", "bleed-hits": "golpes de sangrado", "self-cost": "coste de sangre propia", "bonus-window": "ventana del bonus (s)", "slow-duration": "lentitud (s)"},
}
