ID = "arachno"
HEADER = "# Arachno. Bites and webs stack Venom (max venom-max, gone after venom-seconds), each stack hurts venom-damage per second; at the maximum the target is paralysed. Climbs walls, spiders are kin, immune to poison. Cooldowns are seconds."
ABILITIES = """
passive: { venom-seconds: 6.0, venom-max: 5, paralysis-seconds: 1.0, venom-damage: 1.0, fang-bonus: 1.5, climb-speed: 0.22 }
bite: { cooldown: 5.0, distance: 3.0, pounce: 0.9, venom: 2, damage: 6.0, necrotic-bonus: 0.3 }
web_shot: { cooldown: 12.0, range: 20.0, root: 2.0, cocoon-seconds: 1.5 }
web_field: { cooldown: 18.0, radius: 5.0, duration: 6.0, slow: 0.6 }
pounce: { cooldown: 10.0, power: 1.5, lift: 0.55, radius: 2.0, damage: 5.0 }
brood: { cooldown: 100.0, duration: 12.0, spiders: 4, queen-range: 12.0 }
"""
STATS = "[{ stat: movement-speed, add: 0 }]"
BRANCHES = [
    ("fangs", "SPIDER_EYE", {"en": "Fangs", "pt": "Presas", "es": "Colmillos"}),
    ("silk", "STRING", {"en": "Silk", "pt": "Seda", "es": "Seda"}),
    ("huntress", "COBWEB", {"en": "Huntress", "pt": "Caçadora", "es": "Cazadora"}),
]
NODES = {
    "fangs": [
        N("bite_damage", "IRON_SWORD", "Sharp Fangs", "Presas Afiadas", "Colmillos Afilados", A("bite", "damage", 0.5), max=3),
        N("bite_distance", "FEATHER", "Long Pounce", "Bote Longo", "Salto Largo", A("bite", "distance", 0.3)),
        N("bite_cooldown", "CLOCK", "Quick Bite", "Mordida Rápida", "Mordisco Rápido", A("bite", "cooldown", -0.5)),
        N("venom_damage", "FERMENTED_SPIDER_EYE", "Potent Venom", "Peçonha Potente", "Veneno Potente", A("passive", "venom-damage", 0.1), max=3),
        N("venom_seconds", "CLOCK", "Lasting Venom", "Peçonha Duradoura", "Veneno Duradero", A("passive", "venom-seconds", 1)),
        N("fang_bonus", "DIAMOND_SWORD", "Fang Edge", "Fio da Presa", "Filo del Colmillo", A("passive", "fang-bonus", 0.5)),
        N("bite_damage_2", "NETHERITE_SWORD", "Deep Bite", "Mordida Funda", "Mordisco Hondo", A("bite", "damage", 0.5), requires=["bite_damage"]),
        N("paralysis", "SLIME_BALL", "Numbing Toxin", "Toxina Anestésica", "Toxina Adormecedora", A("passive", "paralysis-seconds", 0.2)),
        N("pounce_damage", "RABBIT_FOOT", "Hunting Leap", "Salto de Caça", "Salto de Caza", A("pounce", "damage", 0.5)),
        N("pounce_radius", "COMPASS", "Wide Landing", "Pouso Largo", "Aterrizaje Amplio", A("pounce", "radius", 0.3)),
        N("attack", "IRON_AXE", "Predator", "Predadora", "Depredadora", S("attack-damage", 0.5)),
        N("cooldowns", "AMETHYST_SHARD", "Patient Hunter", "Caçadora Paciente", "Cazadora Paciente", S("cooldown-reduction", 3)),
        N("necrotic_bite", "SPIDER_EYE", "Necrotic Bite", "Mordida Necrótica", "Mordisco Necrótico"),
    ],
    "silk": [
        N("web_range", "SPYGLASS", "Long Thread", "Fio Longo", "Hilo Largo", A("web_shot", "range", 2)),
        N("web_root", "STRING", "Thick Silk", "Seda Grossa", "Seda Gruesa", A("web_shot", "root", 0.3), max=3),
        N("web_cooldown", "CLOCK", "Quick Spinner", "Fiandeira Rápida", "Hilandera Rápida", A("web_shot", "cooldown", -1)),
        N("field_radius", "COBWEB", "Wide Nest", "Ninho Largo", "Nido Amplio", A("web_field", "radius", 0.5)),
        N("field_duration", "CLOCK", "Lasting Nest", "Ninho Duradouro", "Nido Duradero", A("web_field", "duration", 1)),
        N("field_slow", "SLIME_BLOCK", "Sticky Nest", "Ninho Pegajoso", "Nido Pegajoso", A("web_field", "slow", 0.05)),
        N("field_cooldown", "COMPASS", "Quick Nest", "Ninho Rápido", "Nido Rápido", A("web_field", "cooldown", -1)),
        N("health", "APPLE", "Silk Cocoon", "Casulo de Seda", "Capullo de Seda", S("max-health", 1), max=3),
        N("armor", "IRON_CHESTPLATE", "Chitin", "Quitina", "Quitina", S("armor", 1)),
        N("web_root_2", "LEAD", "Binding Silk", "Seda Atadora", "Seda Atadora", A("web_shot", "root", 0.3), requires=["web_root"]),
        N("health_2", "GOLDEN_APPLE", "Thick Chitin", "Quitina Grossa", "Quitina Gruesa", S("max-health", 1), requires=["health"]),
        N("climb", "LADDER", "Wall Runner", "Corredora de Paredes", "Corredora de Paredes", A("passive", "climb-speed", 0.04)),
        N("cocoon", "WHITE_WOOL", "Cocoon", "Casulo", "Capullo"),
    ],
    "huntress": [
        N("pounce_power", "FEATHER", "Far Leap", "Bote Distante", "Salto Lejano", A("pounce", "power", 0.1), max=3),
        N("pounce_cooldown", "CLOCK", "Quick Leap", "Bote Rápido", "Salto Rápido", A("pounce", "cooldown", -1)),
        N("speed", "LEATHER_BOOTS", "Eight Legs", "Oito Patas", "Ocho Patas", S("movement-speed", 3)),
        N("speed_2", "RABBIT_FOOT", "Skitter", "Corrida Veloz", "Correteo", S("movement-speed", 3), requires=["speed"]),
        N("brood_duration", "CLOCK", "Long Brood", "Ninhada Longa", "Camada Larga", A("brood", "duration", 1)),
        N("brood_spiders", "SPAWNER", "Bigger Brood", "Ninhada Maior", "Camada Mayor", A("brood", "spiders", 1)),
        N("brood_cooldown", "BEACON", "Fertile", "Fértil", "Fértil", A("brood", "cooldown", -10)),
        N("venom_max", "ENDER_EYE", "Quick Toxin", "Toxina Rápida", "Toxina Rápida", A("passive", "paralysis-seconds", 0.2)),
        N("web_cooldown_2", "COMPASS", "Silk Hunter", "Caçadora de Seda", "Cazadora de Seda", A("web_shot", "cooldown", -1), requires=["web_cooldown"]),
        N("bite_damage_3", "IRON_SWORD", "Ambush", "Emboscada", "Emboscada", A("bite", "damage", 0.5)),
        N("health_3", "APPLE", "Hardy", "Resistente", "Resistente", S("max-health", 1)),
        N("cooldowns_2", "AMETHYST_SHARD", "Tireless", "Incansável", "Incansable", S("cooldown-reduction", 3)),
        N("spider_queen", "SPIDER_SPAWN_EGG", "Spider Queen", "Rainha Aranha", "Reina Araña"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Arachno", "summary": "<gray>Climbs, binds, poisons. The spiders call her queen.",
           "abilities": names({"bite": "Bite", "web_shot": "Web Shot", "web_field": "Web Field", "pounce": "Pounce", "brood": "Brood"}),
           "shout": {"brood": "<dark_green><bold>Hatch!", "kill": "<dark_green>Fed."},
           "descriptions": {"necrotic_bite": "You deal 30% more damage to targets carrying Venom.", "cocoon": "Web Shot on a target with 3 or more Venom becomes a 1.5s stun cocoon.",
                            "spider_queen": "Ordinary spiders within 12 blocks attack whoever you hit."}},
    "pt": {"name": "Arachno", "summary": "<gray>Escala, prende, envenena. As aranhas a chamam de rainha.",
           "abilities": names({"bite": "Mordida", "web_shot": "Tiro de Teia", "web_field": "Campo de Teia", "pounce": "Bote", "brood": "Ninhada"}),
           "shout": {"brood": "<dark_green><bold>Eclodam!", "kill": "<dark_green>Alimentada."},
           "descriptions": {"necrotic_bite": "Você causa 30% a mais de dano em alvos com Peçonha.", "cocoon": "O Tiro de Teia num alvo com 3 ou mais de Peçonha vira um casulo que atordoa por 1.5s.",
                            "spider_queen": "Aranhas comuns a até 12 blocos atacam quem você acertar."}},
    "es": {"name": "Arachno", "summary": "<gray>Trepa, atrapa, envenena. Las arañas la llaman reina.",
           "abilities": names({"bite": "Mordisco", "web_shot": "Disparo de Tela", "web_field": "Campo de Tela", "pounce": "Salto", "brood": "Camada"}),
           "shout": {"brood": "<dark_green><bold>¡Eclosionen!", "kill": "<dark_green>Alimentada."},
           "descriptions": {"necrotic_bite": "Causas 30% más de daño a objetivos con Veneno.", "cocoon": "El Disparo de Tela sobre un objetivo con 3 o más de Veneno aturde 1.5s.",
                            "spider_queen": "Las arañas comunes a 12 bloques atacan a quien golpees."}},
}
PARAMS = {
    "en": {"venom-seconds": "Venom lasts (s)", "venom-max": "stacks to paralyse", "paralysis-seconds": "paralysis (s)", "venom-damage": "damage per stack per second", "fang-bonus": "sword damage bonus", "climb-speed": "climb speed",
           "distance": "pounce distance", "pounce": "pounce speed", "venom": "Venom stacks", "necrotic-bonus": "Necrotic damage bonus", "root": "Root (s)", "cocoon-seconds": "Cocoon stun (s)", "slow": "slow",
           "power": "leap power", "lift": "leap height", "spiders": "cave spiders", "queen-range": "Queen range"},
    "pt": {"venom-seconds": "duração da Peçonha (s)", "venom-max": "stacks pra paralisar", "paralysis-seconds": "paralisia (s)", "venom-damage": "dano por stack por segundo", "fang-bonus": "bônus de dano da espada", "climb-speed": "velocidade de escalada",
           "distance": "distância do bote", "pounce": "velocidade do bote", "venom": "stacks de Peçonha", "necrotic-bonus": "bônus de dano Necrótico", "root": "Root (s)", "cocoon-seconds": "stun do Casulo (s)", "slow": "lentidão",
           "power": "força do salto", "lift": "altura do salto", "spiders": "aranhas das cavernas", "queen-range": "alcance da Rainha"},
    "es": {"venom-seconds": "duración del Veneno (s)", "venom-max": "stacks para paralizar", "paralysis-seconds": "parálisis (s)", "venom-damage": "daño por stack por segundo", "fang-bonus": "bonus de daño de espada", "climb-speed": "velocidad de escalada",
           "distance": "distancia del salto", "pounce": "velocidad del salto", "venom": "stacks de Veneno", "necrotic-bonus": "bonus de daño Necrótico", "root": "Inmovilizar (s)", "cocoon-seconds": "aturdimiento del Capullo (s)", "slow": "lentitud",
           "power": "fuerza del salto", "lift": "altura del salto", "spiders": "arañas de cueva", "queen-range": "alcance de la Reina"},
}
