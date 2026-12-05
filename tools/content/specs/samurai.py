ID = "samurai"
HEADER = "# Samurai. Bushido: faster swings; hitting the same target combo-hits times within combo-window seconds opens a bleed. Cooldowns are seconds."
ABILITIES = """
passive: { combo-hits: 3, combo-window: 3.0, bleed: 1.0, bleed-hits: 3, focus-crit: 1.5, ronin-bonus: 0.15, mushin-cooldown: 30.0 }
tsubame_gaeshi: { cooldown: 7.0, lunge: 2.5, range: 3.5, arc: 110, damage: 5.0, return-damage: 4.0, return-ticks: 8, bleed: 1.0, bleed-hits: 3 }
iai_counter: { cooldown: 14.0, window: 1.0, damage: 6.0, stun: 0.5 }
petal_storm: { cooldown: 12.0, radius: 4.0, windup-ticks: 6, damage: 5.0, slow: 0.4, slow-duration: 1.5, hanami-heal: 1.0 }
light_step: { cooldown: 10.0, distance: 5.0, focus: 3.0 }
thousand_cuts: { cooldown: 90.0, range: 8.0, arc: 70, windup-ticks: 10, targets: 5, interval-ticks: 6, damage: 4.0, final-damage: 10.0 }
"""
STATS = "[{ stat: attack-speed, add: 0.4 }, { stat: armor, add: -2 }]"
BRANCHES = [
    ("blade", "NETHERITE_SWORD", {"en": "Blade", "pt": "Lâmina", "es": "Hoja"}),
    ("discipline", "SHIELD", {"en": "Discipline", "pt": "Disciplina", "es": "Disciplina"}),
    ("sakura", "PINK_PETALS", {"en": "Sakura", "pt": "Sakura", "es": "Sakura"}),
]
NODES = {
    "blade": [
        N("tsubame_damage", "IRON_SWORD", "Swallow's Edge", "Fio da Andorinha", "Filo de Golondrina", A("tsubame_gaeshi", "damage", 0.5), max=3),
        N("return_damage", "FEATHER", "Return Cut", "Corte de Volta", "Corte de Vuelta", A("tsubame_gaeshi", "return-damage", 0.5)),
        N("bleed", "REDSTONE", "Deep Wound", "Ferida Funda", "Herida Profunda", A("passive", "bleed", 0.25)),
        N("attack_damage", "NETHERITE_SCRAP", "Tempered Steel", "Aço Temperado", "Acero Templado", S("attack-damage", 0.5)),
        N("combo_hits", "LEAD", "Flowing Strikes", "Golpes Fluidos", "Golpes Fluidos", A("passive", "combo-hits", -1), max=1),
        N("bleed_hits", "RED_DYE", "Open Veins", "Veias Abertas", "Venas Abiertas", A("passive", "bleed-hits", 1)),
        N("attack_speed", "GOLDEN_SWORD", "Quick Hands", "Mãos Ligeiras", "Manos Ligeras", S("attack-speed", 0.2)),
        N("tsubame_damage_2", "DIAMOND_SWORD", "Second Swallow", "Segunda Andorinha", "Segunda Golondrina", A("tsubame_gaeshi", "damage", 0.5), requires=["tsubame_damage"]),
        N("tsubame_bleed", "CRIMSON_ROOTS", "Red Petals", "Pétalas Vermelhas", "Pétalos Rojos", A("tsubame_gaeshi", "bleed", 0.25)),
        N("combo_window", "CLOCK", "Relentless", "Implacável", "Implacable", A("passive", "combo-window", 1)),
        N("cuts_damage", "IRON_INGOT", "Many Cuts", "Muitos Cortes", "Muchos Cortes", A("thousand_cuts", "damage", 0.5)),
        N("final_damage", "NETHERITE_INGOT", "Last Cut", "Último Corte", "Último Corte", A("thousand_cuts", "final-damage", 2)),
        N("ronin", "LEATHER_CHESTPLATE", "Ronin", "Ronin", "Ronin"),
    ],
    "discipline": [
        N("counter_damage", "SHIELD", "Answer", "Resposta", "Respuesta", A("iai_counter", "damage", 1), max=3),
        N("counter_window", "CLOCK", "Patient Stance", "Postura Paciente", "Postura Paciente", A("iai_counter", "window", 0.15)),
        N("counter_stun", "ANVIL", "Shocking Cut", "Corte Atordoante", "Corte Aturdidor", A("iai_counter", "stun", 0.15)),
        N("health", "APPLE", "Steady Breath", "Respiração Firme", "Respiración Firme", S("max-health", 1)),
        N("armor", "IRON_CHESTPLATE", "Lacquered Plates", "Placas Laqueadas", "Placas Lacadas", S("armor", 1)),
        N("tenacity", "OBSIDIAN", "Unshaken", "Inabalável", "Inquebrantable", S("tenacity", 0.1)),
        N("counter_cooldown", "COMPASS", "Ready Again", "Pronto de Novo", "Listo Otra Vez", A("iai_counter", "cooldown", -1)),
        N("counter_damage_2", "DIAMOND", "Perfect Answer", "Resposta Perfeita", "Respuesta Perfecta", A("iai_counter", "damage", 1), requires=["counter_damage"]),
        N("focus_crit", "ARROW", "Opening", "Brecha", "Apertura", A("passive", "focus-crit", 0.15)),
        N("focus_window", "SUGAR", "Held Focus", "Foco Contido", "Foco Contenido", A("light_step", "focus", 1)),
        N("knockback", "IRON_BLOCK", "Rooted", "Enraizado", "Enraizado", S("knockback-resistance", 0.1)),
        N("health_2", "GOLDEN_APPLE", "Calm Mind", "Mente Calma", "Mente Calma", S("max-health", 1), requires=["health"]),
        N("mushin", "ENDER_EYE", "Mushin", "Mushin", "Mushin"),
    ],
    "sakura": [
        N("tsubame_range", "PINK_PETALS", "Long Arc", "Arco Longo", "Arco Largo", A("tsubame_gaeshi", "range", 0.5), max=3),
        N("tsubame_cooldown", "CLOCK", "Swift Swallow", "Andorinha Veloz", "Golondrina Veloz", A("tsubame_gaeshi", "cooldown", -0.5)),
        N("lunge", "FEATHER", "Wind Step", "Passo do Vento", "Paso del Viento", A("tsubame_gaeshi", "lunge", 1)),
        N("storm_damage", "CHERRY_LEAVES", "Sharp Petals", "Pétalas Afiadas", "Pétalos Afilados", A("petal_storm", "damage", 0.75)),
        N("storm_radius", "CHERRY_SAPLING", "Wide Bloom", "Florada Ampla", "Floración Amplia", A("petal_storm", "radius", 0.5)),
        N("storm_cooldown", "COMPASS", "Spring Again", "Outra Primavera", "Otra Primavera", A("petal_storm", "cooldown", -1)),
        N("step_cooldown", "RABBIT_FOOT", "Light Feet", "Pés Leves", "Pies Ligeros", A("light_step", "cooldown", -1)),
        N("speed", "LEATHER_BOOTS", "Falling Petal", "Pétala Caindo", "Pétalo Cayendo", S("movement-speed", 3)),
        N("storm_slow", "COBWEB", "Petal Veil", "Véu de Pétalas", "Velo de Pétalos", A("petal_storm", "slow-duration", 0.5)),
        N("cooldowns", "AMETHYST_SHARD", "Seasons", "Estações", "Estaciones", S("cooldown-reduction", 3)),
        N("cuts_targets", "ENDER_PEARL", "One More", "Mais Um", "Uno Más", A("thousand_cuts", "targets", 1)),
        N("cuts_cooldown", "RECOVERY_COMPASS", "Blossom Cycle", "Ciclo da Florada", "Ciclo de Floración", A("thousand_cuts", "cooldown", -8)),
        N("hanami", "CHERRY_LOG", "Hanami", "Hanami", "Hanami"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Samurai", "summary": "<gray>A disciplined blade from the cherry groves. Quick cuts, counters and bleeding wounds.",
           "abilities": names({"tsubame_gaeshi": "Tsubame Gaeshi", "iai_counter": "Iai Counter", "petal_storm": "Petal Storm", "light_step": "Light Step", "thousand_cuts": "Thousand Cuts"}),
           "shout": {"counter": "<light_purple><bold>Iai!", "thousand_cuts": "<light_purple><bold>A thousand cuts.", "kill": "<light_purple>The petals fall."},
           "descriptions": {"ronin": "Without a chestplate, you deal 15% more damage.", "mushin": "Once every 30s, the Iai Counter fires by itself when you are hit.",
                            "hanami": "Petal Storm heals you a little for each enemy it hits."}},
    "pt": {"name": "Samurai", "summary": "<gray>Uma lâmina disciplinada dos bosques de cerejeira. Cortes rápidos, contra-ataques e sangramento.",
           "abilities": names({"tsubame_gaeshi": "Tsubame Gaeshi", "iai_counter": "Iai Counter", "petal_storm": "Tempestade de Pétalas", "light_step": "Passo Leve", "thousand_cuts": "Mil Cortes"}),
           "shout": {"counter": "<light_purple><bold>Iai!", "thousand_cuts": "<light_purple><bold>Mil cortes.", "kill": "<light_purple>As pétalas caem."},
           "descriptions": {"ronin": "Sem peitoral, você dá 15% a mais de dano.", "mushin": "Uma vez a cada 30s, o Iai Counter dispara sozinho quando você apanha.",
                            "hanami": "A Tempestade de Pétalas cura você um pouco por inimigo atingido."}},
    "es": {"name": "Samurái", "summary": "<gray>Una hoja disciplinada de los bosques de cerezos. Cortes rápidos, contraataques y sangrado.",
           "abilities": names({"tsubame_gaeshi": "Tsubame Gaeshi", "iai_counter": "Iai Counter", "petal_storm": "Tormenta de Pétalos", "light_step": "Paso Ligero", "thousand_cuts": "Mil Cortes"}),
           "shout": {"counter": "<light_purple><bold>¡Iai!", "thousand_cuts": "<light_purple><bold>Mil cortes.", "kill": "<light_purple>Los pétalos caen."},
           "descriptions": {"ronin": "Sin peto, haces un 15% más de daño.", "mushin": "Una vez cada 30s, el Iai Counter se activa solo cuando te golpean.",
                            "hanami": "La Tormenta de Pétalos te cura un poco por cada enemigo golpeado."}},
}
PARAMS = {
    "en": {"combo-hits": "hits for a bleed", "combo-window": "combo window (s)", "bleed": "bleed damage", "bleed-hits": "bleed ticks", "focus-crit": "critical multiplier",
           "ronin-bonus": "Ronin bonus", "mushin-cooldown": "Mushin cooldown (s)", "lunge": "lunge (blocks)", "arc": "arc (degrees)", "return-damage": "return damage",
           "return-ticks": "return delay (ticks)", "window": "window (s)", "stun": "stun (s)", "windup-ticks": "windup (ticks)", "slow": "slow", "slow-duration": "slow (s)",
           "hanami-heal": "Hanami heal", "distance": "distance (blocks)", "focus": "critical window (s)", "targets": "targets", "interval-ticks": "interval (ticks)", "final-damage": "last cut damage"},
    "pt": {"combo-hits": "golpes pro sangramento", "combo-window": "janela do combo (s)", "bleed": "dano do sangramento", "bleed-hits": "ticks de sangramento", "focus-crit": "multiplicador do crítico",
           "ronin-bonus": "bônus do Ronin", "mushin-cooldown": "recarga do Mushin (s)", "lunge": "avanço (blocos)", "arc": "arco (graus)", "return-damage": "dano da volta",
           "return-ticks": "atraso da volta (ticks)", "window": "janela (s)", "stun": "atordoamento (s)", "windup-ticks": "preparo (ticks)", "slow": "lentidão", "slow-duration": "lentidão (s)",
           "hanami-heal": "cura do Hanami", "distance": "distância (blocos)", "focus": "janela do crítico (s)", "targets": "alvos", "interval-ticks": "intervalo (ticks)", "final-damage": "dano do último corte"},
    "es": {"combo-hits": "golpes para el sangrado", "combo-window": "ventana del combo (s)", "bleed": "daño del sangrado", "bleed-hits": "ticks de sangrado", "focus-crit": "multiplicador del crítico",
           "ronin-bonus": "bonus de Ronin", "mushin-cooldown": "recarga de Mushin (s)", "lunge": "avance (bloques)", "arc": "arco (grados)", "return-damage": "daño de vuelta",
           "return-ticks": "retraso de vuelta (ticks)", "window": "ventana (s)", "stun": "aturdimiento (s)", "windup-ticks": "preparación (ticks)", "slow": "lentitud", "slow-duration": "lentitud (s)",
           "hanami-heal": "curación de Hanami", "distance": "distancia (bloques)", "focus": "ventana del crítico (s)", "targets": "objetivos", "interval-ticks": "intervalo (ticks)", "final-damage": "daño del último corte"},
}
