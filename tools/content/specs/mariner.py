ID = "mariner"
HEADER = "# Mariner. Child of the Tide: Water Breathing and Dolphin's Grace in water, loyal tridents return faster, trident hits add trident-damage. Weakness I in dry biomes and the Nether. Cooldowns are seconds."
ABILITIES = """
passive: { trident-damage: 2.0, loyalty-bonus: 2 }
harpoon: { cooldown: 6.0, speed: 2.4, range: 18.0, damage: 5.0, pull: 0.9 }
whirlpool: { cooldown: 18.0, radius: 5.0, duration: 3.0, pull: 0.25, damage: 1.5 }
tidal_wave: { cooldown: 14.0, length: 8.0, width: 5.0, windup-ticks: 8, travel-ticks: 10, damage: 5.0, push: 1.4, salt-heal: 3.0 }
riptide_surge: { cooldown: 10.0, power: 1.6, lift: 0.3, spin-ticks: 14, damage: 4.0 }
tsunami: { cooldown: 100.0, range: 20.0, radius: 7.0, windup-ticks: 20, damage: 8.0, launch: 1.1, flood: 8.0, slow: 0.3 }
"""
STATS = "[]"
BRANCHES = [
    ("trident", "TRIDENT", {"en": "Trident", "pt": "Tridente", "es": "Tridente"}),
    ("tide", "HEART_OF_THE_SEA", {"en": "Tide", "pt": "Maré", "es": "Marea"}),
    ("abyss", "PRISMARINE", {"en": "Abyss", "pt": "Abismo", "es": "Abismo"}),
]
NODES = {
    "trident": [
        N("harpoon_damage", "TRIDENT", "Barbed Harpoon", "Arpão Farpado", "Arpón Dentado", A("harpoon", "damage", 0.5), max=3),
        N("harpoon_range", "SPYGLASS", "Long Line", "Linha Longa", "Línea Larga", A("harpoon", "range", 4)),
        N("harpoon_pull", "LEAD", "Strong Reel", "Puxão Forte", "Tirón Fuerte", A("harpoon", "pull", 0.2)),
        N("trident_damage", "PRISMARINE_SHARD", "Sharp Prongs", "Pontas Afiadas", "Puntas Afiladas", A("passive", "trident-damage", 0.5)),
        N("surge_power", "FEATHER", "Strong Current", "Corrente Forte", "Corriente Fuerte", A("riptide_surge", "power", 0.2)),
        N("harpoon_cooldown", "CLOCK", "Quick Throw", "Arremesso Rápido", "Lanzamiento Rápido", A("harpoon", "cooldown", -0.5)),
        N("surge_damage", "IRON_SWORD", "Cutting Spin", "Giro Cortante", "Giro Cortante", A("riptide_surge", "damage", 1)),
        N("harpoon_damage_2", "NAUTILUS_SHELL", "Deep Hook", "Gancho Fundo", "Gancho Profundo", A("harpoon", "damage", 0.5), requires=["harpoon_damage"]),
        N("surge_cooldown", "COMPASS", "Riding the Tide", "Pegando Onda", "Montando la Ola", A("riptide_surge", "cooldown", -1)),
        N("harpoon_speed", "ARROW", "Fast Harpoon", "Arpão Rápido", "Arpón Rápido", A("harpoon", "speed", 0.4)),
        N("loyalty", "ENCHANTED_BOOK", "Loyal Tridents", "Tridentes Leais", "Tridentes Leales", A("passive", "loyalty-bonus", 1)),
        N("trident_damage_2", "NAUTILUS_SHELL", "Sea King's Prongs", "Pontas do Rei do Mar", "Puntas del Rey del Mar", A("passive", "trident-damage", 0.5), requires=["trident_damage"]),
        N("anchor", "ANVIL", "Anchor", "Âncora", "Ancla"),
    ],
    "tide": [
        N("wave_damage", "WATER_BUCKET", "Heavy Wave", "Onda Pesada", "Ola Pesada", A("tidal_wave", "damage", 0.5), max=3),
        N("wave_push", "PISTON", "Breaking Wave", "Onda que Quebra", "Ola que Rompe", A("tidal_wave", "push", 0.2)),
        N("wave_length", "STICK", "Long Wave", "Onda Longa", "Ola Larga", A("tidal_wave", "length", 2)),
        N("whirl_radius", "HEART_OF_THE_SEA", "Wide Whirl", "Redemoinho Largo", "Remolino Amplio", A("whirlpool", "radius", 1)),
        N("whirl_pull", "LEAD", "Strong Current", "Correnteza Forte", "Corriente Fuerte", A("whirlpool", "pull", 0.05)),
        N("wave_cooldown", "CLOCK", "Next Wave", "Próxima Onda", "Próxima Ola", A("tidal_wave", "cooldown", -1)),
        N("whirl_duration", "CONDUIT", "Long Whirl", "Redemoinho Longo", "Remolino Largo", A("whirlpool", "duration", 1)),
        N("wave_damage_2", "PRISMARINE_CRYSTALS", "Crashing Wave", "Onda que Desaba", "Ola que Derrumba", A("tidal_wave", "damage", 0.5), requires=["wave_damage"]),
        N("whirl_damage", "PUFFERFISH", "Stinging Current", "Corrente que Arde", "Corriente que Pica", A("whirlpool", "damage", 0.5)),
        N("whirl_cooldown", "COMPASS", "Endless Current", "Corrente sem Fim", "Corriente sin Fin", A("whirlpool", "cooldown", -2)),
        N("wave_width", "KELP", "Wide Wave", "Onda Larga", "Ola Ancha", A("tidal_wave", "width", 1)),
        N("salt_heal", "SUGAR", "Brine", "Salmoura", "Salmuera", A("tidal_wave", "salt-heal", 1)),
        N("sea_salt", "WHITE_DYE", "Sea Salt", "Sal Marinho", "Sal Marina"),
    ],
    "abyss": [
        N("health", "COD", "Fisher's Body", "Corpo de Pescadora", "Cuerpo de Pescadora", S("max-health", 1), max=3),
        N("armor", "TURTLE_HELMET", "Shell", "Casco", "Caparazón", S("armor", 1)),
        N("tsunami_damage", "PRISMARINE", "Heavy Sea", "Mar Pesado", "Mar Pesado", A("tsunami", "damage", 1)),
        N("tsunami_radius", "DARK_PRISMARINE", "Wide Tsunami", "Maremoto Largo", "Maremoto Amplio", A("tsunami", "radius", 1)),
        N("speed", "LEATHER_BOOTS", "Sea Legs", "Pernas do Mar", "Piernas de Mar", S("movement-speed", 3)),
        N("tsunami_flood", "WATER_BUCKET", "Long Flood", "Enchente Longa", "Inundación Larga", A("tsunami", "flood", 2)),
        N("cooldowns", "AMETHYST_SHARD", "Tides", "Marés", "Mareas", S("cooldown-reduction", 3)),
        N("health_2", "SALMON", "Ocean Heart", "Coração do Oceano", "Corazón del Océano", S("max-health", 1), requires=["health"]),
        N("tsunami_launch", "SLIME_BALL", "High Tide", "Maré Alta", "Marea Alta", A("tsunami", "launch", 0.2)),
        N("tsunami_cooldown", "RECOVERY_COMPASS", "Storm Season", "Temporada de Tempestade", "Temporada de Tormentas", A("tsunami", "cooldown", -10)),
        N("tenacity", "OBSIDIAN", "Deep Roots", "Raízes Fundas", "Raíces Profundas", S("tenacity", 0.1)),
        N("tsunami_slow", "COBWEB", "Heavy Water", "Água Pesada", "Agua Pesada", A("tsunami", "slow", 0.1)),
        N("neptune", "TRIDENT", "Neptune's Daughter", "Filha de Netuno", "Hija de Neptuno"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Mariner", "summary": "<gray>Raised by the tides. Harpoon, currents, waves and riptides.",
           "abilities": names({"harpoon": "Harpoon", "whirlpool": "Whirlpool", "tidal_wave": "Tidal Wave", "riptide_surge": "Riptide Surge", "tsunami": "Tsunami"}),
           "shout": {"tsunami": "<blue><bold>The sea rises!", "kill": "<blue>Lost at sea."},
           "descriptions": {"anchor": "Harpoon pulls you to the target instead of pulling it.", "sea_salt": "Tidal Wave heals allies it passes through by 3 health.",
                            "neptune": "Riptide Surge has two charges and you take no fall damage after it."}},
    "pt": {"name": "Mariner", "summary": "<gray>Criada pelas marés. Arpão, correntes, ondas e riptide.",
           "abilities": names({"harpoon": "Arpão", "whirlpool": "Redemoinho", "tidal_wave": "Onda", "riptide_surge": "Correnteza", "tsunami": "Maremoto"}),
           "shout": {"tsunami": "<blue><bold>O mar sobe!", "kill": "<blue>Perdido no mar."},
           "descriptions": {"anchor": "O Arpão puxa você até o alvo em vez de puxar ele.", "sea_salt": "A Onda cura 3 de vida nos aliados que ela atravessa.",
                            "neptune": "A Correnteza tem duas cargas e você não toma dano de queda depois dela."}},
    "es": {"name": "Mariner", "summary": "<gray>Criada por las mareas. Arpón, corrientes, olas y riptide.",
           "abilities": names({"harpoon": "Arpón", "whirlpool": "Remolino", "tidal_wave": "Ola", "riptide_surge": "Corriente", "tsunami": "Maremoto"}),
           "shout": {"tsunami": "<blue><bold>¡El mar sube!", "kill": "<blue>Perdido en el mar."},
           "descriptions": {"anchor": "El Arpón te lleva hasta el objetivo en vez de traerlo.", "sea_salt": "La Ola cura 3 de vida a los aliados que atraviesa.",
                            "neptune": "La Corriente tiene dos cargas y no recibes daño de caída después."}},
}
PARAMS = {
    "en": {"trident-damage": "trident damage", "loyalty-bonus": "extra loyalty", "pull": "pull", "travel-ticks": "travel (ticks)", "push": "push", "salt-heal": "Sea Salt heal",
           "power": "power", "lift": "lift", "spin-ticks": "spin (ticks)", "launch": "launch", "flood": "flood (s)"},
    "pt": {"trident-damage": "dano do tridente", "loyalty-bonus": "lealdade extra", "pull": "puxão", "travel-ticks": "percurso (ticks)", "push": "empurrão", "salt-heal": "cura do Sal Marinho",
           "power": "força", "lift": "impulso pra cima", "spin-ticks": "giro (ticks)", "launch": "lançamento", "flood": "alagado (s)"},
    "es": {"trident-damage": "daño del tridente", "loyalty-bonus": "lealtad extra", "pull": "tirón", "travel-ticks": "recorrido (ticks)", "push": "empuje", "salt-heal": "curación de Sal Marina",
           "power": "fuerza", "lift": "impulso hacia arriba", "spin-ticks": "giro (ticks)", "launch": "lanzamiento", "flood": "inundado (s)"},
}
