ID = "apiarist"
HEADER = "# Apiarist. Hive Keeper: bees never attack her, honey bottles heal honey-heal, Regeneration in meadows, honeycomb in hand adds staff-damage. Fire burns 25% more. Cooldowns are seconds."
ABILITIES = """
passive: { staff-damage: 3.0, honey-heal: 6.0, fire-weakness: 0.25, leash: 12.0 }
stinger: { cooldown: 5.0, shots: 3, gap-ticks: 3, speed: 2.2, range-ticks: 14, damage: 2.5, stacks: 3, poison: 3.0 }
swarm: { cooldown: 15.0, bees: 3, duration: 12.0, sting: 2.0 }
royal_jelly: { cooldown: 20.0, radius: 5.0, regen: 6.0, sticky: 3.0, slow: 0.35, cure: 4.0 }
hive_mind: { cooldown: 12.0, range: 24.0, duration: 10.0, bonus: 0.2 }
furious_hive: { cooldown: 90.0, range: 16.0, duration: 10.0, bees: 8, radius: 5.0 }
"""
STATS = "[]"
BRANCHES = [
    ("sting", "POINTED_DRIPSTONE", {"en": "Stinger", "pt": "Ferrão", "es": "Aguijón"}),
    ("swarm", "BEE_NEST", {"en": "Swarm", "pt": "Enxame", "es": "Enjambre"}),
    ("honey", "HONEY_BOTTLE", {"en": "Honey", "pt": "Mel", "es": "Miel"}),
]
NODES = {
    "sting": [
        N("stinger_damage", "POINTED_DRIPSTONE", "Sharp Stingers", "Ferrões Afiados", "Aguijones Afilados", A("stinger", "damage", 0.4), max=3),
        N("stinger_speed", "FEATHER", "Fast Stingers", "Ferrões Rápidos", "Aguijones Rápidos", A("stinger", "speed", 0.4)),
        N("stinger_poison", "SPIDER_EYE", "Venom Sac", "Bolsa de Veneno", "Saco de Veneno", A("stinger", "poison", 1.0)),
        N("staff_damage", "HONEYCOMB", "Hard Comb", "Favo Duro", "Panal Duro", A("passive", "staff-damage", 1)),
        N("stinger_range", "SPYGLASS", "Long Flight", "Voo Longo", "Vuelo Largo", A("stinger", "range-ticks", 4)),
        N("stinger_cooldown", "CLOCK", "Quick Sting", "Ferroada Rápida", "Picadura Rápida", A("stinger", "cooldown", -0.5)),
        N("stinger_shots", "ARROW", "Fourth Stinger", "Quarto Ferrão", "Cuarto Aguijón", A("stinger", "shots", 1)),
        N("stinger_damage_2", "FERMENTED_SPIDER_EYE", "Barbed Stingers", "Ferrões Farpados", "Aguijones Dentados", A("stinger", "damage", 0.4), requires=["stinger_damage"]),
        N("stinger_stacks", "GLASS_BOTTLE", "Quick Venom", "Veneno Rápido", "Veneno Rápido", A("stinger", "stacks", -1)),
        N("mark_bonus", "TARGET", "Pheromones", "Feromônios", "Feromonas", A("hive_mind", "bonus", 0.05)),
        N("mark_range", "ENDER_EYE", "Scent Trail", "Rastro de Cheiro", "Rastro de Olor", A("hive_mind", "range", 6)),
        N("stinger_gap", "SUGAR", "Rapid Burst", "Rajada Rápida", "Ráfaga Rápida", A("stinger", "gap-ticks", -1)),
        N("eternal_swarm", "BEEHIVE", "Eternal Swarm", "Enxame Eterno", "Enjambre Eterno"),
    ],
    "swarm": [
        N("swarm_sting", "BEE_SPAWN_EGG", "Angry Bees", "Abelhas Bravas", "Abejas Furiosas", A("swarm", "sting", 0.4), max=3),
        N("swarm_size", "BEE_NEST", "Bigger Swarm", "Enxame Maior", "Enjambre Mayor", A("swarm", "bees", 1)),
        N("swarm_duration", "CLOCK", "Long Flight", "Voo Demorado", "Vuelo Largo", A("swarm", "duration", 2)),
        N("health", "APPLE", "Worker's Body", "Corpo de Operária", "Cuerpo de Obrera", S("max-health", 1)),
        N("swarm_cooldown", "COMPASS", "Busy Hive", "Colmeia Ativa", "Colmena Activa", A("swarm", "cooldown", -1)),
        N("leash", "LEAD", "Wide Patrol", "Patrulha Larga", "Patrulla Amplia", A("passive", "leash", 4)),
        N("hive_bees", "HONEYCOMB_BLOCK", "Crowded Hive", "Colmeia Lotada", "Colmena Llena", A("furious_hive", "bees", 2)),
        N("swarm_sting_2", "BLAZE_POWDER", "Killer Bees", "Abelhas Assassinas", "Abejas Asesinas", A("swarm", "sting", 0.4), requires=["swarm_sting"]),
        N("hive_duration", "BEEHIVE", "Lasting Hive", "Colmeia Duradoura", "Colmena Duradera", A("furious_hive", "duration", 2)),
        N("hive_radius", "SUNFLOWER", "Warm Hive", "Colmeia Quente", "Colmena Cálida", A("furious_hive", "radius", 1)),
        N("hive_cooldown", "RECOVERY_COMPASS", "New Queen", "Nova Rainha", "Nueva Reina", A("furious_hive", "cooldown", -10)),
        N("hive_range", "SPYGLASS", "Thrown Hive", "Colmeia Arremessada", "Colmena Lanzada", A("furious_hive", "range", 4)),
        N("queen", "GOLDEN_HELMET", "Queen", "Rainha", "Reina"),
    ],
    "honey": [
        N("jelly_regen", "HONEY_BOTTLE", "Rich Jelly", "Geleia Rica", "Jalea Rica", A("royal_jelly", "regen", 1), max=3),
        N("jelly_radius", "HONEY_BLOCK", "Wide Splash", "Respingo Largo", "Salpicadura Amplia", A("royal_jelly", "radius", 1)),
        N("jelly_sticky", "SLIME_BALL", "Sticky Honey", "Mel Grudento", "Miel Pegajosa", A("royal_jelly", "sticky", 0.5)),
        N("honey_heal", "HONEY_BOTTLE", "Sweet Tooth", "Formiga", "Golosa", A("passive", "honey-heal", 2)),
        N("jelly_cooldown", "CLOCK", "Fresh Jelly", "Geleia Fresca", "Jalea Fresca", A("royal_jelly", "cooldown", -1)),
        N("mark_duration", "GLOWSTONE_DUST", "Lasting Scent", "Cheiro Duradouro", "Olor Duradero", A("hive_mind", "duration", 2)),
        N("health_2", "GOLDEN_APPLE", "Royal Body", "Corpo Real", "Cuerpo Real", S("max-health", 1)),
        N("jelly_regen_2", "GOLDEN_CARROT", "Queen's Jelly", "Geleia da Rainha", "Jalea de la Reina", A("royal_jelly", "regen", 1), requires=["jelly_regen"]),
        N("mark_cooldown", "COMPASS", "Quick Mark", "Marca Rápida", "Marca Rápida", A("hive_mind", "cooldown", -1)),
        N("fire_resist", "MAGMA_CREAM", "Smoked Hive", "Colmeia Defumada", "Colmena Ahumada", A("passive", "fire-weakness", -0.1)),
        N("jelly_slow", "COBWEB", "Thick Honey", "Mel Grosso", "Miel Espesa", A("royal_jelly", "slow", 0.1)),
        N("speed", "LEATHER_BOOTS", "Flower Paths", "Trilhas de Flores", "Senderos de Flores", S("movement-speed", 3)),
        N("sweet_cure", "GLISTERING_MELON_SLICE", "Sweet Cure", "Doce Cura", "Dulce Cura"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Apiarist", "summary": "<gray>Hive keeper. Stingers, bee swarms and royal jelly.",
           "abilities": names({"stinger": "Stinger", "swarm": "Swarm", "royal_jelly": "Royal Jelly", "hive_mind": "Hive Mind", "furious_hive": "Furious Hive"}),
           "shout": {"furious_hive": "<gold><bold>The hive is angry!", "kill": "<gold>Buzz off."},
           "descriptions": {"eternal_swarm": "Swarm bees don't leave while your marked target is alive.", "sweet_cure": "Royal Jelly also heals 4 health at once.",
                            "queen": "The Furious Hive follows you instead of staying put."}},
    "pt": {"name": "Apiarist", "summary": "<gray>Guardiã da colmeia. Ferrões, enxames e geleia real.",
           "abilities": names({"stinger": "Ferroada", "swarm": "Enxame", "royal_jelly": "Geleia Real", "hive_mind": "Mente da Colmeia", "furious_hive": "Colmeia Furiosa"}),
           "shout": {"furious_hive": "<gold><bold>A colmeia está furiosa!", "kill": "<gold>Bzz, tchau."},
           "descriptions": {"eternal_swarm": "As abelhas do Enxame não somem enquanto o alvo marcado estiver vivo.", "sweet_cure": "A Geleia Real também cura 4 de vida na hora.",
                            "queen": "A Colmeia Furiosa acompanha você em vez de ficar parada."}},
    "es": {"name": "Apiarist", "summary": "<gray>Guardiana de la colmena. Aguijones, enjambres y jalea real.",
           "abilities": names({"stinger": "Picadura", "swarm": "Enjambre", "royal_jelly": "Jalea Real", "hive_mind": "Mente de Colmena", "furious_hive": "Colmena Furiosa"}),
           "shout": {"furious_hive": "<gold><bold>¡La colmena está furiosa!", "kill": "<gold>Bzz, adiós."},
           "descriptions": {"eternal_swarm": "Las abejas del Enjambre no se van mientras tu objetivo marcado siga vivo.", "sweet_cure": "La Jalea Real también cura 4 de vida al instante.",
                            "queen": "La Colmena Furiosa te sigue en vez de quedarse quieta."}},
}
PARAMS = {
    "en": {"honey-heal": "honey heal", "fire-weakness": "fire weakness", "leash": "bee range", "shots": "stingers", "gap-ticks": "gap (ticks)", "range-ticks": "flight (ticks)",
           "stacks": "stacks to poison", "poison": "poison (s)", "bees": "bees", "sting": "bee damage", "regen": "regeneration (s)", "sticky": "stuck (s)", "cure": "instant heal", "bonus": "damage bonus"},
    "pt": {"honey-heal": "cura do mel", "fire-weakness": "fraqueza ao fogo", "leash": "alcance das abelhas", "shots": "ferrões", "gap-ticks": "intervalo (ticks)", "range-ticks": "voo (ticks)",
           "stacks": "acúmulos pro veneno", "poison": "veneno (s)", "bees": "abelhas", "sting": "dano das abelhas", "regen": "regeneração (s)", "sticky": "grudado (s)", "cure": "cura na hora", "bonus": "bônus de dano"},
    "es": {"honey-heal": "curación de miel", "fire-weakness": "debilidad al fuego", "leash": "alcance de abejas", "shots": "aguijones", "gap-ticks": "intervalo (ticks)", "range-ticks": "vuelo (ticks)",
           "stacks": "acumulaciones para veneno", "poison": "veneno (s)", "bees": "abejas", "sting": "daño de abejas", "regen": "regeneración (s)", "sticky": "pegado (s)", "cure": "curación instantánea", "bonus": "bonus de daño"},
}
