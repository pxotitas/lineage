ID = "the_hand"
HEADER = "# The Hand (Okuyasu Nijimura). Erasing needs an empty hand or a weapon. Block erasing is off on purpose (no mining or grief tool)."
ABILITIES = """
passive: { armor-pierce: 0.3, unstable: 1.0, resolve-cooldown: 120 }
erase: { cooldown: 5.0, range: 3.5, damage: 6.0 }
erase_pull: { cooldown: 10.0, range: 12, windup-ticks: 6, damage: 2.0 }
space_skip: { cooldown: 8.0, range: 8 }
erase_projectiles: { cooldown: 14.0, duration: 1.0, radius: 4 }
za_hando: { cooldown: 90.0, range: 15, windup-ticks: 16, damage: 14.0 }
"""
STATS = "[{ stat: max-health, add: 3 }]"
BRANCHES = [
    ("right_hand", "BLUE_DYE", {"en": "Right Hand", "pt": "Mão Direita", "es": "Mano Derecha"}),
    ("space", "ENDER_PEARL", {"en": "Space", "pt": "Espaço", "es": "Espacio"}),
    ("okuyasu", "APPLE", {"en": "Okuyasu", "pt": "Okuyasu", "es": "Okuyasu"}),
]
NODES = {
    "right_hand": [
        N("erase_damage", "BLUE_DYE", "Deeper Swipe", "Raspada Funda", "Barrido Profundo", A("erase", "damage", 0.8), max=3),
        N("armor_pierce", "NETHERITE_SCRAP", "Erased Armour", "Armadura Apagada", "Armadura Borrada", A("passive", "armor-pierce", 0.05)),
        N("erase_range", "STICK", "Long Arm", "Braço Longo", "Brazo Largo", A("erase", "range", 0.5)),
        N("erase_cooldown", "CLOCK", "Swipe Again", "Raspar de Novo", "Barrer Otra Vez", A("erase", "cooldown", -0.6)),
        N("unstable", "COBWEB", "Spatial Instability", "Instabilidade Espacial", "Inestabilidad Espacial", A("passive", "unstable", 0.5)),
        N("attack_damage", "IRON_SWORD", "Delinquent Fists", "Punhos de Delinquente", "Puños de Delincuente", S("attack-damage", 0.5)),
        N("za_damage", "SCULK_CATALYST", "ZA HANDO", "ZA HANDO", "ZA HANDO", A("za_hando", "damage", 2)),
        N("erase_damage_2", "LAPIS_BLOCK", "Nothing Left", "Não Sobra Nada", "No Queda Nada", A("erase", "damage", 0.8), requires=["erase_damage"]),
        N("armor_pierce_2", "NETHERITE_INGOT", "Through Everything", "Através de Tudo", "A Través de Todo", A("passive", "armor-pierce", 0.05), requires=["armor_pierce"]),
        N("za_cooldown", "COMPASS", "Again, ZA HANDO", "De Novo, ZA HANDO", "Otra Vez, ZA HANDO", A("za_hando", "cooldown", -10)),
        N("attack_speed", "GOLDEN_AXE", "Swing Wildly", "Golpes Selvagens", "Golpes Salvajes", S("attack-speed", 0.1)),
        N("za_windup", "CLOCK", "Fast Hand", "Mão Rápida", "Mano Rápida", A("za_hando", "windup-ticks", -3)),
        N("gaoon", "ENDER_EYE", "GAOON", "GAOON", "GAOON"),
    ],
    "space": [
        N("pull_range", "ENDER_PEARL", "Long Gap", "Vão Longo", "Hueco Largo", A("erase_pull", "range", 2), max=3),
        N("pull_cooldown", "CLOCK", "Come Here", "Vem Cá", "Ven Aquí", A("erase_pull", "cooldown", -1.5)),
        N("skip_range", "CHORUS_FRUIT", "Long Skip", "Pulo Longo", "Salto Largo", A("space_skip", "range", 2)),
        N("skip_cooldown", "COMPASS", "Skip Again", "Pular de Novo", "Saltar Otra Vez", A("space_skip", "cooldown", -1.5)),
        N("pull_windup", "TRIPWIRE_HOOK", "Snap", "Estalo", "Chasquido", A("erase_pull", "windup-ticks", -2)),
        N("pull_damage", "IRON_INGOT", "Rough Landing", "Chegada Bruta", "Llegada Bruta", A("erase_pull", "damage", 1)),
        N("za_range", "SPYGLASS", "Endless Line", "Linha sem Fim", "Línea sin Fin", A("za_hando", "range", 3)),
        N("projectiles_duration", "SHIELD", "Long Guard", "Guarda Longa", "Guardia Larga", A("erase_projectiles", "duration", 0.5)),
        N("projectiles_radius", "BLUE_STAINED_GLASS", "Wide Guard", "Guarda Larga", "Guardia Ancha", A("erase_projectiles", "radius", 1)),
        N("projectiles_cooldown", "CLOCK", "Ready Hand", "Mão Pronta", "Mano Lista", A("erase_projectiles", "cooldown", -2)),
        N("speed", "LEATHER_BOOTS", "Shortcut", "Atalho", "Atajo", S("movement-speed", 3)),
        N("cooldowns", "AMETHYST_SHARD", "Gap Closer", "Encurta Distância", "Acorta Distancias", S("cooldown-reduction", 3)),
        N("not_smart", "PAPER", "I'm Not Smart", "Não Sou Esperto", "No Soy Listo"),
    ],
    "okuyasu": [
        N("health", "APPLE", "Big Guy", "Grandão", "Grandote", S("max-health", 1), max=3),
        N("armor", "IRON_CHESTPLATE", "School Uniform", "Uniforme da Escola", "Uniforme Escolar", S("armor", 1)),
        N("knockback", "ANVIL", "Immovable", "Imóvel", "Inamovible", S("knockback-resistance", 0.1)),
        N("tenacity", "OBSIDIAN", "Thick Skull", "Cabeça Dura", "Cabeza Dura", S("tenacity", 0.1)),
        N("resolve_cooldown", "CLOCK", "Get Back Up", "Levantar de Novo", "Levantarse Otra Vez", A("passive", "resolve-cooldown", -20)),
        N("health_2", "GOLDEN_APPLE", "Loyal Friend", "Amigo Leal", "Amigo Leal", S("max-health", 1), requires=["health"]),
        N("armor_2", "CHAINMAIL_CHESTPLATE", "Brawler", "Brigão", "Peleador", S("armor", 1), requires=["armor"]),
        N("heavy_hands", "NETHERITE_SCRAP", "Heavy Hands", "Mãos Pesadas", "Manos Pesadas", S("attack-damage", 0.5)),
        N("running_late", "LEATHER_BOOTS", "Running Late", "Atrasado", "Llegando Tarde", S("movement-speed", 3)),
        N("dont_overthink", "AMETHYST_SHARD", "Don't Overthink", "Não Pense Demais", "No Lo Pienses", S("cooldown-reduction", 3)),
        N("knockback_2", "IRON_BLOCK", "Wall of a Man", "Muro de Homem", "Muro de Hombre", S("knockback-resistance", 0.1), requires=["knockback"]),
        N("tenacity_2", "CRYING_OBSIDIAN", "Brother's Will", "Vontade do Irmão", "Voluntad del Hermano", S("tenacity", 0.1), requires=["tenacity"]),
        N("resolve", "TOTEM_OF_UNDYING", "Okuyasu's Resolve", "Determinação do Okuyasu", "Determinación de Okuyasu"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "The Hand (Okuyasu)", "summary": "<gray>A right hand that erases space: pull enemies in, skip ahead, ZA HANDO.",
           "abilities": names({"erase": "Erase", "erase_pull": "Erase Pull", "space_skip": "Space Skip", "erase_projectiles": "Erase Projectiles", "za_hando": "ZA HANDO"}),
           "shout": {"za-hando": "<blue><bold>ZA HANDO!", "resolve": "<blue><bold>I'm not done yet!", "kill": "<blue>Erased. Gone. Don't ask me where."},
           "hand-busy": "<red>The Hand needs your right hand free or holding a weapon.", "no-room": "<red>No room ahead to skip into.",
           "descriptions": {"gaoon": "Erase Pull drags everyone on the line, not just the first.", "not_smart": "Every cooldown is randomly either halved or full.",
                            "resolve": "Once in a while, a lethal hit leaves you on half a heart instead."}},
    "pt": {"name": "The Hand (Okuyasu)", "summary": "<gray>Uma mão direita que apaga o espaço: puxa inimigos, pula pra frente, ZA HANDO.",
           "abilities": names({"erase": "Apagar", "erase_pull": "Puxar", "space_skip": "Pular Espaço", "erase_projectiles": "Apagar Projéteis", "za_hando": "ZA HANDO"}),
           "shout": {"za-hando": "<blue><bold>ZA HANDO!", "resolve": "<blue><bold>Ainda não acabei!", "kill": "<blue>Apagado. Sumiu. Não me pergunta pra onde."},
           "hand-busy": "<red>O The Hand precisa da mão direita livre ou com uma arma.", "no-room": "<red>Sem espaço na frente pra pular.",
           "descriptions": {"gaoon": "O Puxar arrasta todo mundo na linha, não só o primeiro.", "not_smart": "Cada recarga sai aleatoriamente pela metade ou inteira.",
                            "resolve": "De tempos em tempos, um golpe fatal te deixa com meio coração em vez de matar."}},
    "es": {"name": "The Hand (Okuyasu)", "summary": "<gray>Una mano derecha que borra el espacio: atrae enemigos, salta adelante, ZA HANDO.",
           "abilities": names({"erase": "Borrar", "erase_pull": "Atraer", "space_skip": "Saltar Espacio", "erase_projectiles": "Borrar Proyectiles", "za_hando": "ZA HANDO"}),
           "shout": {"za-hando": "<blue><bold>¡ZA HANDO!", "resolve": "<blue><bold>¡Todavía no he terminado!", "kill": "<blue>Borrado. Desaparecido. No me preguntes a dónde."},
           "hand-busy": "<red>The Hand necesita la mano derecha libre o con un arma.", "no-room": "<red>No hay espacio delante para saltar.",
           "descriptions": {"gaoon": "Atraer arrastra a todos en la línea, no solo al primero.", "not_smart": "Cada recarga sale al azar a la mitad o completa.",
                            "resolve": "De vez en cuando, un golpe letal te deja con medio corazón en vez de matarte."}},
}
PARAMS = {
    "en": {"armor-pierce": "armour ignored", "unstable": "instability slow (s)", "resolve-cooldown": "resolve cooldown (s)"},
    "pt": {"armor-pierce": "armadura ignorada", "unstable": "lentidão da instabilidade (s)", "resolve-cooldown": "recarga da determinação (s)"},
    "es": {"armor-pierce": "armadura ignorada", "unstable": "lentitud de inestabilidad (s)", "resolve-cooldown": "recarga de la determinación (s)"},
}
