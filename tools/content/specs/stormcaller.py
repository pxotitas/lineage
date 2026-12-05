ID = "stormcaller"
HEADER = "# Stormcaller. Lightning Rod: lightning damage reduced by lightning-resist, Speed I in storms, rod hits add rod-damage. Abilities store Charge (max-charge); the next rod hit spends it. Water damage +25%. Cooldowns are seconds."
ABILITIES = """
passive: { rod-damage: 2.0, max-charge: 3, charge-seconds: 8.0, charge-damage: 2.0, jump-range: 5.0, jump-damage: 3.0, lightning-resist: 0.8, water-weakness: 0.25 }
lightning_lance: { cooldown: 6.0, windup-ticks: 5, range: 16.0, width: 0.5, damage: 6.0, chain-range: 5.0, chain-targets: 2, chain-damage: 3.0 }
thunderclap: { cooldown: 12.0, windup-ticks: 6, radius: 4.0, damage: 5.0, push: 1.0, wet-stun: 0.4 }
tailwind: { cooldown: 20.0, radius: 6.0, duration: 6.0, gust: 1.2 }
lightning_leap: { cooldown: 14.0, range: 8.0, damage: 3.0 }
eye_of_the_storm: { cooldown: 100.0, duration: 10.0, interval: 1.0, search: 10.0, radius: 1.5, mark-ticks: 10, damage: 6.0 }
"""
STATS = "[{ stat: max-health, add: -2 }]"
BRANCHES = [
    ("lightning", "LIGHTNING_ROD", {"en": "Lightning", "pt": "Relâmpago", "es": "Relámpago"}),
    ("thunder", "COPPER_BLOCK", {"en": "Thunder", "pt": "Trovão", "es": "Trueno"}),
    ("wind", "FEATHER", {"en": "Wind", "pt": "Vento", "es": "Viento"}),
]
NODES = {
    "lightning": [
        N("lance_damage", "BLAZE_ROD", "High Voltage", "Alta Voltagem", "Alto Voltaje", A("lightning_lance", "damage", 0.5), max=3),
        N("lance_range", "SPYGLASS", "Long Bolt", "Raio Longo", "Rayo Largo", A("lightning_lance", "range", 4)),
        N("lance_width", "END_ROD", "Wide Lance", "Lança Larga", "Lanza Ancha", A("lightning_lance", "width", 0.25)),
        N("rod_damage", "LIGHTNING_ROD", "Heavy Rod", "Vara Pesada", "Vara Pesada", A("passive", "rod-damage", 0.5)),
        N("charge_damage", "GLOWSTONE_DUST", "Stored Power", "Força Guardada", "Fuerza Guardada", A("passive", "charge-damage", 0.5)),
        N("lance_cooldown", "CLOCK", "Quick Lance", "Lança Rápida", "Lanza Rápida", A("lightning_lance", "cooldown", -0.5)),
        N("charge_seconds", "COPPER_INGOT", "Capacitor", "Capacitor", "Condensador", A("passive", "charge-seconds", 3)),
        N("lance_damage_2", "BLAZE_POWDER", "Overload", "Sobrecarga", "Sobrecarga", A("lightning_lance", "damage", 0.5), requires=["lance_damage"]),
        N("jump_damage", "PRISMARINE_CRYSTALS", "Arc", "Arco Elétrico", "Arco Eléctrico", A("passive", "jump-damage", 1)),
        N("jump_range", "LEAD", "Long Arc", "Arco Longo", "Arco Largo", A("passive", "jump-range", 2)),
        N("lance_windup", "FEATHER", "Quick Spark", "Faísca Rápida", "Chispa Rápida", A("lightning_lance", "windup-ticks", -2)),
        N("chain_damage", "COPPER_BLOCK", "Live Wire", "Fio Desencapado", "Cable Pelado", A("lightning_lance", "chain-damage", 1)),
        N("chain", "IRON_CHAIN", "Chain", "Corrente", "Cadena"),
    ],
    "thunder": [
        N("clap_damage", "COPPER_BLOCK", "Loud Thunder", "Trovão Alto", "Trueno Fuerte", A("thunderclap", "damage", 0.5), max=3),
        N("clap_radius", "NOTE_BLOCK", "Wide Shock", "Choque Largo", "Choque Amplio", A("thunderclap", "radius", 0.5)),
        N("clap_push", "PISTON", "Shockwave", "Onda de Choque", "Onda de Choque", A("thunderclap", "push", 0.2)),
        N("leap_range", "ENDER_PEARL", "Long Leap", "Salto Longo", "Salto Largo", A("lightning_leap", "range", 2)),
        N("leap_damage", "BLAZE_ROD", "Burning Path", "Caminho Queimado", "Camino Quemado", A("lightning_leap", "damage", 1)),
        N("clap_cooldown", "CLOCK", "Quick Clap", "Trovão Rápido", "Trueno Rápido", A("thunderclap", "cooldown", -1)),
        N("wet_stun", "WATER_BUCKET", "Conductor", "Condutor", "Conductor", A("thunderclap", "wet-stun", 0.2)),
        N("clap_damage_2", "WAXED_COPPER_BLOCK", "Deafening", "Ensurdecedor", "Ensordecedor", A("thunderclap", "damage", 0.5), requires=["clap_damage"]),
        N("leap_cooldown", "COMPASS", "Quick Leap", "Salto Rápido", "Salto Rápido", A("lightning_leap", "cooldown", -1)),
        N("storm_damage", "TRIDENT", "Heavy Bolts", "Raios Pesados", "Rayos Pesados", A("eye_of_the_storm", "damage", 1)),
        N("storm_duration", "CLOCK", "Long Storm", "Tempestade Longa", "Tormenta Larga", A("eye_of_the_storm", "duration", 2)),
        N("storm_cooldown", "RECOVERY_COMPASS", "Storm Season", "Temporada de Tempestade", "Temporada de Tormentas", A("eye_of_the_storm", "cooldown", -10)),
        N("supercharge", "BEACON", "Supercharge", "Supercarga", "Supercarga"),
    ],
    "wind": [
        N("wind_duration", "FEATHER", "Long Wind", "Vento Longo", "Viento Largo", A("tailwind", "duration", 1), max=3),
        N("wind_radius", "WHITE_WOOL", "Wide Wind", "Vento Largo", "Viento Amplio", A("tailwind", "radius", 1)),
        N("wind_cooldown", "CLOCK", "Trade Winds", "Ventos Alísios", "Vientos Alisios", A("tailwind", "cooldown", -1)),
        N("health", "APPLE", "Hardy", "Resistente", "Resistente", S("max-health", 1)),
        N("speed", "LEATHER_BOOTS", "Windswept", "Varrida pelo Vento", "Barrida por el Viento", S("movement-speed", 3)),
        N("gust", "WIND_CHARGE", "Strong Gust", "Rajada Forte", "Ráfaga Fuerte", A("tailwind", "gust", 0.3)),
        N("cooldowns", "AMETHYST_SHARD", "Weather Sense", "Faro pro Tempo", "Olfato del Tiempo", S("cooldown-reduction", 3)),
        N("health_2", "GOLDEN_APPLE", "Storm Born", "Nascida da Tempestade", "Nacida de la Tormenta", S("max-health", 1), requires=["health"]),
        N("lightning_resist", "COPPER_INGOT", "Grounded", "Aterrada", "Conectada a Tierra", A("passive", "lightning-resist", 0.1)),
        N("water_resist", "TURTLE_HELMET", "Insulated", "Isolada", "Aislada", A("passive", "water-weakness", -0.1)),
        N("speed_2", "RABBIT_FOOT", "Gale Runner", "Corredora do Vendaval", "Corredora del Vendaval", S("movement-speed", 3), requires=["speed"]),
        N("storm_search", "SPYGLASS", "Wide Storm", "Tempestade Larga", "Tormenta Amplia", A("eye_of_the_storm", "search", 2)),
        N("hurricane", "BREEZE_ROD", "Hurricane", "Furacão", "Huracán"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Stormcaller", "summary": "<gray>Shaman of the windswept hills. Stores lightning and lets it out through her rod.",
           "abilities": names({"lightning_lance": "Lightning Lance", "thunderclap": "Thunderclap", "tailwind": "Tailwind", "lightning_leap": "Lightning Leap", "eye_of_the_storm": "Eye of the Storm"}),
           "shout": {"eye_of_the_storm": "<yellow><bold>The storm answers!", "kill": "<yellow>Grounded."},
           "descriptions": {"chain": "Lightning Lance jumps to two enemies near each one it hits.", "supercharge": "Max Charge is 5 and every Charge gives +5% speed.",
                            "hurricane": "Tailwind also blows enemies away from you and gives allies Slow Falling."}},
    "pt": {"name": "Stormcaller", "summary": "<gray>Xamã das colinas com vento. Guarda raios e solta pelo cajado.",
           "abilities": names({"lightning_lance": "Lança Elétrica", "thunderclap": "Trovão", "tailwind": "Vento de Cauda", "lightning_leap": "Salto de Relâmpago", "eye_of_the_storm": "Olho da Tempestade"}),
           "shout": {"eye_of_the_storm": "<yellow><bold>A tempestade responde!", "kill": "<yellow>Aterrado."},
           "descriptions": {"chain": "A Lança Elétrica pula pra dois inimigos perto de cada um que ela acertar.", "supercharge": "A Carga máxima vira 5 e cada Carga dá +5% de velocidade.",
                            "hurricane": "O Vento de Cauda também empurra os inimigos pra longe de você e dá Slow Falling aos aliados."}},
    "es": {"name": "Stormcaller", "summary": "<gray>Chamana de las colinas ventosas. Guarda rayos y los suelta por la vara.",
           "abilities": names({"lightning_lance": "Lanza Eléctrica", "thunderclap": "Trueno", "tailwind": "Viento de Cola", "lightning_leap": "Salto Relámpago", "eye_of_the_storm": "Ojo de la Tormenta"}),
           "shout": {"eye_of_the_storm": "<yellow><bold>¡La tormenta responde!", "kill": "<yellow>A tierra."},
           "descriptions": {"chain": "La Lanza Eléctrica salta a dos enemigos cerca de cada uno que golpea.", "supercharge": "La Carga máxima es 5 y cada Carga da +5% de velocidad.",
                            "hurricane": "El Viento de Cola también aleja a los enemigos y da Caída Lenta a los aliados."}},
}
PARAMS = {
    "en": {"rod-damage": "rod damage", "max-charge": "max Charge", "charge-seconds": "Charge lasts (s)", "charge-damage": "damage per Charge", "jump-range": "jump range",
           "jump-damage": "jump damage", "lightning-resist": "lightning resistance", "water-weakness": "water weakness", "windup-ticks": "windup (ticks)", "width": "width",
           "chain-range": "chain range", "chain-targets": "chain targets", "chain-damage": "chain damage", "push": "push", "wet-stun": "wet stun (s)", "gust": "gust",
           "interval": "interval (s)", "search": "search radius", "mark-ticks": "mark (ticks)"},
    "pt": {"rod-damage": "dano da vara", "max-charge": "Carga máxima", "charge-seconds": "duração da Carga (s)", "charge-damage": "dano por Carga", "jump-range": "alcance do pulo",
           "jump-damage": "dano do pulo", "lightning-resist": "resistência a raio", "water-weakness": "fraqueza na água", "windup-ticks": "preparo (ticks)", "width": "largura",
           "chain-range": "alcance da corrente", "chain-targets": "alvos da corrente", "chain-damage": "dano da corrente", "push": "empurrão", "wet-stun": "atordoar molhado (s)", "gust": "rajada",
           "interval": "intervalo (s)", "search": "raio de busca", "mark-ticks": "marca (ticks)"},
    "es": {"rod-damage": "daño de la vara", "max-charge": "Carga máxima", "charge-seconds": "duración de la Carga (s)", "charge-damage": "daño por Carga", "jump-range": "alcance del salto",
           "jump-damage": "daño del salto", "lightning-resist": "resistencia al rayo", "water-weakness": "debilidad en el agua", "windup-ticks": "preparación (ticks)", "width": "anchura",
           "chain-range": "alcance de la cadena", "chain-targets": "objetivos de la cadena", "chain-damage": "daño de la cadena", "push": "empuje", "wet-stun": "aturdir mojado (s)", "gust": "ráfaga",
           "interval": "intervalo (s)", "search": "radio de búsqueda", "mark-ticks": "marca (ticks)"},
}
