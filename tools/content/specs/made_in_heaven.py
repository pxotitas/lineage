ID = "made_in_heaven"
HEADER = "# Made in Heaven (Enrico Pucci). C-Moon, complete; unlocked from C-Moon. Accelerate only speeds up time for its user (their own sky) and slows everyone around."
ABILITIES = """
passive: { speed-level: 0, fall: 0.5, fist: 3.0, explosion: 1.3 }
afterimage_rush: { cooldown: 12.0, dashes: 4, interval-ticks: 5, distance: 3.5, width: 1.6, damage: 3.0 }
heavens_step: { cooldown: 9.0, steps: 3, distance: 5, interval-ticks: 4, absorption: 0 }
accelerated_knives: { cooldown: 7.0, count: 3, spread: 12, speed: 3.2, damage: 3.0 }
own_speed: { cooldown: 18.0, duration: 5, level: 2 }
accelerate: { cooldown: 120.0, duration: 10, radius: 16, slow: 0.45, sky: 300, cooldowns: 0.5 }
"""
STATS = "[{ stat: max-health, add: 2 }, { stat: movement-speed, add: 3 }]"
BRANCHES = [
    ("speed", "SUGAR", {"en": "Speed", "pt": "Velocidade", "es": "Velocidad"}),
    ("heaven", "FEATHER", {"en": "Heaven", "pt": "Céu", "es": "Cielo"}),
    ("time", "CLOCK", {"en": "Time", "pt": "Tempo", "es": "Tiempo"}),
]
NODES = {
    "speed": [
        N("rush_damage", "IRON_SWORD", "Sharp Images", "Imagens Afiadas", "Imágenes Afiladas", A("afterimage_rush", "damage", 0.6), max=3),
        N("rush_dashes", "FEATHER", "More Images", "Mais Imagens", "Más Imágenes", A("afterimage_rush", "dashes", 1)),
        N("rush_distance", "SUGAR", "Long Dash", "Dash Longo", "Embestida Larga", A("afterimage_rush", "distance", 0.5)),
        N("rush_cooldown", "COMPASS", "Quick Rush", "Rajada Rápida", "Ráfaga Rápida", A("afterimage_rush", "cooldown", -1.5)),
        N("rush_width", "SHEARS", "Wide Cut", "Corte Largo", "Corte Ancho", A("afterimage_rush", "width", 0.3)),
        N("speed_level", "RABBIT_FOOT", "Faster", "Mais Rápido", "Más Rápido", A("own_speed", "level", 1)),
        N("speed_duration", "CLOCK", "Sustained Speed", "Velocidade Constante", "Velocidad Constante", A("own_speed", "duration", 1)),
        N("rush_damage_2", "DIAMOND_SWORD", "Blur", "Borrão", "Borrón", A("afterimage_rush", "damage", 0.6), requires=["rush_damage"]),
        N("fist", "IRON_INGOT", "Empty Hand", "Mão Vazia", "Mano Vacía", A("passive", "fist", 0.5)),
        N("speed_cooldown", "SUGAR_CANE", "Second Wind", "Segundo Fôlego", "Segundo Aire", A("own_speed", "cooldown", -2)),
        N("velocity", "LEATHER_BOOTS", "Velocity", "Velocidade Pura", "Velocidad Pura", S("movement-speed", 3)),
        N("prime", "ANVIL", "Prime Number", "Número Primo", "Número Primo", S("knockback-resistance", 0.1)),
        N("untouchable", "NETHER_STAR", "Untouchable", "Intocável", "Intocable", A("afterimage_rush", "cooldown", 1), cost=3),
    ],
    "heaven": [
        N("step_count", "FEATHER", "More Steps", "Mais Passos", "Más Pasos", A("heavens_step", "steps", 1), max=3),
        N("step_distance", "ENDER_PEARL", "Long Steps", "Passos Longos", "Pasos Largos", A("heavens_step", "distance", 1)),
        N("step_cooldown", "COMPASS", "Quick Steps", "Passos Rápidos", "Pasos Rápidos", A("heavens_step", "cooldown", -1)),
        N("knife_count", "IRON_SWORD", "More Knives", "Mais Facas", "Más Cuchillos", A("accelerated_knives", "count", 1)),
        N("knife_damage", "FLINT", "Sharp Knives", "Facas Afiadas", "Cuchillos Afilados", A("accelerated_knives", "damage", 0.6)),
        N("knife_speed", "ARROW", "Faster Knives", "Facas Mais Rápidas", "Cuchillos Más Rápidos", P("accelerated_knives", "speed", 15)),
        N("knife_cooldown", "CLOCK", "Quick Throw", "Arremesso Rápido", "Lanzamiento Rápido", A("accelerated_knives", "cooldown", -1)),
        N("step_count_2", "PHANTOM_MEMBRANE", "Endless Stairs", "Escada Sem Fim", "Escalera Sin Fin", A("heavens_step", "steps", 1), requires=["step_count"]),
        N("feather_fall", "FEATHER", "Landing", "Aterrissagem", "Aterrizaje", A("passive", "fall", -0.15)),
        N("knife_count_2", "NETHERITE_SWORD", "Knife Storm", "Chuva de Facas", "Lluvia de Cuchillos", A("accelerated_knives", "count", 1), requires=["knife_count"]),
        N("pucci", "LEATHER_CHESTPLATE", "Priest's Robe", "Batina", "Sotana", S("armor", 1)),
        N("green_dolphin", "APPLE", "Green Dolphin", "Green Dolphin", "Green Dolphin", S("max-health", 1)),
        N("stairway", "NETHER_STAR", "Stairway to Heaven", "Escada pro Céu", "Escalera al Cielo", A("heavens_step", "absorption", 4), cost=3),
    ],
    "time": [
        N("acc_duration", "CLOCK", "Faster Time", "Tempo Mais Rápido", "Tiempo Más Rápido", A("accelerate", "duration", 1), max=3),
        N("acc_radius", "ENDER_EYE", "Wider World", "Mundo Maior", "Mundo Más Grande", A("accelerate", "radius", 3)),
        N("acc_slow", "COBWEB", "Left Behind", "Deixados Pra Trás", "Dejados Atrás", A("accelerate", "slow", 0.08)),
        N("acc_cooldown", "COMPASS", "Time Lord", "Senhor do Tempo", "Señor del Tiempo", A("accelerate", "cooldown", -10)),
        N("acc_cooldowns", "REPEATER", "Clockwork", "Engrenagem", "Engranaje", A("accelerate", "cooldowns", -0.08)),
        N("clock", "CLOCK", "Tidal Lock", "Rotação Sincronizada", "Rotación Sincrónica", S("cooldown-reduction", 3)),
        N("dense", "GOLDEN_APPLE", "Dense", "Denso", "Denso", S("max-health", 1)),
        N("acc_duration_2", "RECOVERY_COMPASS", "Heaven Reached", "Céu Alcançado", "Cielo Alcanzado", A("accelerate", "duration", 1), requires=["acc_duration"]),
        N("blast_guard", "OBSIDIAN", "Blast Guard", "Proteção Contra Explosões", "Protección Contra Explosiones", A("passive", "explosion", -0.1)),
        N("clock_2", "COMPARATOR", "Accelerated Mind", "Mente Acelerada", "Mente Acelerada", S("cooldown-reduction", 3), requires=["clock"]),
        N("stubborn", "CRYING_OBSIDIAN", "Stubborn", "Teimoso", "Terco", S("tenacity", 0.1)),
        N("diary", "WRITABLE_BOOK", "DIO's Diary", "Diário do DIO", "Diario de DIO", S("max-health", 1)),
        N("new_universe", "NETHER_STAR", "New Universe", "Universo Novo", "Universo Nuevo", A("accelerate", "cooldown", 20), cost=3),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
AB = {"en": {"afterimage_rush": "Afterimage Rush", "heavens_step": "Heaven's Step", "accelerated_knives": "Accelerated Knives", "own_speed": "Own Speed", "accelerate": "Accelerate"},
      "pt": {"afterimage_rush": "Rajada de Imagens", "heavens_step": "Passo do Céu", "accelerated_knives": "Facas Aceleradas", "own_speed": "Velocidade Própria", "accelerate": "Aceleração"},
      "es": {"afterimage_rush": "Ráfaga de Imágenes", "heavens_step": "Paso del Cielo", "accelerated_knives": "Cuchillos Acelerados", "own_speed": "Velocidad Propia", "accelerate": "Aceleración"}}
LANG = {
    "en": {"name": "Made in Heaven (Pucci)", "summary": "<gray>C-Moon, complete. Time itself speeds up for you.", "abilities": names(AB["en"]),
           "shout": {"accelerate": "<aqua><bold>MADE IN HEAVEN!", "reset": "<aqua>The universe starts over.", "kill": "<aqua>Your fate was already decided."},
           "descriptions": {"untouchable": "Afterimage Rush makes you untouchable while it lasts, but recharges slower.",
                            "stairway": "Every Heaven's Step gives you absorption hearts.",
                            "new_universe": "When Accelerate ends, the universe resets: your other cooldowns are cleared and you heal fully. It recharges slower."}},
    "pt": {"name": "Made in Heaven (Pucci)", "summary": "<gray>O C-Moon completo. O próprio tempo acelera pra você.", "abilities": names(AB["pt"]),
           "shout": {"accelerate": "<aqua><bold>MADE IN HEAVEN!", "reset": "<aqua>O universo recomeça.", "kill": "<aqua>Seu destino já estava decidido."},
           "descriptions": {"untouchable": "A Rajada de Imagens te deixa intocável enquanto dura, mas demora mais pra recarregar.",
                            "stairway": "Cada Passo do Céu te dá corações de absorção.",
                            "new_universe": "Quando a Aceleração acaba, o universo recomeça: suas outras recargas zeram e você cura tudo. Demora mais pra recarregar."}},
    "es": {"name": "Made in Heaven (Pucci)", "summary": "<gray>C-Moon, completo. El propio tiempo se acelera para ti.", "abilities": names(AB["es"]),
           "shout": {"accelerate": "<aqua><bold>¡MADE IN HEAVEN!", "reset": "<aqua>El universo vuelve a empezar.", "kill": "<aqua>Tu destino ya estaba decidido."},
           "descriptions": {"untouchable": "Ráfaga de Imágenes te vuelve intocable mientras dura, pero tarda más en recargarse.",
                            "stairway": "Cada Paso del Cielo te da corazones de absorción.",
                            "new_universe": "Cuando termina la Aceleración, el universo se reinicia: tus otras recargas se reinician y te curas por completo. Tarda más en recargarse."}},
}
PARAMS = {
    "en": {"speed-level": "speed level", "dashes": "dashes", "steps": "steps", "absorption": "absorption", "slow": "slow", "sky": "sky speed", "cooldowns": "cooldowns while accelerated"},
    "pt": {"speed-level": "nível de velocidade", "dashes": "dashes", "steps": "passos", "absorption": "absorção", "slow": "lentidão", "sky": "velocidade do céu", "cooldowns": "recargas acelerado"},
    "es": {"speed-level": "nivel de velocidad", "dashes": "embestidas", "steps": "pasos", "absorption": "absorción", "slow": "lentitud", "sky": "velocidad del cielo", "cooldowns": "recargas acelerado"},
}
