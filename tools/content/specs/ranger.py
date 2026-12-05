ID = "ranger"
HEADER = "# Ranger. Trailblazer: Speed I in forests and taigas, save-chance of not spending an arrow; Slowness I in an iron, diamond or netherite chestplate. Cooldowns are seconds."
ABILITIES = """
passive: { save-chance: 0.3, alpha-respawn: 30.0 }
grapple_arrow: { cooldown: 9.0, speed: 2.5, range: 20, damage: 4.0, pull: 3.0, slow: 0.3, slow-duration: 1.5 }
bear_trap: { cooldown: 14.0, range: 8, radius: 1.2, lifetime: 30, damage: 4.0, root: 2.0, trapper-max: 3 }
marked_shot: { cooldown: 8.0, windup-ticks: 8, range: 40, damage: 6.0, mark: 6.0, mark-bonus: 0.15, hawk-radius: 10 }
call_pack: { cooldown: 30.0, count: 2, lifetime: 20, wolf-damage: 3.0, wolf-health: 20 }
arrow_rain: { cooldown: 90.0, range: 30, radius: 6.0, windup-ticks: 20, duration: 4.0, interval-ticks: 5, damage: 2.0, slow: 0.3 }
"""
STATS = "[{ stat: max-health, add: 1 }, { stat: movement-speed, add: 2 }]"
BRANCHES = [
    ("bow", "BOW", {"en": "Bow", "pt": "Arco", "es": "Arco"}),
    ("pack", "BONE", {"en": "Pack", "pt": "Matilha", "es": "Manada"}),
    ("hunt", "IRON_TRAPDOOR", {"en": "Hunt", "pt": "Caça", "es": "Caza"}),
]
NODES = {
    "bow": [
        N("marked_damage", "ARROW", "Heavy Arrow", "Flecha Pesada", "Flecha Pesada", A("marked_shot", "damage", 1), max=3),
        N("marked_windup", "STRING", "Quick Draw", "Puxada Rápida", "Tensado Rápido", A("marked_shot", "windup-ticks", -2)),
        N("marked_bonus", "TARGET", "Weak Spot", "Ponto Fraco", "Punto Débil", A("marked_shot", "mark-bonus", 0.05)),
        N("grapple_damage", "TRIPWIRE_HOOK", "Barbed Hook", "Gancho Farpado", "Gancho con Púas", A("grapple_arrow", "damage", 0.75)),
        N("grapple_range", "LEAD", "Long Rope", "Corda Longa", "Cuerda Larga", A("grapple_arrow", "range", 4)),
        N("grapple_cooldown", "CLOCK", "Coiled Rope", "Corda Enrolada", "Cuerda Enrollada", A("grapple_arrow", "cooldown", -1)),
        N("save_chance", "SPECTRAL_ARROW", "Frugal Quiver", "Aljava Econômica", "Carcaj Ahorrador", A("passive", "save-chance", 0.1)),
        N("marked_damage_2", "TIPPED_ARROW", "Broadhead", "Ponta Larga", "Punta Ancha", A("marked_shot", "damage", 1), requires=["marked_damage"]),
        N("marked_duration", "GLOWSTONE_DUST", "Lasting Mark", "Marca Duradoura", "Marca Duradera", A("marked_shot", "mark", 1.5)),
        N("marked_cooldown", "COMPASS", "Next Shot", "Próximo Tiro", "Siguiente Disparo", A("marked_shot", "cooldown", -1)),
        N("rain_damage", "FLINT", "Sharp Rain", "Chuva Afiada", "Lluvia Afilada", A("arrow_rain", "damage", 0.5)),
        N("rain_radius", "FEATHER", "Wide Volley", "Saraivada Larga", "Andanada Amplia", A("arrow_rain", "radius", 1)),
        N("hawk_eye", "ENDER_EYE", "Hawk Eye", "Olho de Falcão", "Ojo de Halcón"),
    ],
    "pack": [
        N("wolf_damage", "BONE", "Sharp Fangs", "Presas Afiadas", "Colmillos Afilados", A("call_pack", "wolf-damage", 0.5), max=3),
        N("wolf_health", "COOKED_BEEF", "Well Fed", "Bem Alimentados", "Bien Alimentados", A("call_pack", "wolf-health", 4)),
        N("wolf_lifetime", "CLOCK", "Loyal", "Leais", "Leales", A("call_pack", "lifetime", 4)),
        N("health", "APPLE", "Hardy", "Resistente", "Resistente", S("max-health", 1)),
        N("pack_cooldown", "GOAT_HORN", "Quick Howl", "Uivo Rápido", "Aullido Rápido", A("call_pack", "cooldown", -3)),
        N("speed", "LEATHER_BOOTS", "Run with Wolves", "Correr com Lobos", "Correr con Lobos", S("movement-speed", 3)),
        N("armor", "LEATHER_CHESTPLATE", "Hide Armor", "Armadura de Couro", "Armadura de Cuero", S("armor", 1)),
        N("wolf_damage_2", "WOLF_ARMOR", "Pack Hunter", "Caçador em Bando", "Cazador en Manada", A("call_pack", "wolf-damage", 0.5), requires=["wolf_damage"]),
        N("wolf_count", "LEAD", "Bigger Pack", "Matilha Maior", "Manada Mayor", A("call_pack", "count", 1), max=1),
        N("health_2", "GOLDEN_APPLE", "Wild Blood", "Sangue Selvagem", "Sangre Salvaje", S("max-health", 1), requires=["health"]),
        N("knockback", "OAK_LOG", "Deep Roots", "Raízes Fundas", "Raíces Profundas", S("knockback-resistance", 0.1)),
        N("alpha_respawn", "RECOVERY_COMPASS", "Back to Me", "De Volta pra Mim", "De Vuelta a Mí", A("passive", "alpha-respawn", -5)),
        N("alpha", "WOLF_SPAWN_EGG", "Alpha", "Alfa", "Alfa"),
    ],
    "hunt": [
        N("trap_damage", "IRON_TRAPDOOR", "Jagged Jaws", "Mandíbulas Serrilhadas", "Mandíbulas Dentadas", A("bear_trap", "damage", 1), max=3),
        N("trap_root", "COBWEB", "Tight Grip", "Aperto Forte", "Agarre Fuerte", A("bear_trap", "root", 0.3)),
        N("trap_cooldown", "CLOCK", "Spare Traps", "Armadilhas Extras", "Trampas de Repuesto", A("bear_trap", "cooldown", -1)),
        N("trap_radius", "HEAVY_WEIGHTED_PRESSURE_PLATE", "Wide Plate", "Placa Larga", "Placa Ancha", A("bear_trap", "radius", 0.3)),
        N("grapple_slow", "SLIME_BALL", "Tangled", "Enroscado", "Enredado", A("grapple_arrow", "slow-duration", 0.5)),
        N("grapple_pull", "FISHING_ROD", "Reel In", "Puxar a Linha", "Recoger el Sedal", A("grapple_arrow", "pull", 1)),
        N("cooldowns", "AMETHYST_SHARD", "Patient Hunter", "Caçadora Paciente", "Cazadora Paciente", S("cooldown-reduction", 3)),
        N("trap_damage_2", "ANVIL", "Steel Jaws", "Mandíbulas de Aço", "Mandíbulas de Acero", A("bear_trap", "damage", 1), requires=["trap_damage"]),
        N("rain_duration", "WATER_BUCKET", "Long Storm", "Tempestade Longa", "Tormenta Larga", A("arrow_rain", "duration", 1)),
        N("rain_cooldown", "COMPASS", "Full Quiver", "Aljava Cheia", "Carcaj Lleno", A("arrow_rain", "cooldown", -8)),
        N("tenacity", "OBSIDIAN", "Steady", "Firme", "Firme", S("tenacity", 0.1)),
        N("rain_slow", "POWDER_SNOW_BUCKET", "Pinned Down", "Encurralado", "Acorralado", A("arrow_rain", "slow", 0.1)),
        N("trapper", "CHEST", "Trapper", "Armadilheira", "Trampera"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Ranger", "summary": "<gray>A hunter of the woods. Rope arrows, traps, marks and a pack of wolves.",
           "abilities": names({"grapple_arrow": "Grapple Arrow", "bear_trap": "Bear Trap", "marked_shot": "Marked Shot", "call_pack": "Call the Pack", "arrow_rain": "Arrow Rain"}),
           "shout": {"arrow_rain": "<green><bold>Cover the sky.", "kill": "<green>Another trophy."},
           "wolf": "Wolf", "alpha": "Alpha",
           "descriptions": {"hawk_eye": "Marked Shot also makes every enemy near the first target glow.", "alpha": "A wolf stays with you all the time and comes back after it dies.",
                            "trapper": "Up to 3 Bear Traps on the ground at once."}},
    "pt": {"name": "Ranger", "summary": "<gray>Uma caçadora dos bosques. Flechas com corda, armadilhas, marcas e uma matilha de lobos.",
           "abilities": names({"grapple_arrow": "Flecha Gancho", "bear_trap": "Armadilha de Urso", "marked_shot": "Tiro Marcado", "call_pack": "Chamar a Matilha", "arrow_rain": "Chuva de Flechas"}),
           "shout": {"arrow_rain": "<green><bold>Cubram o céu.", "kill": "<green>Mais um troféu."},
           "wolf": "Lobo", "alpha": "Alfa",
           "descriptions": {"hawk_eye": "O Tiro Marcado também faz brilhar todo inimigo perto do primeiro alvo.", "alpha": "Um lobo fica com você o tempo todo e volta depois de morrer.",
                            "trapper": "Até 3 Armadilhas de Urso no chão ao mesmo tempo."}},
    "es": {"name": "Ranger", "summary": "<gray>Una cazadora de los bosques. Flechas con cuerda, trampas, marcas y una manada de lobos.",
           "abilities": names({"grapple_arrow": "Flecha Gancho", "bear_trap": "Trampa para Osos", "marked_shot": "Disparo Marcado", "call_pack": "Llamar a la Manada", "arrow_rain": "Lluvia de Flechas"}),
           "shout": {"arrow_rain": "<green><bold>Cubran el cielo.", "kill": "<green>Otro trofeo."},
           "wolf": "Lobo", "alpha": "Alfa",
           "descriptions": {"hawk_eye": "El Disparo Marcado también hace brillar a todo enemigo cerca del primer objetivo.", "alpha": "Un lobo se queda contigo todo el tiempo y vuelve después de morir.",
                            "trapper": "Hasta 3 Trampas para Osos en el suelo a la vez."}},
}
PARAMS = {
    "en": {"save-chance": "chance to save an arrow", "alpha-respawn": "Alpha return (s)", "slow-duration": "slow (s)", "trapper-max": "traps with Trapper",
           "windup-ticks": "windup (ticks)", "mark": "mark (s)", "mark-bonus": "mark bonus", "hawk-radius": "Hawk Eye radius", "wolf-damage": "wolf damage", "wolf-health": "wolf health"},
    "pt": {"save-chance": "chance de poupar flecha", "alpha-respawn": "volta do Alfa (s)", "slow-duration": "lentidão (s)", "trapper-max": "armadilhas com Armadilheira",
           "windup-ticks": "preparo (ticks)", "mark": "marca (s)", "mark-bonus": "bônus da marca", "hawk-radius": "raio do Olho de Falcão", "wolf-damage": "dano dos lobos", "wolf-health": "vida dos lobos"},
    "es": {"save-chance": "probabilidad de ahorrar flecha", "alpha-respawn": "regreso del Alfa (s)", "slow-duration": "lentitud (s)", "trapper-max": "trampas con Trampera",
           "windup-ticks": "preparación (ticks)", "mark": "marca (s)", "mark-bonus": "bonus de la marca", "hawk-radius": "radio del Ojo de Halcón", "wolf-damage": "daño de los lobos", "wolf-health": "vida de los lobos"},
}
