ID = "november_rain"
HEADER = "# November Rain (Jodio Joestar). Rain that only crushes what he chooses. Stronger in real rain, Weakness in the Nether."
ABILITIES = """
heavy_drop: { cooldown: 3.0, range: 14, damage: 4.0, slow: 0.3, slow-duration: 1.0, heavy: 1.0 }
heavy_rain: { cooldown: 12.0, range: 12, radius: 3, duration: 4, damage: 1.5, slow: 0.5 }
side_rain: { cooldown: 10.0, range: 10, damage: 3.0, knockback: 1.6 }
umbrella: { cooldown: 14.0, radius: 4, duration: 5 }
november_storm: { cooldown: 100.0, radius: 10, duration: 6, damage: 2.0, slow: 0.4, flow: 0.3 }
"""
STATS = "[{ stat: max-health, add: 1 }]"
BRANCHES = [
    ("weight", "ANVIL", {"en": "Weight", "pt": "Peso", "es": "Peso"}),
    ("rain", "WATER_BUCKET", {"en": "Rain", "pt": "Chuva", "es": "Lluvia"}),
    ("mechanism", "COMPARATOR", {"en": "Mechanism", "pt": "Mecanismo", "es": "Mecanismo"}),
]
NODES = {
    "weight": [
        N("drop_damage", "WATER_BUCKET", "Heavier Drops", "Gotas Mais Pesadas", "Gotas Más Pesadas", A("heavy_drop", "damage", 0.6), max=3),
        N("drop_slow", "COBWEB", "Soaked", "Encharcado", "Empapado", A("heavy_drop", "slow", 0.1)),
        N("drop_range", "SPYGLASS", "Far Cloud", "Nuvem Distante", "Nube Lejana", A("heavy_drop", "range", 3)),
        N("drop_cooldown", "CLOCK", "Steady Drizzle", "Garoa Constante", "Llovizna Constante", A("heavy_drop", "cooldown", -0.4)),
        N("rain_damage", "IRON_INGOT", "Crushing Shower", "Chuvarada Esmagadora", "Chaparrón Aplastante", A("heavy_rain", "damage", 0.4)),
        N("rain_slow", "SOUL_SAND", "Mud", "Lama", "Barro", A("heavy_rain", "slow", 0.1)),
        N("storm_damage", "TRIDENT", "Storm Weight", "Peso da Tempestade", "Peso de la Tormenta", A("november_storm", "damage", 0.5)),
        N("drop_damage_2", "HEAVY_CORE", "Every Drop a Bullet", "Cada Gota uma Bala", "Cada Gota una Bala", A("heavy_drop", "damage", 0.6), requires=["drop_damage"]),
        N("drop_slow_time", "SLIME_BALL", "Clinging Water", "Água Grudenta", "Agua Pegajosa", A("heavy_drop", "slow-duration", 0.5)),
        N("storm_slow", "ICE", "Flooded Streets", "Ruas Alagadas", "Calles Inundadas", A("november_storm", "slow", 0.1)),
        N("armor", "IRON_CHESTPLATE", "Raincoat", "Capa de Chuva", "Impermeable", S("armor", 1)),
        N("tenacity", "OBSIDIAN", "Cold Nerves", "Nervos Frios", "Nervios Fríos", S("tenacity", 0.1)),
        N("crushing_drops", "ANVIL", "Crushing Drops", "Gotas Esmagadoras", "Gotas Aplastantes"),
    ],
    "rain": [
        N("rain_radius", "BLUE_ICE", "Wide Cloud", "Nuvem Larga", "Nube Ancha", A("heavy_rain", "radius", 0.5), max=3),
        N("rain_duration", "CLOCK", "Long Shower", "Chuva Longa", "Lluvia Larga", A("heavy_rain", "duration", 1)),
        N("rain_range", "SPYGLASS", "Distant Shower", "Chuva Distante", "Lluvia Lejana", A("heavy_rain", "range", 3)),
        N("rain_cooldown", "COMPASS", "Forecast", "Previsão do Tempo", "Pronóstico", A("heavy_rain", "cooldown", -1.5)),
        N("storm_radius", "PRISMARINE", "Wide Storm", "Tempestade Ampla", "Tormenta Amplia", A("november_storm", "radius", 2)),
        N("storm_duration", "CONDUIT", "Endless Storm", "Tempestade sem Fim", "Tormenta sin Fin", A("november_storm", "duration", 1)),
        N("storm_cooldown", "LIGHTNING_ROD", "Stormy Season", "Estação das Chuvas", "Temporada de Lluvias", A("november_storm", "cooldown", -10)),
        N("rain_damage_2", "PRISMARINE_SHARD", "Downpour", "Temporal", "Aguacero", A("heavy_rain", "damage", 0.4), requires=["rain_damage"]),
        N("storm_flow", "WATER_BUCKET", "Flash Flood", "Enxurrada", "Riada", A("november_storm", "flow", 0.1)),
        N("health", "APPLE", "Rain Child", "Filho da Chuva", "Hijo de la Lluvia", S("max-health", 1)),
        N("speed", "LEATHER_BOOTS", "Wet Streets", "Ruas Molhadas", "Calles Mojadas", S("movement-speed", 3)),
        N("cooldowns", "AMETHYST_SHARD", "Rainy Days", "Dias de Chuva", "Días de Lluvia", S("cooldown-reduction", 3)),
        N("storm_follows", "NETHER_STAR", "November Rain", "November Rain", "November Rain"),
    ],
    "mechanism": [
        N("side_damage", "FISHING_ROD", "Sideways Torrent", "Torrente de Lado", "Torrente de Lado", A("side_rain", "damage", 0.6), max=3),
        N("side_knockback", "PISTON", "Strong Current", "Correnteza Forte", "Corriente Fuerte", A("side_rain", "knockback", 0.3)),
        N("side_range", "SPYGLASS", "Long Torrent", "Torrente Longo", "Torrente Largo", A("side_rain", "range", 2)),
        N("side_cooldown", "CLOCK", "Tilted Cloud", "Nuvem Inclinada", "Nube Inclinada", A("side_rain", "cooldown", -1.5)),
        N("umbrella_radius", "BLUE_CARPET", "Big Umbrella", "Guarda-chuva Grande", "Paraguas Grande", A("umbrella", "radius", 1)),
        N("umbrella_duration", "CLOCK", "Long Umbrella", "Guarda-chuva Longo", "Paraguas Largo", A("umbrella", "duration", 1.5)),
        N("umbrella_cooldown", "COMPASS", "Always Prepared", "Sempre Prevenido", "Siempre Preparado", A("umbrella", "cooldown", -2)),
        N("explain", "BOOK", "Let Me Explain", "Deixa Eu Explicar", "Déjame Explicar", S("cooldown-reduction", 3)),
        N("knockback", "ANVIL", "Weighed Down", "Bem Pesado", "Bien Pesado", S("knockback-resistance", 0.1)),
        N("attack_speed", "GOLDEN_AXE", "Gang Habits", "Hábitos de Gangue", "Hábitos de Pandilla", S("attack-speed", 0.1)),
        N("armor_2", "CHAINMAIL_CHESTPLATE", "Street Smart", "Malandragem", "Astucia Callejera", S("armor", 1)),
        N("health_2", "GOLDEN_APPLE", "JOJOLands", "JOJOLands", "JOJOLands", S("max-health", 1)),
        N("mechanism", "COMPARATOR", "The Mechanism", "O Mecanismo", "El Mecanismo"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "November Rain (Jodio)", "summary": "<gray>Rain that crushes only what Jodio chooses. Allies stay dry.",
           "abilities": names({"heavy_drop": "Heavy Drop", "heavy_rain": "Heavy Rain", "side_rain": "Sideways Rain", "umbrella": "Umbrella", "november_storm": "November Storm"}),
           "shout": {"storm": "<blue><bold>November Rain.", "kill": "<blue>There's a mechanism to everything."},
           "descriptions": {"crushing_drops": "Heavy Drop also makes the target heavy for a moment: no jumping, pulled to the ground.",
                            "storm_follows": "November Storm follows you instead of staying where you cast it.",
                            "mechanism": "Heavy Rain can be placed twice before its cooldown starts."}},
    "pt": {"name": "November Rain (Jodio)", "summary": "<gray>Chuva que só esmaga o que o Jodio escolhe. Aliados ficam secos.",
           "abilities": names({"heavy_drop": "Gota Pesada", "heavy_rain": "Chuva Pesada", "side_rain": "Chuva Lateral", "umbrella": "Guarda-chuva", "november_storm": "Tempestade de Novembro"}),
           "shout": {"storm": "<blue><bold>November Rain.", "kill": "<blue>Tudo tem um mecanismo."},
           "descriptions": {"crushing_drops": "A Gota Pesada também deixa o alvo pesado por um instante: sem pular, puxado pro chão.",
                            "storm_follows": "A Tempestade de Novembro te segue em vez de ficar onde você usou.",
                            "mechanism": "A Chuva Pesada pode ser posta duas vezes antes da recarga começar."}},
    "es": {"name": "November Rain (Jodio)", "summary": "<gray>Lluvia que solo aplasta lo que Jodio elige. Los aliados siguen secos.",
           "abilities": names({"heavy_drop": "Gota Pesada", "heavy_rain": "Lluvia Pesada", "side_rain": "Lluvia Lateral", "umbrella": "Paraguas", "november_storm": "Tormenta de Noviembre"}),
           "shout": {"storm": "<blue><bold>November Rain.", "kill": "<blue>Todo tiene un mecanismo."},
           "descriptions": {"crushing_drops": "La Gota Pesada también vuelve pesado al objetivo un instante: sin saltar, arrastrado al suelo.",
                            "storm_follows": "La Tormenta de Noviembre te sigue en vez de quedarse donde la usaste.",
                            "mechanism": "La Lluvia Pesada se puede colocar dos veces antes de que empiece la recarga."}},
}
PARAMS = {
    "en": {"slow-duration": "slow (s)", "heavy": "heavy (s)", "flow": "flood push"},
    "pt": {"slow-duration": "lentidão (s)", "heavy": "peso (s)", "flow": "empurrão da enxurrada"},
    "es": {"slow-duration": "lentitud (s)", "heavy": "peso (s)", "flow": "empuje de la riada"},
}
