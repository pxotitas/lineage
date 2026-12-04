ID = "stone_mask"
HEADER = "# Stone Mask vampire. Burns in direct sunlight unless the head is covered; regenerates and sees at night. A predator. Servants give no XP."
ABILITIES = """
passive: { hunt: 1.0, night-regen-level: 0 }
blood_drain: { cooldown: 4.0, reach: 3.0, damage: 4.0, lifesteal: 0.6 }
freeze_touch: { cooldown: 10.0, reach: 3.0, damage: 3.0, duration: 2.5, slow: 0.7 }
stingy_eyes: { cooldown: 12.0, range: 16, damage: 7.0, pierce: 2 }
wall_climb: { cooldown: 16.0, duration: 8, speed: 0.25 }
zombify: { cooldown: 90.0, count: 3, lifetime: 30 }
"""
STATS = "[{ stat: max-health, add: 2 }, { stat: attack-damage, add: 0.5 }]"
BRANCHES = [
    ("blood", "REDSTONE", {"en": "Blood", "pt": "Sangue", "es": "Sangre"}),
    ("night", "BLACK_DYE", {"en": "Night", "pt": "Noite", "es": "Noche"}),
    ("servants", "ZOMBIE_HEAD", {"en": "Servants", "pt": "Servos", "es": "Siervos"}),
]
NODES = {
    "blood": [
        N("drain_damage", "REDSTONE", "Thirst", "Sede", "Sed", A("blood_drain", "damage", 0.6), max=3),
        N("lifesteal", "GHAST_TEAR", "Deep Drink", "Gole Fundo", "Trago Profundo", A("blood_drain", "lifesteal", 0.1)),
        N("drain_cooldown", "CLOCK", "Hungry", "Faminto", "Hambriento", A("blood_drain", "cooldown", -0.5)),
        N("freeze_duration", "PACKED_ICE", "Deep Freeze", "Congelamento Profundo", "Congelación Profunda", A("freeze_touch", "duration", 0.5)),
        N("freeze_slow", "BLUE_ICE", "Frozen Solid", "Congelado", "Congelado", A("freeze_touch", "slow", 0.1)),
        N("freeze_cooldown", "SNOWBALL", "Cold Hands", "Mãos Frias", "Manos Frías", A("freeze_touch", "cooldown", -1.5)),
        N("freeze_damage", "ICE", "Frostbite", "Queimadura de Gelo", "Congelamiento", A("freeze_touch", "damage", 1)),
        N("drain_damage_2", "REDSTONE_BLOCK", "Feast", "Banquete", "Festín", A("blood_drain", "damage", 0.6), requires=["drain_damage"]),
        N("eyes_damage", "ENDER_EYE", "Pressurised Eyes", "Olhos Pressurizados", "Ojos Presurizados", A("stingy_eyes", "damage", 1.2)),
        N("eyes_range", "SPYGLASS", "Far Sight", "Visão Longa", "Vista Lejana", A("stingy_eyes", "range", 4)),
        N("eyes_cooldown", "CLOCK", "Blink Again", "Piscar de Novo", "Parpadear Otra Vez", A("stingy_eyes", "cooldown", -2)),
        N("eyes_pierce", "ARROW", "Through Everything", "Através de Tudo", "A Través de Todo", A("stingy_eyes", "pierce", 1)),
        N("space_ripper", "NETHER_STAR", "Space Ripper", "Space Ripper", "Space Ripper", A("stingy_eyes", "damage", 3), A("stingy_eyes", "pierce", 2)),
    ],
    "night": [
        N("night_regen", "BLACK_DYE", "Night Lord", "Senhor da Noite", "Señor de la Noche", A("passive", "night-regen-level", 1), max=1, cost=3),
        N("health", "APPLE", "Undead Body", "Corpo Morto-vivo", "Cuerpo No Muerto", S("max-health", 1)),
        N("climb_duration", "VINE", "Wall Walker", "Andarilho de Paredes", "Caminante de Muros", A("wall_climb", "duration", 2)),
        N("climb_speed", "LADDER", "Spider Climb", "Escalada de Aranha", "Escalada de Araña", A("wall_climb", "speed", 0.05)),
        N("climb_cooldown", "COMPASS", "Always Above", "Sempre Acima", "Siempre Arriba", A("wall_climb", "cooldown", -3)),
        N("armor", "IRON_CHESTPLATE", "Stone Skin", "Pele de Pedra", "Piel de Piedra", S("armor", 1)),
        N("speed", "FEATHER", "Night Prowler", "Espreitador Noturno", "Acechador Nocturno", S("movement-speed", 3)),
        N("health_2", "GOLDEN_APPLE", "Immortal", "Imortal", "Inmortal", S("max-health", 1), requires=["health"]),
        N("tenacity", "OBSIDIAN", "Unfeeling", "Insensível", "Insensible", S("tenacity", 0.1)),
        N("knockback", "ANVIL", "Unmoving", "Imóvel", "Inmóvil", S("knockback-resistance", 0.1)),
        N("attack_speed", "GOLDEN_AXE", "Quick Claws", "Garras Rápidas", "Garras Rápidas", S("attack-speed", 0.1)),
        N("hunt", "CROSSBOW", "Predator", "Predador", "Depredador", A("passive", "hunt", 0.25)),
        N("ultimate_being", "SUNFLOWER", "Ultimate Being", "Ser Supremo", "Ser Supremo"),
    ],
    "servants": [
        N("servant_count", "ZOMBIE_HEAD", "More Servants", "Mais Servos", "Más Siervos", A("zombify", "count", 1), max=2, cost=2),
        N("servant_lifetime", "CLOCK", "Lasting Blood", "Sangue Duradouro", "Sangre Duradera", A("zombify", "lifetime", 10)),
        N("servant_cooldown", "RECOVERY_COMPASS", "Raise Again", "Erguer de Novo", "Alzar Otra Vez", A("zombify", "cooldown", -10)),
        N("attack_damage", "NETHERITE_SCRAP", "Vampire Strength", "Força Vampírica", "Fuerza Vampírica", S("attack-damage", 0.5)),
        N("armor_2", "CHAINMAIL_CHESTPLATE", "Cold Flesh", "Carne Fria", "Carne Fría", S("armor", 1)),
        N("cooldowns", "AMETHYST_SHARD", "Centuries Old", "Séculos de Idade", "Siglos de Edad", S("cooldown-reduction", 3)),
        N("speed_2", "LEATHER_BOOTS", "Shadow Step", "Passo Sombrio", "Paso Sombrío", S("movement-speed", 3)),
        N("servant_lifetime_2", "ROTTEN_FLESH", "Bound by Blood", "Presos pelo Sangue", "Atados por la Sangre", A("zombify", "lifetime", 10), requires=["servant_lifetime"]),
        N("tenacity_2", "CRYING_OBSIDIAN", "Pride of the Night", "Orgulho da Noite", "Orgullo de la Noche", S("tenacity", 0.1)),
        N("knockback_2", "IRON_BLOCK", "Heavy Body", "Corpo Pesado", "Cuerpo Pesado", S("knockback-resistance", 0.1)),
        N("health_3", "ENCHANTED_GOLDEN_APPLE", "Stolen Life", "Vida Roubada", "Vida Robada", S("max-health", 1)),
        N("attack_damage_2", "IRON_SWORD", "Iron Grip", "Pegada de Ferro", "Agarre de Hierro", S("attack-damage", 0.5), requires=["attack_damage"]),
        N("undead_army", "WITHER_SKELETON_SKULL", "Undead Army", "Exército Morto-vivo", "Ejército No Muerto", A("zombify", "count", 3), A("zombify", "lifetime", 20)),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
AB = {"en": {"blood_drain": "Blood Drain", "freeze_touch": "Vaporising Freeze", "stingy_eyes": "Space Ripper Stingy Eyes", "wall_climb": "Wall Climb", "zombify": "Servants"},
      "pt": {"blood_drain": "Drenar Sangue", "freeze_touch": "Congelamento Vaporizante", "stingy_eyes": "Space Ripper Stingy Eyes", "wall_climb": "Escalar Paredes", "zombify": "Servos"},
      "es": {"blood_drain": "Drenar Sangre", "freeze_touch": "Congelación Vaporizante", "stingy_eyes": "Space Ripper Stingy Eyes", "wall_climb": "Trepar Muros", "zombify": "Siervos"}}
LANG = {
    "en": {"name": "Stone Mask", "summary": "<gray>A vampire: drains blood, freezes flesh, raises servants. The sun burns an uncovered head.", "abilities": names(AB["en"]),
           "shout": {"eyes": "<aqua><bold>Space Ripper Stingy Eyes!", "servants": "<dark_green>Rise, my servants.", "kill": "<dark_red>I reject my humanity!"},
           "descriptions": {"night_regen": "Night regeneration is one level stronger.", "ultimate_being": "The sun no longer burns you, mask or not.",
                            "servant_count": "Servants raises one more zombie.", "space_ripper": "Stingy Eyes hits much harder and goes through more targets.",
                            "undead_army": "Servants raises three more zombies that last longer."}},
    "pt": {"name": "Máscara de Pedra", "summary": "<gray>Um vampiro: drena sangue, congela carne, ergue servos. O sol queima a cabeça descoberta.", "abilities": names(AB["pt"]),
           "shout": {"eyes": "<aqua><bold>Space Ripper Stingy Eyes!", "servants": "<dark_green>Levantem, meus servos.", "kill": "<dark_red>Eu rejeito minha humanidade!"},
           "descriptions": {"night_regen": "A regeneração noturna fica um nível mais forte.", "ultimate_being": "O sol não te queima mais, com ou sem máscara.",
                            "servant_count": "Servos ergue um zumbi a mais.", "space_ripper": "Os Stingy Eyes batem bem mais forte e atravessam mais alvos.",
                            "undead_army": "Servos ergue três zumbis a mais, que duram mais."}},
    "es": {"name": "Máscara de Piedra", "summary": "<gray>Un vampiro: drena sangre, congela la carne, alza siervos. El sol quema la cabeza descubierta.", "abilities": names(AB["es"]),
           "shout": {"eyes": "<aqua><bold>¡Space Ripper Stingy Eyes!", "servants": "<dark_green>Alzaos, mis siervos.", "kill": "<dark_red>¡Rechazo mi humanidad!"},
           "descriptions": {"night_regen": "La regeneración nocturna es un nivel más fuerte.", "ultimate_being": "El sol ya no te quema, con máscara o sin ella.",
                            "servant_count": "Siervos alza un zombi más.", "space_ripper": "Los Stingy Eyes golpean mucho más fuerte y atraviesan más objetivos.",
                            "undead_army": "Siervos alza tres zombis más, que duran más."}},
}
PARAMS = {
    "en": {"lifesteal": "lifesteal"}, "pt": {"lifesteal": "roubo de vida"}, "es": {"lifesteal": "robo de vida"},
}
