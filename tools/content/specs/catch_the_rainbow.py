ID = "catch_the_rainbow"
HEADER = "# Catch the Rainbow (Blackmore). Freezes raindrops in the air. Strong in the rain; outside it only a weak drizzle answers (less damage, longer cooldowns)."
ABILITIES = """
passive: { dry-damage: 0.6, dry-cooldown: 1.5 }
cutting_drops: { cooldown: 5.0, range: 12, damage: 2.0, bleed: 1.0, bleed-hits: 3 }
binding_drops: { cooldown: 10.0, range: 12, radius: 2.5, root: 1.5, damage: 1.0 }
rain_stairs: { cooldown: 9.0, height: 0.9, push: 1.2, steps: 3 }
droplet_body: { cooldown: 16.0, immune: 1.0, range: 8 }
still_storm: { cooldown: 100.0, radius: 10, duration: 7, damage: 1.0, bleed: 0.5, slow: 0.3 }
"""
STATS = "[{ stat: movement-speed, add: 3 }]"
BRANCHES = [
    ("drops", "PRISMARINE_SHARD", {"en": "Drops", "pt": "Gotas", "es": "Gotas"}),
    ("rain", "WATER_BUCKET", {"en": "Rain", "pt": "Chuva", "es": "Lluvia"}),
    ("storm", "LIGHT_BLUE_STAINED_GLASS", {"en": "Still Storm", "pt": "Tempestade Parada", "es": "Tormenta Quieta"}),
]
NODES = {
    "drops": [
        N("cut_damage", "PRISMARINE_SHARD", "Sharp Drops", "Gotas Afiadas", "Gotas Afiladas", A("cutting_drops", "damage", 0.5), max=3),
        N("cut_range", "SPYGLASS", "Far Drops", "Gotas Distantes", "Gotas Lejanas", A("cutting_drops", "range", 3)),
        N("cut_cooldown", "CLOCK", "Steady Rain", "Chuva Constante", "Lluvia Constante", A("cutting_drops", "cooldown", -0.6)),
        N("cut_bleed", "REDSTONE", "Deep Cuts", "Cortes Fundos", "Cortes Profundos", A("cutting_drops", "bleed", 0.3)),
        N("bind_root", "COBWEB", "Firm Grip", "Aperto Firme", "Agarre Firme", A("binding_drops", "root", 0.4)),
        N("bind_radius", "ENDER_PEARL", "Wide Net", "Rede Larga", "Red Amplia", A("binding_drops", "radius", 0.8)),
        N("bind_cooldown", "COMPASS", "Quick Net", "Rede Rápida", "Red Rápida", A("binding_drops", "cooldown", -1.5)),
        N("cut_bleed_hits", "RED_DYE", "Open Wounds", "Feridas Abertas", "Heridas Abiertas", A("cutting_drops", "bleed-hits", 2), requires=["cut_damage"]),
        N("bind_damage", "IRON_NUGGET", "Piercing Net", "Rede Perfurante", "Red Perforante", A("binding_drops", "damage", 1.0)),
        N("bind_range", "STRING", "Long Net", "Rede Longa", "Red Larga", A("binding_drops", "range", 3)),
        N("hood", "LEATHER_HELMET", "Hood", "Capuz", "Capucha", S("armor", 1)),
        N("patience", "OBSIDIAN", "Patience", "Paciência", "Paciencia", S("tenacity", 0.1)),
        N("rain_blades", "NETHER_STAR", "Rain Blades", "Lâminas de Chuva", "Cuchillas de Lluvia", A("cutting_drops", "damage", 1.5), A("cutting_drops", "bleed-hits", 2), cost=3),
    ],
    "rain": [
        N("stairs_steps", "OAK_STAIRS", "More Steps", "Mais Degraus", "Más Escalones", A("rain_stairs", "steps", 1), max=3),
        N("stairs_push", "FEATHER", "Long Stride", "Passada Longa", "Zancada Larga", A("rain_stairs", "push", 0.3)),
        N("stairs_height", "LADDER", "High Step", "Degrau Alto", "Escalón Alto", A("rain_stairs", "height", 0.2)),
        N("stairs_cooldown", "CLOCK", "Light Feet", "Pés Leves", "Pies Ligeros", A("rain_stairs", "cooldown", -1.5)),
        N("body_immune", "GLASS", "Scattered", "Espalhado", "Disperso", A("droplet_body", "immune", 0.3)),
        N("body_range", "ENDER_EYE", "Far Drift", "Deriva Longa", "Deriva Larga", A("droplet_body", "range", 3)),
        N("body_cooldown", "COMPASS", "Reform", "Reformar", "Reformar", A("droplet_body", "cooldown", -2)),
        N("stairs_steps_2", "STONE_STAIRS", "Endless Stairs", "Escada Sem Fim", "Escalera Sin Fin", A("rain_stairs", "steps", 1), requires=["stairs_steps"]),
        N("body_immune_2", "TINTED_GLASS", "Drops Everywhere", "Gotas em Todo Lugar", "Gotas por Todas Partes", A("droplet_body", "immune", 0.3), requires=["body_immune"]),
        N("dry_cooldown", "SPONGE", "Drizzle", "Garoa", "Llovizna", A("passive", "dry-cooldown", -0.1)),
        N("swift", "LEATHER_BOOTS", "Swift", "Ligeiro", "Veloz", S("movement-speed", 3)),
        N("tough", "IRON_CHESTPLATE", "Tough", "Resistente", "Resistente", S("max-health", 1)),
        N("rain_walker", "NETHER_STAR", "Rain Walker", "Andarilho da Chuva", "Caminante de la Lluvia", A("passive", "dry-damage", 0.2), A("passive", "dry-cooldown", -0.2), cost=3),
    ],
    "storm": [
        N("storm_duration", "LIGHT_BLUE_STAINED_GLASS", "Longer Storm", "Tempestade Mais Longa", "Tormenta Más Larga", A("still_storm", "duration", 1), max=3),
        N("storm_radius", "ENDER_EYE", "Wider Storm", "Tempestade Maior", "Tormenta Mayor", A("still_storm", "radius", 2)),
        N("storm_damage", "PRISMARINE_CRYSTALS", "Frozen Edges", "Bordas Congeladas", "Bordes Congelados", A("still_storm", "damage", 0.3)),
        N("storm_bleed", "REDSTONE", "Hanging Blades", "Lâminas Suspensas", "Cuchillas Suspendidas", A("still_storm", "bleed", 0.2)),
        N("storm_slow", "COBWEB", "Thick Rain", "Chuva Densa", "Lluvia Densa", A("still_storm", "slow", 0.1)),
        N("storm_cooldown", "COMPASS", "Forecast", "Previsão", "Pronóstico", A("still_storm", "cooldown", -10)),
        N("cold", "SNOWBALL", "Cold Rain", "Chuva Fria", "Lluvia Fría", S("armor", 1)),
        N("storm_duration_2", "BLUE_STAINED_GLASS", "Still Sky", "Céu Parado", "Cielo Quieto", A("still_storm", "duration", 1), requires=["storm_duration"]),
        N("storm_damage_2", "PRISMARINE_SHARD", "Glass Rain", "Chuva de Vidro", "Lluvia de Cristal", A("still_storm", "damage", 0.3), requires=["storm_damage"]),
        N("loner", "LANTERN", "Loner", "Solitário", "Solitario", S("cooldown-reduction", 3)),
        N("heart", "APPLE", "Hard Life", "Vida Dura", "Vida Dura", S("max-health", 1)),
        N("steady", "ANVIL", "Steady", "Firme", "Firme", S("knockback-resistance", 0.1)),
        N("frozen_world", "NETHER_STAR", "Frozen World", "Mundo Congelado", "Mundo Congelado", A("still_storm", "radius", 6), A("still_storm", "damage", 0.8), cost=3),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
AB = {"en": {"cutting_drops": "Cutting Drops", "binding_drops": "Binding Drops", "rain_stairs": "Rain Stairs", "droplet_body": "Droplet Body", "still_storm": "Still Storm"},
      "pt": {"cutting_drops": "Gotas Cortantes", "binding_drops": "Gotas que Prendem", "rain_stairs": "Escada de Chuva", "droplet_body": "Corpo em Gotas", "still_storm": "Tempestade Parada"},
      "es": {"cutting_drops": "Gotas Cortantes", "binding_drops": "Gotas que Atrapan", "rain_stairs": "Escalera de Lluvia", "droplet_body": "Cuerpo de Gotas", "still_storm": "Tormenta Quieta"}}
LANG = {
    "en": {"name": "Catch the Rainbow (Blackmore)", "summary": "<gray>Freezes the rain in midair. Strong in the rain, only a weak drizzle outside it.", "abilities": names(AB["en"]),
           "shout": {"storm": "<aqua><bold>Catch the Rainbow.", "kill": "<aqua>Even the rain stops for you.", "dry": "<gray>The rain stopped..."},
           "descriptions": {"rain_blades": "Cutting Drops hit much harder and make the target bleed longer.",
                            "rain_walker": "Outside the rain your drizzle is stronger and recharges faster.",
                            "frozen_world": "Still Storm covers a much larger area and cuts deeper."}},
    "pt": {"name": "Catch the Rainbow (Blackmore)", "summary": "<gray>Congela a chuva no ar. Forte na chuva, só uma garoa fraca fora dela.", "abilities": names(AB["pt"]),
           "shout": {"storm": "<aqua><bold>Catch the Rainbow.", "kill": "<aqua>Até a chuva para por você.", "dry": "<gray>A chuva parou..."},
           "descriptions": {"rain_blades": "As Gotas Cortantes batem bem mais forte e fazem sangrar por mais tempo.",
                            "rain_walker": "Fora da chuva sua garoa fica mais forte e recarrega mais rápido.",
                            "frozen_world": "A Tempestade Parada cobre uma área bem maior e corta mais fundo."}},
    "es": {"name": "Catch the Rainbow (Blackmore)", "summary": "<gray>Congela la lluvia en el aire. Fuerte bajo la lluvia, solo una llovizna débil fuera de ella.", "abilities": names(AB["es"]),
           "shout": {"storm": "<aqua><bold>Catch the Rainbow.", "kill": "<aqua>Hasta la lluvia se detiene por ti.", "dry": "<gray>La lluvia paró..."},
           "descriptions": {"rain_blades": "Las Gotas Cortantes golpean mucho más fuerte y hacen sangrar más tiempo.",
                            "rain_walker": "Fuera de la lluvia tu llovizna es más fuerte y recarga más rápido.",
                            "frozen_world": "La Tormenta Quieta cubre un área mucho mayor y corta más hondo."}},
}
PARAMS = {
    "en": {"dry-damage": "power out of rain", "dry-cooldown": "cooldown out of rain", "bleed": "bleed per hit", "bleed-hits": "bleed hits", "root": "root (s)", "height": "step height", "steps": "steps", "immune": "immune (s)"},
    "pt": {"dry-damage": "força fora da chuva", "dry-cooldown": "recarga fora da chuva", "bleed": "sangramento por tique", "bleed-hits": "tiques de sangramento", "root": "preso (s)", "height": "altura do degrau", "steps": "degraus", "immune": "imune (s)"},
    "es": {"dry-damage": "fuerza fuera de la lluvia", "dry-cooldown": "recarga fuera de la lluvia", "bleed": "sangrado por tic", "bleed-hits": "tics de sangrado", "root": "atrapado (s)", "height": "altura del escalón", "steps": "escalones", "immune": "inmune (s)"},
}
