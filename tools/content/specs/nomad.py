ID = "nomad"
HEADER = "# Nomad. Every mile-blocks walked is a Mile (max 6, lost one per second after standing still 3s). The Sand Arrow spends them all for mile-bonus damage each. Fire and heat deal half, husks are kin, Slowness I in cold biomes. Cooldowns are seconds."
ABILITIES = """
passive: { mile-blocks: 10.0, heat-resist: 0.5 }
sand_arrow: { cooldown: 5.0, range: 24.0, width: 0.5, damage: 6.0, mile-bonus: 0.1, slow: 1.0 }
mirage: { cooldown: 18.0, range: 18.0, radius: 5.0, duration: 4.0, slow: 0.4 }
sandstorm: { cooldown: 20.0, radius: 6.0, duration: 4.0, slow: 0.4, eye-reduction: 0.3 }
dune_dash: { cooldown: 10.0, power: 1.7, lift: 0.2, miles: 2 }
horizon: { cooldown: 100.0, duration: 10.0 }
"""
STATS = "[{ stat: movement-speed, add: 0 }]"
BRANCHES = [
    ("dune", "SAND", {"en": "Dune", "pt": "Duna", "es": "Duna"}),
    ("mirage", "SUSPICIOUS_SAND", {"en": "Mirage", "pt": "Miragem", "es": "Espejismo"}),
    ("road", "LEATHER_BOOTS", {"en": "Road", "pt": "Estrada", "es": "Camino"}),
]
NODES = {
    "dune": [
        N("arrow_damage", "ARROW", "Sharp Sand", "Areia Afiada", "Arena Afilada", A("sand_arrow", "damage", 0.5), max=3),
        N("arrow_range", "SPYGLASS", "Far Shot", "Tiro Longo", "Tiro Largo", A("sand_arrow", "range", 2)),
        N("arrow_cooldown", "CLOCK", "Quick Draw", "Saque Rápido", "Disparo Rápido", A("sand_arrow", "cooldown", -0.5)),
        N("mile_bonus", "COMPASS", "Long Road", "Estrada Longa", "Camino Largo", A("sand_arrow", "mile-bonus", 0.01), max=3),
        N("mile_blocks", "LEATHER_BOOTS", "Light Feet", "Pés Leves", "Pies Ligeros", A("passive", "mile-blocks", -1), max=2),
        N("arrow_slow", "SLIME_BALL", "Clinging Sand", "Areia Grudenta", "Arena Pegajosa", A("sand_arrow", "slow", 0.5)),
        N("arrow_damage_2", "SPECTRAL_ARROW", "Dune Bow", "Arco das Dunas", "Arco de las Dunas", A("sand_arrow", "damage", 0.5), requires=["arrow_damage"]),
        N("arrow_width", "TARGET", "Wide Shot", "Tiro Largo", "Tiro Ancho", A("sand_arrow", "width", 0.1)),
        N("attack", "BOW", "Sharp Eye", "Olho Afiado", "Ojo Afilado", S("attack-damage", 0.5)),
        N("heat", "BLAZE_POWDER", "Sun Child", "Filha do Sol", "Hija del Sol", A("passive", "heat-resist", 0.1), max=2),
        N("health", "APPLE", "Desert Born", "Nascida no Deserto", "Nacida en el Desierto", S("max-health", 1)),
        N("cooldowns", "AMETHYST_SHARD", "Patient Nomad", "Nômade Paciente", "Nómada Paciente", S("cooldown-reduction", 3)),
        N("horizon_shot", "SPYGLASS", "Horizon Shooter", "Atirador do Horizonte", "Tirador del Horizonte"),
    ],
    "mirage": [
        N("mirage_radius", "SUSPICIOUS_SAND", "Wide Haze", "Névoa Larga", "Bruma Amplia", A("mirage", "radius", 0.5), max=3),
        N("mirage_duration", "CLOCK", "Lasting Haze", "Névoa Duradoura", "Bruma Duradera", A("mirage", "duration", 0.5)),
        N("mirage_slow", "SLIME_BLOCK", "Heavy Sand", "Areia Pesada", "Arena Pesada", A("mirage", "slow", 0.05), max=2),
        N("mirage_range", "SPYGLASS", "Far Oasis", "Oásis Distante", "Oasis Lejano", A("mirage", "range", 2)),
        N("mirage_cooldown", "COMPASS", "Quick Haze", "Névoa Rápida", "Bruma Rápida", A("mirage", "cooldown", -1)),
        N("storm_radius", "SAND", "Wide Storm", "Tempestade Larga", "Tormenta Amplia", A("sandstorm", "radius", 0.5), max=2),
        N("storm_duration", "CLOCK", "Long Storm", "Tempestade Longa", "Tormenta Larga", A("sandstorm", "duration", 0.5)),
        N("storm_slow", "SOUL_SAND", "Choking Sand", "Areia Sufocante", "Arena Asfixiante", A("sandstorm", "slow", 0.05)),
        N("storm_cooldown", "BEACON", "Quick Storm", "Tempestade Rápida", "Tormenta Rápida", A("sandstorm", "cooldown", -1)),
        N("armor", "IRON_CHESTPLATE", "Sand Veil", "Véu de Areia", "Velo de Arena", S("armor", 1)),
        N("health_2", "GOLDEN_APPLE", "Oasis Water", "Água do Oásis", "Agua del Oasis", S("max-health", 1)),
        N("cooldowns_2", "AMETHYST_SHARD", "Shifting Dunes", "Dunas Mutáveis", "Dunas Cambiantes", S("cooldown-reduction", 3)),
        N("storm_eye", "ENDER_EYE", "Eye of the Storm", "Olho da Tempestade", "Ojo de la Tormenta"),
    ],
    "road": [
        N("dash_power", "FEATHER", "Strong Wind", "Vento Forte", "Viento Fuerte", A("dune_dash", "power", 0.1), max=3),
        N("dash_cooldown", "CLOCK", "Quick Wind", "Vento Rápido", "Viento Rápido", A("dune_dash", "cooldown", -0.5), max=3),
        N("dash_miles", "COMPASS", "Road Gust", "Rajada da Estrada", "Ráfaga del Camino", A("dune_dash", "miles", 1)),
        N("speed", "LEATHER_BOOTS", "Caravan Pace", "Passo de Caravana", "Paso de Caravana", S("movement-speed", 3), max=2),
        N("speed_2", "RABBIT_FOOT", "Tireless Legs", "Pernas Incansáveis", "Piernas Incansables", S("movement-speed", 3), requires=["speed"]),
        N("horizon_duration", "CLOCK", "Long Horizon", "Horizonte Longo", "Horizonte Largo", A("horizon", "duration", 1)),
        N("horizon_cooldown", "BEACON", "Near Horizon", "Horizonte Próximo", "Horizonte Cercano", A("horizon", "cooldown", -10)),
        N("health_3", "APPLE", "Hardy", "Resistente", "Resistente", S("max-health", 1), max=2),
        N("armor_2", "LEATHER_CHESTPLATE", "Desert Robes", "Mantos do Deserto", "Mantos del Desierto", S("armor", 1)),
        N("arrow_damage_3", "ARROW", "Traveller's Aim", "Mira de Viajante", "Puntería de Viajero", A("sand_arrow", "damage", 0.5)),
        N("dash_lift", "RABBIT_FOOT", "Dune Hop", "Salto de Duna", "Salto de Duna", A("dune_dash", "lift", 0.05)),
        N("cooldowns_3", "AMETHYST_SHARD", "Endless Road", "Estrada Sem Fim", "Camino Sin Fin", S("cooldown-reduction", 3)),
        N("wind_step", "BREEZE_ROD", "Wind Step", "Passo de Vento", "Paso de Viento"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Nomad", "summary": "<gray>The further she walks, the harder the next arrow lands.",
           "abilities": names({"sand_arrow": "Sand Arrow", "mirage": "Mirage", "sandstorm": "Sandstorm", "dune_dash": "Dune Dash", "horizon": "Horizon"}),
           "shout": {"horizon": "<gold><bold>The road never ends!", "kill": "<gold>Buried."},
           "descriptions": {"horizon_shot": "Sand Arrow deals 20% more to targets over 15 blocks away.", "storm_eye": "Inside your own Sandstorm you take 30% less damage.",
                            "wind_step": "Dune Dash has 2 charges."}},
    "pt": {"name": "Nomad", "summary": "<gray>Quanto mais ela anda, mais forte cai a próxima flecha.",
           "abilities": names({"sand_arrow": "Flecha de Areia", "mirage": "Miragem", "sandstorm": "Tempestade de Areia", "dune_dash": "Duna Ligeira", "horizon": "Horizonte"}),
           "shout": {"horizon": "<gold><bold>A estrada não acaba!", "kill": "<gold>Enterrado."},
           "descriptions": {"horizon_shot": "A Flecha de Areia causa 20% a mais em alvos a mais de 15 blocos.", "storm_eye": "Dentro da sua própria Tempestade de Areia você leva 30% menos dano.",
                            "wind_step": "A Duna Ligeira tem 2 cargas."}},
    "es": {"name": "Nomad", "summary": "<gray>Cuanto más camina, más fuerte cae la próxima flecha.",
           "abilities": names({"sand_arrow": "Flecha de Arena", "mirage": "Espejismo", "sandstorm": "Tormenta de Arena", "dune_dash": "Duna Ligera", "horizon": "Horizonte"}),
           "shout": {"horizon": "<gold><bold>¡El camino no termina!", "kill": "<gold>Enterrado."},
           "descriptions": {"horizon_shot": "La Flecha de Arena causa 20% más a objetivos a más de 15 bloques.", "storm_eye": "Dentro de tu propia Tormenta de Arena recibes 30% menos de daño.",
                            "wind_step": "La Duna Ligera tiene 2 cargas."}},
}
PARAMS = {
    "en": {"mile-blocks": "blocks per Mile", "heat-resist": "fire damage reduction", "width": "width", "mile-bonus": "damage per Mile", "slow": "slow", "duration": "duration (s)", "eye-reduction": "damage reduction in storm",
           "power": "dash power", "lift": "dash lift", "miles": "Miles gained"},
    "pt": {"mile-blocks": "blocos por Milha", "heat-resist": "redução de dano de fogo", "width": "largura", "mile-bonus": "dano por Milha", "slow": "lentidão", "duration": "duração (s)", "eye-reduction": "redução de dano na tempestade",
           "power": "força da rajada", "lift": "altura da rajada", "miles": "Milhas ganhas"},
    "es": {"mile-blocks": "bloques por Milla", "heat-resist": "reducción de daño de fuego", "width": "anchura", "mile-bonus": "daño por Milla", "slow": "lentitud", "duration": "duración (s)", "eye-reduction": "reducción de daño en la tormenta",
           "power": "fuerza de la ráfaga", "lift": "altura de la ráfaga", "miles": "Millas ganadas"},
}
