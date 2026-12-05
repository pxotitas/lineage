ID = "frostborn"
HEADER = "# Frostborn. Cold Blood: can't freeze, Resistance I in cold biomes, axe hits add axe-damage and Chill (chill-stacks freeze for freeze-seconds). Fire and lava +50%. Cooldowns are seconds."
ABILITIES = """
passive: { axe-damage: 1.0, chill-seconds: 4.0, chill-stacks: 3, freeze-seconds: 1.0, fire-weakness: 0.5 }
frost_cleave: { cooldown: 5.0, range: 3.5, degrees: 100.0, damage: 5.0, chill: 1 }
glacial_prison: { cooldown: 15.0, range: 12.0, windup-ticks: 8, stun: 1.5, lift: 0.45, damage: 6.0, shatter-radius: 3.0, shatter-damage: 3.0 }
frost_nova: { cooldown: 18.0, radius: 5.0, windup-ticks: 10, damage: 5.0, slow: 0.35, slow-duration: 2.0 }
ice_wall: { cooldown: 22.0, distance: 2.5, width: 5, height: 3, duration: 5.0, push: 0.6 }
eternal_winter: { cooldown: 100.0, duration: 10.0, radius: 6.0, shatter: 0.5 }
"""
STATS = "[{ stat: armor, add: 2 }]"
BRANCHES = [
    ("winter", "SNOWBALL", {"en": "Winter", "pt": "Inverno", "es": "Invierno"}),
    ("glacier", "PACKED_ICE", {"en": "Glacier", "pt": "Geleira", "es": "Glaciar"}),
    ("permafrost", "BLUE_ICE", {"en": "Permafrost", "pt": "Permafrost", "es": "Permafrost"}),
]
NODES = {
    "winter": [
        N("nova_damage", "SNOWBALL", "Biting Cold", "Frio Cortante", "Frío Cortante", A("frost_nova", "damage", 0.5), max=3),
        N("nova_radius", "SNOW_BLOCK", "Wide Nova", "Nova Larga", "Nova Amplia", A("frost_nova", "radius", 0.5)),
        N("nova_slow", "COBWEB", "Numbing Ring", "Anel Dormente", "Anillo Adormecedor", A("frost_nova", "slow-duration", 0.5)),
        N("chill_seconds", "CLOCK", "Lingering Cold", "Frio que Fica", "Frío que Queda", A("passive", "chill-seconds", 1)),
        N("nova_cooldown", "COMPASS", "Quick Nova", "Nova Rápida", "Nova Rápida", A("frost_nova", "cooldown", -1)),
        N("freeze_seconds", "POWDER_SNOW_BUCKET", "Deep Freeze", "Congelamento Profundo", "Congelación Profunda", A("passive", "freeze-seconds", 0.25)),
        N("winter_radius", "WHITE_WOOL", "Wide Blizzard", "Nevasca Larga", "Ventisca Amplia", A("eternal_winter", "radius", 1)),
        N("nova_damage_2", "BLUE_ICE", "Absolute Zero", "Zero Absoluto", "Cero Absoluto", A("frost_nova", "damage", 0.5), requires=["nova_damage"]),
        N("winter_duration", "SNOW", "Long Winter", "Inverno Longo", "Invierno Largo", A("eternal_winter", "duration", 2)),
        N("winter_shatter", "GLASS_PANE", "Brittle", "Quebradiço", "Quebradizo", A("eternal_winter", "shatter", 0.15)),
        N("winter_cooldown", "RECOVERY_COMPASS", "Endless Snow", "Neve sem Fim", "Nieve sin Fin", A("eternal_winter", "cooldown", -10)),
        N("nova_windup", "FEATHER", "Sudden Frost", "Geada Repentina", "Escarcha Repentina", A("frost_nova", "windup-ticks", -2)),
        N("ice_heart", "HEART_OF_THE_SEA", "Ice Heart", "Coração de Gelo", "Corazón de Hielo"),
    ],
    "glacier": [
        N("cleave_damage", "IRON_AXE", "Glacier Edge", "Fio de Geleira", "Filo de Glaciar", A("frost_cleave", "damage", 0.5), max=3),
        N("cleave_range", "STICK", "Long Haft", "Cabo Longo", "Mango Largo", A("frost_cleave", "range", 0.5)),
        N("cleave_degrees", "ICE", "Wide Swing", "Golpe Largo", "Golpe Amplio", A("frost_cleave", "degrees", 20)),
        N("axe_damage", "DIAMOND_AXE", "Heavy Axe", "Machado Pesado", "Hacha Pesada", A("passive", "axe-damage", 0.5)),
        N("prison_damage", "PACKED_ICE", "Hard Ice", "Gelo Duro", "Hielo Duro", A("glacial_prison", "damage", 1)),
        N("prison_range", "SPYGLASS", "Far Prison", "Prisão Distante", "Prisión Lejana", A("glacial_prison", "range", 3)),
        N("cleave_cooldown", "CLOCK", "Swift Swing", "Golpe Rápido", "Golpe Rápido", A("frost_cleave", "cooldown", -0.5)),
        N("axe_damage_2", "NETHERITE_AXE", "Glacier Axe", "Machado de Geleira", "Hacha de Glaciar", A("passive", "axe-damage", 0.5), requires=["axe_damage"]),
        N("prison_stun", "BLUE_ICE", "Thick Prison", "Prisão Grossa", "Prisión Gruesa", A("glacial_prison", "stun", 0.25)),
        N("prison_cooldown", "COMPASS", "Quick Prison", "Prisão Rápida", "Prisión Rápida", A("glacial_prison", "cooldown", -1)),
        N("shatter_damage", "PRISMARINE_SHARD", "Sharp Shards", "Cacos Afiados", "Esquirlas Afiladas", A("glacial_prison", "shatter-damage", 1)),
        N("cleave_chill", "SNOWBALL", "Frostbite", "Queimadura de Frio", "Quemadura de Frío", A("frost_cleave", "chill", 1)),
        N("shatter", "GLASS", "Shatter", "Estilhaçar", "Estallar"),
    ],
    "permafrost": [
        N("health", "APPLE", "Thick Blood", "Sangue Grosso", "Sangre Espesa", S("max-health", 1), max=3),
        N("armor", "IRON_CHESTPLATE", "Ice Plate", "Placa de Gelo", "Placa de Hielo", S("armor", 1)),
        N("wall_duration", "PACKED_ICE", "Lasting Wall", "Muralha Duradoura", "Muralla Duradera", A("ice_wall", "duration", 1)),
        N("fire_resist", "MAGMA_CREAM", "Cold Core", "Núcleo Frio", "Núcleo Frío", A("passive", "fire-weakness", -0.15)),
        N("wall_width", "ICE", "Wide Wall", "Muralha Larga", "Muralla Ancha", A("ice_wall", "width", 2)),
        N("wall_cooldown", "CLOCK", "Quick Wall", "Muralha Rápida", "Muralla Rápida", A("ice_wall", "cooldown", -2)),
        N("tenacity", "OBSIDIAN", "Unmoving", "Imóvel", "Inmóvil", S("tenacity", 0.1)),
        N("health_2", "GOLDEN_APPLE", "Glacial Body", "Corpo Glacial", "Cuerpo Glacial", S("max-health", 1), requires=["health"]),
        N("wall_push", "PISTON", "Repelling Ice", "Gelo que Empurra", "Hielo que Empuja", A("ice_wall", "push", 0.2)),
        N("armor_2", "DIAMOND_CHESTPLATE", "Permafrost Plate", "Placa de Permafrost", "Placa de Permafrost", S("armor", 1), requires=["armor"]),
        N("cooldowns", "AMETHYST_SHARD", "Seasons", "Estações", "Estaciones", S("cooldown-reduction", 3)),
        N("wall_height", "BLUE_ICE", "Tall Wall", "Muralha Alta", "Muralla Alta", A("ice_wall", "height", 1)),
        N("living_glacier", "SNOW_BLOCK", "Living Glacier", "Geleira Viva", "Glaciar Vivo"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Frostborn", "summary": "<gray>Born on the frozen peaks. A glacier axe, Chill and walls of ice.",
           "abilities": names({"frost_cleave": "Frost Cleave", "glacial_prison": "Glacial Prison", "frost_nova": "Frost Nova", "ice_wall": "Ice Wall", "eternal_winter": "Eternal Winter"}),
           "shout": {"eternal_winter": "<aqua><bold>Winter never ends.", "kill": "<aqua>Frozen solid."},
           "descriptions": {"ice_heart": "Freezing an enemy gives you Absorption for 10s.", "shatter": "Glacial Prison's ice bursts in a 3 block radius and chills whoever is near.",
                            "living_glacier": "Ice Wall lasts twice as long and chills whoever touches it."}},
    "pt": {"name": "Frostborn", "summary": "<gray>Nascida nos picos congelados. Machado de geleira, Frio e muralhas de gelo.",
           "abilities": names({"frost_cleave": "Corte Glacial", "glacial_prison": "Prisão Glacial", "frost_nova": "Nova Congelante", "ice_wall": "Muralha de Gelo", "eternal_winter": "Inverno Eterno"}),
           "shout": {"eternal_winter": "<aqua><bold>O inverno não acaba.", "kill": "<aqua>Congelou."},
           "descriptions": {"ice_heart": "Congelar um inimigo te dá Absorção por 10s.", "shatter": "O gelo da Prisão Glacial explode num raio de 3 e dá Frio em quem estiver perto.",
                            "living_glacier": "A Muralha de Gelo dura o dobro e quem encosta nela ganha Frio."}},
    "es": {"name": "Frostborn", "summary": "<gray>Nacida en los picos helados. Hacha de glaciar, Frío y murallas de hielo.",
           "abilities": names({"frost_cleave": "Corte Glacial", "glacial_prison": "Prisión Glacial", "frost_nova": "Nova Helada", "ice_wall": "Muralla de Hielo", "eternal_winter": "Invierno Eterno"}),
           "shout": {"eternal_winter": "<aqua><bold>El invierno no termina.", "kill": "<aqua>Congelado."},
           "descriptions": {"ice_heart": "Congelar a un enemigo te da Absorción por 10s.", "shatter": "El hielo de la Prisión Glacial estalla en un radio de 3 y da Frío a quien esté cerca.",
                            "living_glacier": "La Muralla de Hielo dura el doble y quien la toca recibe Frío."}},
}
PARAMS = {
    "en": {"axe-damage": "axe damage", "chill-seconds": "Chill lasts (s)", "chill-stacks": "Chill to freeze", "freeze-seconds": "freeze (s)", "fire-weakness": "fire weakness",
           "degrees": "angle", "chill": "Chill per hit", "stun": "stun (s)", "lift": "lift", "shatter-radius": "shatter radius", "shatter-damage": "shatter damage",
           "distance": "distance", "height": "height", "push": "push", "shatter": "shatter bonus"},
    "pt": {"axe-damage": "dano do machado", "chill-seconds": "duração do Frio (s)", "chill-stacks": "Frio pra congelar", "freeze-seconds": "congelado (s)", "fire-weakness": "fraqueza ao fogo",
           "degrees": "ângulo", "chill": "Frio por golpe", "stun": "atordoado (s)", "lift": "levantamento", "shatter-radius": "raio do estilhaço", "shatter-damage": "dano do estilhaço",
           "distance": "distância", "height": "altura", "push": "empurrão", "shatter": "bônus de estilhaçar"},
    "es": {"axe-damage": "daño del hacha", "chill-seconds": "duración del Frío (s)", "chill-stacks": "Frío para congelar", "freeze-seconds": "congelado (s)", "fire-weakness": "debilidad al fuego",
           "degrees": "ángulo", "chill": "Frío por golpe", "stun": "aturdido (s)", "lift": "elevación", "shatter-radius": "radio del estallido", "shatter-damage": "daño del estallido",
           "distance": "distancia", "height": "altura", "push": "empuje", "shatter": "bonus de estallar"},
}
