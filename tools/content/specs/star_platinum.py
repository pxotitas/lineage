ID = "star_platinum"
HEADER = "# Star Platinum (Jotaro Kujo). Precise and strong. Short time stop of its own; time-resist is how long Jotaro moves in someone else's."
ABILITIES = """
passive: { time-resist: 1.0 }
ora_rush: { cooldown: 7.0, duration: 1.5, interval-ticks: 3, range: 3.2, damage: 1.5, finisher-knockback: 1.3 }
star_finger: { cooldown: 6.0, range: 6, damage: 5.0, knockback: 0.6, pierce: 2 }
bearing_shot: { cooldown: 8.0, speed: 3.0, damage: 6.0, stun: 0.4 }
precise_catch: { cooldown: 14.0, duration: 1.5, radius: 4, resistance: 0 }
star_platinum_the_world: { cooldown: 100.0, duration: 2, radius: 16 }
"""
STATS = "[{ stat: max-health, add: 2 }, { stat: attack-damage, add: 1 }]"
BRANCHES = [
    ("ora", "IRON_INGOT", {"en": "ORA", "pt": "ORA", "es": "ORA"}),
    ("precision", "SPYGLASS", {"en": "Precision", "pt": "Precisão", "es": "Precisión"}),
    ("jotaro", "BLACK_WOOL", {"en": "Jotaro", "pt": "Jotaro", "es": "Jotaro"}),
]
NODES = {
    "ora": [
        N("ora_damage", "IRON_INGOT", "ORA ORA", "ORA ORA", "ORA ORA", A("ora_rush", "damage", 0.15), max=3),
        N("ora_duration", "CLOCK", "Longer Rush", "Rajada Mais Longa", "Ráfaga Más Larga", A("ora_rush", "duration", 0.3)),
        N("ora_range", "STICK", "Long Reach", "Alcance Longo", "Alcance Largo", A("ora_rush", "range", 0.4)),
        N("ora_cooldown", "COMPASS", "Relentless", "Implacável", "Implacable", A("ora_rush", "cooldown", -0.8)),
        N("ora_knockback", "PISTON", "Final ORA", "ORA Final", "ORA Final", A("ora_rush", "finisher-knockback", 0.3)),
        N("attack_damage", "NETHERITE_SCRAP", "Stand Strength", "Força do Stand", "Fuerza del Stand", S("attack-damage", 0.5)),
        N("attack_speed", "GOLDEN_AXE", "Fast Fists", "Punhos Rápidos", "Puños Rápidos", S("attack-speed", 0.1)),
        N("ora_damage_2", "DIAMOND", "Star Fists", "Punhos de Estrela", "Puños de Estrella", A("ora_rush", "damage", 0.15), requires=["ora_damage"]),
        N("finger_damage", "PRISMARINE_SHARD", "Star Finger", "Star Finger", "Star Finger", A("star_finger", "damage", 1)),
        N("finger_range", "END_ROD", "Longer Finger", "Dedo Mais Longo", "Dedo Más Largo", A("star_finger", "range", 1.5)),
        N("finger_pierce", "ARROW", "Through and Through", "De Lado a Lado", "De Lado a Lado", A("star_finger", "pierce", 1)),
        N("finger_cooldown", "CLOCK", "Quick Finger", "Dedo Rápido", "Dedo Rápido", A("star_finger", "cooldown", -1)),
        N("ora_ora_ora", "NETHER_STAR", "ORAORAORA", "ORAORAORA", "ORAORAORA", A("ora_rush", "duration", 1), A("ora_rush", "damage", 0.3), A("ora_rush", "cooldown", 2)),
    ],
    "precision": [
        N("bearing_damage", "IRON_NUGGET", "Heavy Bearing", "Rolamento Pesado", "Rodamiento Pesado", A("bearing_shot", "damage", 1), max=3),
        N("bearing_speed", "ARROW", "Faster Flick", "Peteleco Rápido", "Capirotazo Rápido", P("bearing_shot", "speed", 15)),
        N("bearing_stun", "COBWEB", "Staggering", "Atordoante", "Aturdidor", A("bearing_shot", "stun", 0.2)),
        N("bearing_cooldown", "COMPASS", "Pocket Full", "Bolso Cheio", "Bolsillo Lleno", A("bearing_shot", "cooldown", -1.5)),
        N("catch_duration", "SHIELD", "Long Guard", "Guarda Longa", "Guardia Larga", A("precise_catch", "duration", 0.5)),
        N("catch_radius", "SPYGLASS", "Sharp Eyes", "Olhos Afiados", "Ojos Agudos", A("precise_catch", "radius", 1)),
        N("catch_cooldown", "CLOCK", "Always Watching", "Sempre Atento", "Siempre Atento", A("precise_catch", "cooldown", -2)),
        N("catch_resistance", "IRON_CHESTPLATE", "Unbreakable Guard", "Guarda Inquebrável", "Guardia Irrompible", A("precise_catch", "resistance", 1), cost=2),
        N("stop_duration", "CLOCK", "Half a Second More", "Meio Segundo a Mais", "Medio Segundo Más", A("star_platinum_the_world", "duration", 0.5)),
        N("stop_cooldown", "RECOVERY_COMPASS", "Star Platinum: The World", "Star Platinum: The World", "Star Platinum: The World", A("star_platinum_the_world", "cooldown", -10)),
        N("time_resist", "ENDER_EYE", "Same Type of Stand", "Mesmo Tipo de Stand", "Mismo Tipo de Stand", A("passive", "time-resist", 0.5)),
        N("stop_radius", "ENDER_PEARL", "Wider Stop", "Parada Maior", "Detención Mayor", A("star_platinum_the_world", "radius", 4)),
        N("yare_yare_daze", "BLACK_WOOL", "Yare Yare Daze", "Yare Yare Daze", "Yare Yare Daze", A("star_platinum_the_world", "duration", 1), A("passive", "time-resist", 1)),
    ],
    "jotaro": [
        N("health", "APPLE", "Delinquent", "Delinquente", "Delincuente", S("max-health", 1), max=3),
        N("armor", "LEATHER_CHESTPLATE", "Long Coat", "Sobretudo", "Abrigo Largo", S("armor", 1)),
        N("knockback", "ANVIL", "Immovable", "Imóvel", "Inamovible", S("knockback-resistance", 0.1)),
        N("tenacity", "OBSIDIAN", "Cold Stare", "Olhar Frio", "Mirada Fría", S("tenacity", 0.1)),
        N("speed", "LEATHER_BOOTS", "Long Strides", "Passadas Longas", "Zancadas Largas", S("movement-speed", 3)),
        N("cooldowns", "AMETHYST_SHARD", "Marine Biologist", "Biólogo Marinho", "Biólogo Marino", S("cooldown-reduction", 3)),
        N("armor_2", "CHAINMAIL_CHESTPLATE", "Chain Collar", "Corrente na Gola", "Cadena en el Cuello", S("armor", 1), requires=["armor"]),
        N("health_2", "GOLDEN_APPLE", "Joestar Blood", "Sangue Joestar", "Sangre Joestar", S("max-health", 1), requires=["health"]),
        N("tenacity_2", "CRYING_OBSIDIAN", "Unshakable", "Inabalável", "Inquebrantable", S("tenacity", 0.1), requires=["tenacity"]),
        N("attack_damage_2", "IRON_SWORD", "Heavy Hands", "Mãos Pesadas", "Manos Pesadas", S("attack-damage", 0.5)),
        N("knockback_2", "IRON_BLOCK", "Wall", "Muralha", "Muralla", S("knockback-resistance", 0.1), requires=["knockback"]),
        N("speed_2", "FEATHER", "Swift", "Ligeiro", "Ligero", S("movement-speed", 3), requires=["speed"]),
        N("good_grief", "TOTEM_OF_UNDYING", "Good Grief", "Que Saco", "Qué Fastidio", S("max-health", 3), S("armor", 2)),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Star Platinum (Jotaro)", "summary": "<gray>Precise, strong and fast. A short time stop, and it moves in anyone else's.",
           "abilities": names({"ora_rush": "ORA ORA", "star_finger": "Star Finger", "bearing_shot": "Bearing Shot", "precise_catch": "Precise Catch", "star_platinum_the_world": "Star Platinum: The World"}),
           "shout": {"ora": "<dark_purple><bold>ORA ORA ORA ORA!", "the-world": "<dark_purple><bold>Star Platinum: The World!", "kill": "<dark_purple>Yare yare daze."},
           "descriptions": {"ora_ora_ora": "The ORA rush lasts a full second longer and hits harder, but takes longer to recharge.",
                            "yare_yare_daze": "Your time stop lasts a second longer and you move longer in others'.",
                            "good_grief": "A much tougher body: more health and armour.", "catch_resistance": "Precise Catch gives Resistance II."}},
    "pt": {"name": "Star Platinum (Jotaro)", "summary": "<gray>Preciso, forte e rápido. Para o tempo por pouco e se move no tempo parado dos outros.",
           "abilities": names({"ora_rush": "ORA ORA", "star_finger": "Star Finger", "bearing_shot": "Tiro de Rolamento", "precise_catch": "Pegada Precisa", "star_platinum_the_world": "Star Platinum: The World"}),
           "shout": {"ora": "<dark_purple><bold>ORA ORA ORA ORA!", "the-world": "<dark_purple><bold>Star Platinum: The World!", "kill": "<dark_purple>Yare yare daze."},
           "descriptions": {"ora_ora_ora": "A rajada ORA dura um segundo a mais e bate mais forte, mas demora mais pra recarregar.",
                            "yare_yare_daze": "Seu tempo parado dura um segundo a mais e você se move por mais tempo no dos outros.",
                            "good_grief": "Um corpo bem mais resistente: mais vida e armadura.", "catch_resistance": "A Pegada Precisa dá Resistência II."}},
    "es": {"name": "Star Platinum (Jotaro)", "summary": "<gray>Preciso, fuerte y rápido. Detiene el tiempo poco y se mueve en el tiempo detenido de otros.",
           "abilities": names({"ora_rush": "ORA ORA", "star_finger": "Star Finger", "bearing_shot": "Disparo de Rodamiento", "precise_catch": "Atrapada Precisa", "star_platinum_the_world": "Star Platinum: The World"}),
           "shout": {"ora": "<dark_purple><bold>¡ORA ORA ORA ORA!", "the-world": "<dark_purple><bold>¡Star Platinum: The World!", "kill": "<dark_purple>Yare yare daze."},
           "descriptions": {"ora_ora_ora": "La ráfaga ORA dura un segundo más y golpea más fuerte, pero tarda más en recargarse.",
                            "yare_yare_daze": "Tu tiempo detenido dura un segundo más y te mueves más tiempo en el de otros.",
                            "good_grief": "Un cuerpo mucho más resistente: más vida y armadura.", "catch_resistance": "La Atrapada Precisa da Resistencia II."}},
}
PARAMS = {
    "en": {"resistance": "resistance level"},
    "pt": {"resistance": "nível de resistência"},
    "es": {"resistance": "nivel de resistencia"},
}
