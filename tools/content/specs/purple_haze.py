ID = "purple_haze"
HEADER = "# Purple Haze (Pannacotta Fugo). The virus hits everyone, Fugo and allies included. Clouds last sun-factor as long in sunlight; dark-bonus boosts the virus in the dark."
ABILITIES = """
passive: { virus-damage: 0.6, max-charges: 5, dark-bonus: 0.3, sun-factor: 0.35, hunt: 0.5 }
fork: { cooldown: 3.0, reach: 3.5, damage: 3.0, charges: 1 }
capsule: { cooldown: 10.0, speed: 1.0, radius: 3, duration: 5 }
contagion: { cooldown: 14.0, range: 14, spread: 4, charges: 1 }
clean_hands: { cooldown: 18.0, duration: 5, level: 0 }
viral_outbreak: { cooldown: 110.0, capsules: 6, spread: 5, radius: 3.5, duration: 8 }
"""
STATS = "[{ stat: max-health, add: 1 }, { stat: attack-damage, add: 0.5 }]"
BRANCHES = [
    ("virus", "PURPLE_DYE", {"en": "Virus", "pt": "Vírus", "es": "Virus"}),
    ("capsules", "LIME_DYE", {"en": "Capsules", "pt": "Cápsulas", "es": "Cápsulas"}),
    ("control", "BUCKET", {"en": "Control", "pt": "Controle", "es": "Control"}),
]
NODES = {
    "virus": [
        N("virus_damage", "PURPLE_DYE", "Deadlier Strain", "Cepa Mais Letal", "Cepa Más Letal", A("passive", "virus-damage", 0.1), max=3),
        N("max_charges", "FERMENTED_SPIDER_EYE", "Viral Load", "Carga Viral", "Carga Viral", A("passive", "max-charges", 1)),
        N("dark_bonus", "SCULK", "Thrives in the Dark", "Prospera no Escuro", "Prospera en la Oscuridad", A("passive", "dark-bonus", 0.15)),
        N("fork_damage", "IRON_SWORD", "Sharp Fork", "Garfo Afiado", "Tenedor Afilado", A("fork", "damage", 0.6)),
        N("fork_charges", "SPIDER_EYE", "Dirty Fork", "Garfo Sujo", "Tenedor Sucio", A("fork", "charges", 1), cost=2),
        N("fork_cooldown", "CLOCK", "Quick Stab", "Facada Rápida", "Puñalada Rápida", A("fork", "cooldown", -0.4)),
        N("contagion_spread", "SLIME_BALL", "Wide Contagion", "Contágio Amplo", "Contagio Amplio", A("contagion", "spread", 1.5)),
        N("virus_damage_2", "WITHER_ROSE", "Flesh-Eating", "Come-carne", "Come-carne", A("passive", "virus-damage", 0.1), requires=["virus_damage"]),
        N("contagion_charges", "POISONOUS_POTATO", "Double Dose", "Dose Dupla", "Dosis Doble", A("contagion", "charges", 1), cost=2),
        N("contagion_cooldown", "COMPASS", "Pandemic", "Pandemia", "Pandemia", A("contagion", "cooldown", -2)),
        N("fury", "REDSTONE", "Fury", "Fúria", "Furia", cost=2),
        N("attack_damage", "NETHERITE_SCRAP", "Short Temper", "Pavio Curto", "Mal Genio", S("attack-damage", 0.5)),
        N("no_cure", "WITHER_SKELETON_SKULL", "No Cure", "Sem Cura", "Sin Cura"),
    ],
    "capsules": [
        N("capsule_radius", "LIME_DYE", "Wider Cloud", "Nuvem Maior", "Nube Mayor", A("capsule", "radius", 0.5), max=3),
        N("capsule_duration", "CLOCK", "Thick Cloud", "Nuvem Densa", "Nube Densa", A("capsule", "duration", 1)),
        N("capsule_speed", "ARROW", "Strong Throw", "Arremesso Forte", "Lanzamiento Fuerte", P("capsule", "speed", 20)),
        N("capsule_cooldown", "COMPASS", "Spare Capsules", "Cápsulas Extras", "Cápsulas de Repuesto", A("capsule", "cooldown", -1.5)),
        N("outbreak_capsules", "SLIME_BLOCK", "More Capsules", "Mais Cápsulas", "Más Cápsulas", A("viral_outbreak", "capsules", 2), cost=2),
        N("outbreak_radius", "HONEY_BLOCK", "Massive Outbreak", "Surto Enorme", "Brote Enorme", A("viral_outbreak", "radius", 0.5)),
        N("outbreak_duration", "CLOCK", "Lingering Plague", "Praga Persistente", "Plaga Persistente", A("viral_outbreak", "duration", 1.5)),
        N("sun_factor", "SUNFLOWER", "Hardened Virus", "Vírus Resistente", "Virus Resistente", A("passive", "sun-factor", 0.1)),
        N("outbreak_cooldown", "CRYING_OBSIDIAN", "Uncontrollable", "Incontrolável", "Incontrolable", A("viral_outbreak", "cooldown", -12)),
        N("outbreak_spread", "TNT", "Wide Spread", "Espalhado", "Esparcido", A("viral_outbreak", "spread", 1)),
        N("capsule_radius_2", "EMERALD", "Toxic Fog", "Neblina Tóxica", "Niebla Tóxica", A("capsule", "radius", 0.5), requires=["capsule_radius"]),
        N("cooldowns", "AMETHYST_SHARD", "Practice", "Prática", "Práctica", S("cooldown-reduction", 3)),
        N("feedback", "ENDER_EYE", "Feedback", "Feedback", "Feedback"),
    ],
    "control": [
        N("clean_duration", "BUCKET", "Thorough Wash", "Lavagem Completa", "Lavado Completo", A("clean_hands", "duration", 1.5), max=3),
        N("clean_cooldown", "CLOCK", "Wash Often", "Lavar Sempre", "Lavar Seguido", A("clean_hands", "cooldown", -2.5)),
        N("clean_level", "SHIELD", "Clean Conscience", "Consciência Limpa", "Conciencia Limpia", A("clean_hands", "level", 1), cost=2),
        N("health", "APPLE", "Survivor", "Sobrevivente", "Superviviente", S("max-health", 1)),
        N("armor", "IRON_CHESTPLATE", "Gang Suit", "Terno da Gangue", "Traje de la Banda", S("armor", 1)),
        N("tenacity", "OBSIDIAN", "Calm Down, Fugo", "Calma, Fugo", "Calma, Fugo", S("tenacity", 0.1)),
        N("speed", "LEATHER_BOOTS", "Keep Your Distance", "Mantenha Distância", "Mantén la Distancia", S("movement-speed", 3)),
        N("knockback", "ANVIL", "Steady", "Firme", "Firme", S("knockback-resistance", 0.1)),
        N("attack_speed", "GOLDEN_AXE", "Fast Fork", "Garfo Rápido", "Tenedor Rápido", S("attack-speed", 0.1)),
        N("health_2", "GOLDEN_APPLE", "Immune System", "Sistema Imunológico", "Sistema Inmune", S("max-health", 1), requires=["health"]),
        N("hunt", "CROSSBOW", "Predator", "Predador", "Depredador", A("passive", "hunt", 0.25)),
        N("contagion_range", "SPYGLASS", "Far Reach", "Longo Alcance", "Largo Alcance", A("contagion", "range", 4)),
        N("genius", "ENCHANTED_BOOK", "IQ 152", "QI 152", "CI 152", S("cooldown-reduction", 5), A("clean_hands", "duration", 2)),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Purple Haze (Fugo)", "summary": "<gray>The deadliest virus in the game, deadly to Fugo too. Dies in sunlight.",
           "abilities": names({"fork": "Fork Stab", "capsule": "Capsule", "contagion": "Contagion", "clean_hands": "Clean Hands", "viral_outbreak": "Viral Outbreak"}),
           "shout": {"outbreak": "<dark_purple><bold>UBASHAAA!", "kill": "<dark_purple>Purple Haze doesn't know restraint."},
           "no-carriers": "<red>Nobody nearby carries the virus.",
           "descriptions": {"fury": "You earn XP from killing players, like a predator.", "no_cure": "The virus stops its victims from regenerating.",
                            "feedback": "The virus no longer hurts you or your allies, but clouds last less.",
                            "genius": "Fugo's genius: cooldowns are shorter and Clean Hands lasts longer.",
                            "fork_charges": "Fork Stab leaves one more virus charge.", "contagion_charges": "Contagion passes on one more charge.",
                            "clean_level": "Clean Hands gives Resistance II.", "outbreak_capsules": "Viral Outbreak opens two more capsules."}},
    "pt": {"name": "Purple Haze (Fugo)", "summary": "<gray>O vírus mais letal do jogo, letal até pro Fugo. Morre na luz do sol.",
           "abilities": names({"fork": "Garfada", "capsule": "Cápsula", "contagion": "Contágio", "clean_hands": "Limpar as Mãos", "viral_outbreak": "Surto Viral"}),
           "shout": {"outbreak": "<dark_purple><bold>UBASHAAA!", "kill": "<dark_purple>O Purple Haze não conhece limites."},
           "no-carriers": "<red>Ninguém por perto carrega o vírus.",
           "descriptions": {"fury": "Você ganha XP matando jogadores, como um predador.", "no_cure": "O vírus impede as vítimas de regenerar.",
                            "feedback": "O vírus não te machuca mais nem seus aliados, mas as nuvens duram menos.",
                            "genius": "A genialidade do Fugo: recargas menores e o Limpar as Mãos dura mais.",
                            "fork_charges": "A Garfada deixa uma carga de vírus a mais.", "contagion_charges": "O Contágio passa uma carga a mais.",
                            "clean_level": "O Limpar as Mãos dá Resistência II.", "outbreak_capsules": "O Surto Viral abre duas cápsulas a mais."}},
    "es": {"name": "Purple Haze (Fugo)", "summary": "<gray>El virus más letal del juego, letal incluso para Fugo. Muere bajo el sol.",
           "abilities": names({"fork": "Tenedorazo", "capsule": "Cápsula", "contagion": "Contagio", "clean_hands": "Lavarse las Manos", "viral_outbreak": "Brote Viral"}),
           "shout": {"outbreak": "<dark_purple><bold>¡UBASHAAA!", "kill": "<dark_purple>Purple Haze no conoce la contención."},
           "no-carriers": "<red>Nadie cerca lleva el virus.",
           "descriptions": {"fury": "Ganas XP matando jugadores, como un depredador.", "no_cure": "El virus impide que sus víctimas se regeneren.",
                            "feedback": "El virus ya no te daña a ti ni a tus aliados, pero las nubes duran menos.",
                            "genius": "El genio de Fugo: recargas más cortas y Lavarse las Manos dura más.",
                            "fork_charges": "El Tenedorazo deja una carga de virus más.", "contagion_charges": "El Contagio pasa una carga más.",
                            "clean_level": "Lavarse las Manos da Resistencia II.", "outbreak_capsules": "El Brote Viral abre dos cápsulas más."}},
}
PARAMS = {
    "en": {"virus-damage": "virus damage", "max-charges": "max charges", "dark-bonus": "dark bonus", "sun-factor": "sunlight duration", "hunt": "hunt XP", "charges": "charges", "spread": "spread", "capsules": "capsules"},
    "pt": {"virus-damage": "dano do vírus", "max-charges": "cargas máximas", "dark-bonus": "bônus no escuro", "sun-factor": "duração no sol", "hunt": "XP de caça", "charges": "cargas", "spread": "espalhamento", "capsules": "cápsulas"},
    "es": {"virus-damage": "daño del virus", "max-charges": "cargas máximas", "dark-bonus": "bonus en la oscuridad", "sun-factor": "duración al sol", "hunt": "XP de caza", "charges": "cargas", "spread": "dispersión", "capsules": "cápsulas"},
}
