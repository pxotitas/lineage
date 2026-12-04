ID = "weather_report"
HEADER = "# Weather Report (Wes Bluemarine). Controls the weather around him. Stronger in rain or snow, 30% weaker in the Nether and the End."
ABILITIES = """
passive: { weather-weakness: 0.7, storm-damage: 1.15 }
lightning: { cooldown: 6.0, range: 18, damage: 5.0, chain: 0, chain-range: 5 }
gust: { cooldown: 8.0, range: 7, degrees: 70, push: 1.6, lift: 0.4, damage: 2.0, frogs: 0 }
pure_oxygen: { cooldown: 14.0, range: 10, radius: 4, duration: 5, damage: 1.0, nausea: 4 }
cloud_suit: { cooldown: 16.0, duration: 6, absorption: 1, slow-fall: 1 }
heavy_weather: { cooldown: 120.0, radius: 14, duration: 8, slow: 0.5, snail: 2.0, damage: 0.5 }
"""
STATS = "[{ stat: max-health, add: 2 }]"
BRANCHES = [
    ("storm", "LIGHTNING_ROD", {"en": "Storm", "pt": "Tempestade", "es": "Tormenta"}),
    ("air", "FEATHER", {"en": "Air", "pt": "Ar", "es": "Aire"}),
    ("heavy", "PRISMARINE_CRYSTALS", {"en": "Heavy Weather", "pt": "Heavy Weather", "es": "Heavy Weather"}),
]
NODES = {
    "storm": [
        N("lightning_damage", "LIGHTNING_ROD", "Thunderbolt", "Relâmpago", "Relámpago", A("lightning", "damage", 0.8), max=3),
        N("lightning_range", "SPYGLASS", "Far Storm", "Tempestade Distante", "Tormenta Lejana", A("lightning", "range", 4)),
        N("lightning_cooldown", "CLOCK", "Static", "Estática", "Estática", A("lightning", "cooldown", -0.8)),
        N("gust_push", "PISTON", "Gale", "Vendaval", "Vendaval", A("gust", "push", 0.3)),
        N("gust_damage", "WIND_CHARGE", "Cutting Wind", "Vento Cortante", "Viento Cortante", A("gust", "damage", 1.0)),
        N("gust_range", "FEATHER", "Long Gust", "Rajada Longa", "Ráfaga Larga", A("gust", "range", 2)),
        N("gust_cooldown", "COMPASS", "Second Wind", "Segundo Fôlego", "Segundo Aliento", A("gust", "cooldown", -1)),
        N("lightning_chain", "COPPER_INGOT", "Forked Lightning", "Raio Bifurcado", "Rayo Bifurcado", A("lightning", "chain", 1), requires=["lightning_damage"]),
        N("gust_lift", "PHANTOM_MEMBRANE", "Updraft", "Corrente Ascendente", "Corriente Ascendente", A("gust", "lift", 0.2)),
        N("storm_damage", "TRIDENT", "Eye of the Storm", "Olho da Tempestade", "Ojo de la Tormenta", A("passive", "storm-damage", 0.05)),
        N("lightning_chain_range", "IRON_CHAIN", "Conductor", "Condutor", "Conductor", A("lightning", "chain-range", 2)),
        N("grounded", "IRON_BOOTS", "Grounded", "Aterrado", "Aterrizado", S("knockback-resistance", 0.1)),
        N("frog_rain", "NETHER_STAR", "Frog Rain", "Chuva de Sapos", "Lluvia de Ranas", A("gust", "frogs", 4), cost=3),
    ],
    "air": [
        N("oxygen_damage", "GLASS_BOTTLE", "Toxic Air", "Ar Tóxico", "Aire Tóxico", A("pure_oxygen", "damage", 0.3), max=3),
        N("oxygen_radius", "GLASS", "Thin Air", "Ar Rarefeito", "Aire Enrarecido", A("pure_oxygen", "radius", 1)),
        N("oxygen_duration", "CLOCK", "Lingering Air", "Ar Persistente", "Aire Persistente", A("pure_oxygen", "duration", 1)),
        N("oxygen_cooldown", "COMPASS", "Deep Breath", "Respiração Funda", "Respiración Profunda", A("pure_oxygen", "cooldown", -1.5)),
        N("cloud_duration", "WHITE_WOOL", "Thick Cloud", "Nuvem Grossa", "Nube Espesa", A("cloud_suit", "duration", 1.5)),
        N("cloud_absorption", "GOLDEN_APPLE", "Cloud Armor", "Armadura de Nuvem", "Armadura de Nube", A("cloud_suit", "absorption", 1)),
        N("cloud_cooldown", "COMPASS", "Light Sky", "Céu Leve", "Cielo Ligero", A("cloud_suit", "cooldown", -2)),
        N("oxygen_damage_2", "DRAGON_BREATH", "Oxygen Poisoning", "Envenenamento por Oxigênio", "Envenenamiento por Oxígeno", A("pure_oxygen", "damage", 0.3), requires=["oxygen_damage"]),
        N("oxygen_nausea", "PUFFERFISH", "Dizziness", "Tontura", "Mareo", A("pure_oxygen", "nausea", 2)),
        N("oxygen_range", "SPYGLASS", "Far Air", "Ar Distante", "Aire Lejano", A("pure_oxygen", "range", 3)),
        N("breeze", "LEATHER_BOOTS", "Breeze", "Brisa", "Brisa", S("movement-speed", 3)),
        N("clear_head", "AMETHYST_SHARD", "Clear Head", "Mente Clara", "Mente Clara", S("cooldown-reduction", 3)),
        N("memory", "NETHER_STAR", "Memory Regained", "Memória Recuperada", "Memoria Recuperada", A("pure_oxygen", "damage", 1.0), A("pure_oxygen", "duration", 2), cost=3),
    ],
    "heavy": [
        N("heavy_duration", "PRISMARINE_CRYSTALS", "Longer Weather", "Clima Mais Longo", "Clima Más Largo", A("heavy_weather", "duration", 1), max=3),
        N("heavy_radius", "ENDER_EYE", "Wider Sky", "Céu Maior", "Cielo Mayor", A("heavy_weather", "radius", 2)),
        N("heavy_slow", "COBWEB", "Heavy Air", "Ar Pesado", "Aire Pesado", A("heavy_weather", "slow", 0.1)),
        N("heavy_snail", "SLIME_BALL", "Snail Shell", "Casco de Caracol", "Concha de Caracol", A("heavy_weather", "snail", 0.5)),
        N("heavy_cooldown", "COMPASS", "Forecast", "Previsão", "Pronóstico", A("heavy_weather", "cooldown", -10)),
        N("heavy_damage", "PRISMARINE_SHARD", "Rainbow Burn", "Arco-íris que Queima", "Arcoíris que Quema", A("heavy_weather", "damage", 0.2)),
        N("cold_skin", "SNOWBALL", "Cold Skin", "Pele Fria", "Piel Fría", S("armor", 1)),
        N("heavy_duration_2", "HEART_OF_THE_SEA", "Endless Weather", "Clima Sem Fim", "Clima Sin Fin", A("heavy_weather", "duration", 1), requires=["heavy_duration"]),
        N("mountain_born", "PACKED_ICE", "Mountain Born", "Nascido nas Montanhas", "Nacido en las Montañas", S("max-health", 1)),
        N("stubborn", "OBSIDIAN", "Calm Mind", "Mente Calma", "Mente Calma", S("tenacity", 0.1)),
        N("storm_damage_2", "TRIDENT", "Storm Born", "Filho da Tempestade", "Hijo de la Tormenta", A("passive", "storm-damage", 0.05)),
        N("snow_coat", "POWDER_SNOW_BUCKET", "Snow Coat", "Casaco de Neve", "Abrigo de Nieve", S("max-health", 1)),
        N("heavy_total", "NETHER_STAR", "Total Heavy Weather", "Heavy Weather Total", "Heavy Weather Total", A("heavy_weather", "radius", 8), A("heavy_weather", "duration", 3), cost=3),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
AB = {"en": {"lightning": "Lightning", "gust": "Gust", "pure_oxygen": "Pure Oxygen", "cloud_suit": "Cloud Suit", "heavy_weather": "Heavy Weather"},
      "pt": {"lightning": "Raio", "gust": "Rajada", "pure_oxygen": "Oxigênio Puro", "cloud_suit": "Nuvem", "heavy_weather": "Heavy Weather"},
      "es": {"lightning": "Rayo", "gust": "Ráfaga", "pure_oxygen": "Oxígeno Puro", "cloud_suit": "Nube", "heavy_weather": "Heavy Weather"}}
LANG = {
    "en": {"name": "Weather Report (Wes)", "summary": "<gray>Bends the weather. Stronger under rain or snow, weaker in the Nether and the End.", "abilities": names(AB["en"]),
           "shout": {"heavy": "<aqua><bold>Heavy Weather.", "kill": "<aqua>Just the weather."},
           "descriptions": {"frog_rain": "Gust also drops a rain of poison frogs on whoever it hits.",
                            "memory": "Pure Oxygen hurts much more and lasts longer.",
                            "heavy_total": "Heavy Weather covers a huge area and lasts longer."}},
    "pt": {"name": "Weather Report (Wes)", "summary": "<gray>Dobra o clima. Mais forte na chuva ou na neve, mais fraco no Nether e no End.", "abilities": names(AB["pt"]),
           "shout": {"heavy": "<aqua><bold>Heavy Weather.", "kill": "<aqua>É só o clima."},
           "descriptions": {"frog_rain": "A Rajada também derruba uma chuva de sapos venenosos em quem acerta.",
                            "memory": "O Oxigênio Puro machuca bem mais e dura mais.",
                            "heavy_total": "O Heavy Weather cobre uma área enorme e dura mais."}},
    "es": {"name": "Weather Report (Wes)", "summary": "<gray>Doblega el clima. Más fuerte bajo lluvia o nieve, más débil en el Nether y el End.", "abilities": names(AB["es"]),
           "shout": {"heavy": "<aqua><bold>Heavy Weather.", "kill": "<aqua>Solo es el clima."},
           "descriptions": {"frog_rain": "La Ráfaga también deja caer una lluvia de ranas venenosas sobre quien golpea.",
                            "memory": "El Oxígeno Puro daña mucho más y dura más.",
                            "heavy_total": "Heavy Weather cubre un área enorme y dura más."}},
}
PARAMS = {
    "en": {"weather-weakness": "Nether/End power", "storm-damage": "storm damage", "chain": "chain targets", "chain-range": "chain range", "frogs": "frogs", "nausea": "nausea (s)", "absorption": "absorption level", "slow-fall": "slow fall", "snail": "snail (s)"},
    "pt": {"weather-weakness": "força no Nether/End", "storm-damage": "dano na tempestade", "chain": "alvos em cadeia", "chain-range": "alcance da cadeia", "frogs": "sapos", "nausea": "náusea (s)", "absorption": "nível de absorção", "slow-fall": "queda lenta", "snail": "caracol (s)"},
    "es": {"weather-weakness": "fuerza en Nether/End", "storm-damage": "daño en tormenta", "chain": "objetivos en cadena", "chain-range": "alcance de cadena", "frogs": "ranas", "nausea": "náusea (s)", "absorption": "nivel de absorción", "slow-fall": "caída lenta", "snail": "caracol (s)"},
}
