ID = "sporeling"
HEADER = "# Sporeling. Living Mycelium: Regeneration on mycelium, no hostile spawns within 16 blocks, poison-taken multiplier, satchel (bundle) hits add staff-damage and may poison, right-click satchel for a meal. Hunger 15% faster. Cooldowns are seconds."
ABILITIES = """
passive: { staff-damage: 3.0, poison-chance: 0.3, poison-taken: 0.5, hunger: 0.15, parasite: 0.3, meal-cooldown: 60.0, meal-food: 6 }
puffball: { cooldown: 6.0, throw: 1.2, flight-ticks: 40, radius: 3.0, damage: 4.0, slow: 0.3, slow-duration: 1.5, patch: 4.0, patch-damage: 1.0 }
spore_cloud: { cooldown: 16.0, radius: 5.0, nausea: 3.0, poison: 3.0, slow: 0.3 }
mycelium_patch: { cooldown: 22.0, radius: 5.0, duration: 8.0 }
shroom_launch: { cooldown: 14.0, power: 1.4, lift: 1.0, air-time: 4.0, radius: 3.0, slow: 0.35, slow-duration: 2.0, trampoline: 6.0, bounce: 1.3 }
fairy_ring: { cooldown: 100.0, radius: 7.0, windup-ticks: 20, duration: 10.0, caps: 14, root: 1.0, damage: 5.0, heal: 1.0 }
"""
STATS = "[]"
BRANCHES = [
    ("spores", "BROWN_MUSHROOM", {"en": "Spores", "pt": "Esporos", "es": "Esporas"}),
    ("mycelium", "MYCELIUM", {"en": "Mycelium", "pt": "Micélio", "es": "Micelio"}),
    ("mushroom", "RED_MUSHROOM_BLOCK", {"en": "Mushroom", "pt": "Cogumelo", "es": "Hongo"}),
]
NODES = {
    "spores": [
        N("puff_damage", "RED_MUSHROOM", "Fat Puffball", "Bufa Gorda", "Bejín Gordo", A("puffball", "damage", 0.5), max=3),
        N("puff_radius", "BROWN_MUSHROOM", "Wide Pop", "Estouro Largo", "Estallido Amplio", A("puffball", "radius", 0.5)),
        N("puff_patch", "PODZOL", "Lingering Spores", "Esporos Persistentes", "Esporas Persistentes", A("puffball", "patch", 1)),
        N("staff_damage", "BUNDLE", "Heavy Satchel", "Bolsa Pesada", "Bolsa Pesada", A("passive", "staff-damage", 1)),
        N("cloud_radius", "BROWN_WOOL", "Big Cloud", "Nuvem Grande", "Nube Grande", A("spore_cloud", "radius", 1)),
        N("puff_cooldown", "CLOCK", "Quick Toss", "Arremesso Rápido", "Lanzamiento Rápido", A("puffball", "cooldown", -0.5)),
        N("poison_chance", "SPIDER_EYE", "Toxic Satchel", "Bolsa Tóxica", "Bolsa Tóxica", A("passive", "poison-chance", 0.1)),
        N("puff_damage_2", "CRIMSON_FUNGUS", "Nether Spores", "Esporos do Nether", "Esporas del Nether", A("puffball", "damage", 0.5), requires=["puff_damage"]),
        N("patch_damage", "WARPED_FUNGUS", "Biting Patch", "Mancha que Morde", "Mancha que Muerde", A("puffball", "patch-damage", 0.5)),
        N("cloud_nausea", "FERMENTED_SPIDER_EYE", "Dizzy Spores", "Esporos Tontos", "Esporas Mareantes", A("spore_cloud", "nausea", 1)),
        N("cloud_cooldown", "COMPASS", "Constant Bloom", "Florada Constante", "Floración Constante", A("spore_cloud", "cooldown", -1)),
        N("cloud_poison", "POISONOUS_POTATO", "Thick Spores", "Esporos Densos", "Esporas Densas", A("spore_cloud", "poison", 1)),
        N("parasitic_spores", "SCULK_VEIN", "Parasitic Spores", "Esporos Parasitas", "Esporas Parásitas"),
    ],
    "mycelium": [
        N("patch_duration", "MYCELIUM", "Deep Mycelium", "Micélio Profundo", "Micelio Profundo", A("mycelium_patch", "duration", 1), max=3),
        N("patch_radius", "PODZOL", "Spreading Mat", "Tapete que Cresce", "Alfombra que Crece", A("mycelium_patch", "radius", 1)),
        N("patch_cooldown", "CLOCK", "Fast Growth", "Crescimento Rápido", "Crecimiento Rápido", A("mycelium_patch", "cooldown", -1)),
        N("health", "APPLE", "Spongy Body", "Corpo Esponjoso", "Cuerpo Esponjoso", S("max-health", 1)),
        N("armor", "MUSHROOM_STEM", "Stem Skin", "Pele de Talo", "Piel de Tallo", S("armor", 1)),
        N("ring_heal", "GLISTERING_MELON_SLICE", "Fairy Blessing", "Bênção das Fadas", "Bendición de Hadas", A("fairy_ring", "heal", 0.25)),
        N("ring_damage", "RED_MUSHROOM_BLOCK", "Biting Ring", "Anel que Morde", "Anillo que Muerde", A("fairy_ring", "damage", 1)),
        N("patch_duration_2", "MOSS_BLOCK", "Old Mycelium", "Micélio Antigo", "Micelio Antiguo", A("mycelium_patch", "duration", 1), requires=["patch_duration"]),
        N("health_2", "GOLDEN_APPLE", "Fruiting Body", "Corpo de Frutificação", "Cuerpo Fructífero", S("max-health", 1)),
        N("ring_radius", "BROWN_MUSHROOM_BLOCK", "Wide Ring", "Anel Largo", "Anillo Amplio", A("fairy_ring", "radius", 1)),
        N("ring_root", "MANGROVE_ROOTS", "Grasping Ring", "Anel que Agarra", "Anillo que Agarra", A("fairy_ring", "root", 0.5)),
        N("poison_resist", "MILK_BUCKET", "Immune", "Imune", "Inmune", A("passive", "poison-taken", -0.15)),
        N("mycelial_network", "SCULK", "Mycelial Network", "Rede Micelial", "Red Micelial"),
    ],
    "mushroom": [
        N("launch_power", "RED_MUSHROOM", "Strong Spring", "Mola Forte", "Muelle Fuerte", A("shroom_launch", "power", 0.15), max=3),
        N("launch_lift", "FEATHER", "High Jump", "Pulo Alto", "Salto Alto", A("shroom_launch", "lift", 0.1)),
        N("launch_cooldown", "CLOCK", "Quick Spring", "Mola Rápida", "Muelle Rápido", A("shroom_launch", "cooldown", -1)),
        N("speed", "LEATHER_BOOTS", "Light Spores", "Esporos Leves", "Esporas Ligeras", S("movement-speed", 3)),
        N("landing_slow", "COBWEB", "Heavy Landing", "Pouso Pesado", "Aterrizaje Pesado", A("shroom_launch", "slow-duration", 0.5)),
        N("landing_radius", "BROWN_MUSHROOM", "Wide Landing", "Pouso Largo", "Aterrizaje Amplio", A("shroom_launch", "radius", 1)),
        N("cooldowns", "AMETHYST_SHARD", "Seasons", "Estações", "Estaciones", S("cooldown-reduction", 3)),
        N("launch_power_2", "SLIME_BALL", "Bouncy Caps", "Chapéus Saltitantes", "Sombreros Saltarines", A("shroom_launch", "power", 0.15), requires=["launch_power"]),
        N("meal_cooldown", "MUSHROOM_STEW", "Full Satchel", "Bolsa Cheia", "Bolsa Llena", A("passive", "meal-cooldown", -15)),
        N("bounce", "SLIME_BLOCK", "Springy Cap", "Chapéu Elástico", "Sombrero Elástico", A("shroom_launch", "bounce", 0.2)),
        N("ring_cooldown", "RECOVERY_COMPASS", "Fairy Return", "Volta das Fadas", "Regreso de Hadas", A("fairy_ring", "cooldown", -10)),
        N("hunger", "BREAD", "Slow Digestion", "Digestão Lenta", "Digestión Lenta", A("passive", "hunger", -0.1)),
        N("giant_mushroom", "MUSHROOM_STEM", "Giant Mushroom", "Cogumelo Gigante", "Hongo Gigante"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Sporeling", "summary": "<gray>A walking mushroom colony. Spores, mycelium and fairy rings.",
           "abilities": names({"puffball": "Puffball", "spore_cloud": "Spore Cloud", "mycelium_patch": "Mycelium Patch", "shroom_launch": "Shroom Launch", "fairy_ring": "Fairy Ring"}),
           "shout": {"fairy_ring": "<red><bold>Step inside the ring...", "kill": "<red>Compost."},
           "descriptions": {"parasitic_spores": "You heal 30% of the damage your spores deal.", "mycelial_network": "Mycelium Patch moves with you.",
                            "giant_mushroom": "Shroom Launch leaves a bouncy mushroom for 6s that launches allies."}},
    "pt": {"name": "Sporeling", "summary": "<gray>Uma colônia de cogumelos que anda. Esporos, micélio e anéis de fadas.",
           "abilities": names({"puffball": "Bufa-de-Lobo", "spore_cloud": "Nuvem de Esporos", "mycelium_patch": "Tapete de Micélio", "shroom_launch": "Salto de Cogumelo", "fairy_ring": "Anel de Fadas"}),
           "shout": {"fairy_ring": "<red><bold>Entra no anel...", "kill": "<red>Virou adubo."},
           "descriptions": {"parasitic_spores": "Você cura 30% do dano que seus esporos causam.", "mycelial_network": "O Tapete de Micélio anda com você.",
                            "giant_mushroom": "O Salto de Cogumelo deixa um cogumelo-trampolim por 6s que lança aliados."}},
    "es": {"name": "Sporeling", "summary": "<gray>Una colonia de hongos que camina. Esporas, micelio y anillos de hadas.",
           "abilities": names({"puffball": "Bejín", "spore_cloud": "Nube de Esporas", "mycelium_patch": "Alfombra de Micelio", "shroom_launch": "Salto de Hongo", "fairy_ring": "Anillo de Hadas"}),
           "shout": {"fairy_ring": "<red><bold>Entra en el anillo...", "kill": "<red>Abono."},
           "descriptions": {"parasitic_spores": "Te curas un 30% del daño que causan tus esporas.", "mycelial_network": "La Alfombra de Micelio se mueve contigo.",
                            "giant_mushroom": "El Salto de Hongo deja un hongo-trampolín por 6s que lanza a los aliados."}},
}
PARAMS = {
    "en": {"poison-chance": "poison chance", "poison-taken": "poison taken", "hunger": "extra hunger", "parasite": "spore lifesteal", "meal-cooldown": "meal cooldown (s)",
           "meal-food": "meal food", "throw": "throw strength", "flight-ticks": "flight (ticks)", "patch": "spore patch (s)", "patch-damage": "patch damage", "nausea": "nausea (s)",
           "air-time": "air time (s)", "trampoline": "trampoline (s)", "bounce": "bounce", "caps": "mushrooms", "root": "stuck (s)"},
    "pt": {"poison-chance": "chance de veneno", "poison-taken": "veneno recebido", "hunger": "fome extra", "parasite": "roubo de vida dos esporos", "meal-cooldown": "recarga da refeição (s)",
           "meal-food": "comida da refeição", "throw": "força do arremesso", "flight-ticks": "voo (ticks)", "patch": "mancha de esporos (s)", "patch-damage": "dano da mancha", "nausea": "náusea (s)",
           "air-time": "tempo no ar (s)", "trampoline": "trampolim (s)", "bounce": "impulso", "caps": "cogumelos", "root": "preso (s)"},
    "es": {"poison-chance": "probabilidad de veneno", "poison-taken": "veneno recibido", "hunger": "hambre extra", "parasite": "robo de vida de esporas", "meal-cooldown": "recarga de comida (s)",
           "meal-food": "comida", "throw": "fuerza de lanzamiento", "flight-ticks": "vuelo (ticks)", "patch": "mancha de esporas (s)", "patch-damage": "daño de la mancha", "nausea": "náusea (s)",
           "air-time": "tiempo en el aire (s)", "trampoline": "trampolín (s)", "bounce": "impulso", "caps": "hongos", "root": "atrapado (s)"},
}
