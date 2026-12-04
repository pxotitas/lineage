ID = "stone_free"
HEADER = "# Stone Free (Jolyne Cujoh). String traps, pulls and nets. Adrenaline below the adrenaline fraction of health."
ABILITIES = """
passive: { adrenaline: 0.35, adrenaline-level: 0 }
ora_rush: { cooldown: 7.0, duration: 1.5, interval-ticks: 3, range: 3.0, damage: 1.3, finisher-knockback: 1.0 }
string_trap: { cooldown: 10.0, length: 8, lifetime: 15, root: 1.0 }
string_pull: { cooldown: 9.0, range: 14, pull: 0.18, damage: 2.0, grapple: 0.2 }
string_net: { cooldown: 14.0, duration: 5, radius: 3 }
mobius: { cooldown: 90.0, duration: 5, reduction: 0.6 }
"""
STATS = "[{ stat: max-health, add: 2 }]"
BRANCHES = [
    ("string", "STRING", {"en": "String", "pt": "Fio", "es": "Hilo"}),
    ("ora", "IRON_INGOT", {"en": "ORA", "pt": "ORA", "es": "ORA"}),
    ("mobius", "IRON_CHAIN", {"en": "Möbius", "pt": "Möbius", "es": "Möbius"}),
]
NODES = {
    "string": [
        N("trap_root", "COBWEB", "Tight Knot", "Nó Apertado", "Nudo Apretado", A("string_trap", "root", 0.3), max=3),
        N("trap_length", "STRING", "Long Thread", "Fio Longo", "Hilo Largo", A("string_trap", "length", 2)),
        N("trap_lifetime", "CLOCK", "Patient Spider", "Aranha Paciente", "Araña Paciente", A("string_trap", "lifetime", 5)),
        N("trap_cooldown", "COMPASS", "Quick Weave", "Tecer Rápido", "Tejer Rápido", A("string_trap", "cooldown", -1.5)),
        N("pull_range", "FISHING_ROD", "Long Reach", "Alcance Longo", "Alcance Largo", A("string_pull", "range", 3)),
        N("pull_strength", "LEAD", "Strong Pull", "Puxão Forte", "Tirón Fuerte", A("string_pull", "pull", 0.03)),
        N("pull_cooldown", "CLOCK", "Reel In", "Recolher", "Recoger", A("string_pull", "cooldown", -1.5)),
        N("trap_root_2", "IRON_CHAIN", "Unbreakable Thread", "Fio Inquebrável", "Hilo Irrompible", A("string_trap", "root", 0.3), requires=["trap_root"]),
        N("grapple", "TRIPWIRE_HOOK", "Swing", "Balanço", "Balanceo", A("string_pull", "grapple", 0.04)),
        N("pull_damage", "SHEARS", "Cutting String", "Fio Cortante", "Hilo Cortante", A("string_pull", "damage", 1)),
        N("speed", "LEATHER_BOOTS", "Green Dolphin Escape", "Fuga de Green Dolphin", "Fuga de Green Dolphin", S("movement-speed", 3)),
        N("cooldowns", "AMETHYST_SHARD", "Prison Routine", "Rotina da Prisão", "Rutina de la Prisión", S("cooldown-reduction", 3)),
        N("web", "COBWEB", "Web", "Teia", "Telaraña"),
    ],
    "ora": [
        N("ora_damage", "IRON_INGOT", "Heavy Fists", "Punhos Pesados", "Puños Pesados", A("ora_rush", "damage", 0.15), max=3),
        N("ora_duration", "CLOCK", "Longer Rush", "Rajada Mais Longa", "Ráfaga Más Larga", A("ora_rush", "duration", 0.3)),
        N("ora_range", "STICK", "Unraveled Arms", "Braços Desfiados", "Brazos Deshilachados", A("ora_rush", "range", 0.5)),
        N("ora_cooldown", "COMPASS", "ORA ORA", "ORA ORA", "ORA ORA", A("ora_rush", "cooldown", -0.8)),
        N("ora_knockback", "PISTON", "Final ORA", "ORA Final", "ORA Final", A("ora_rush", "finisher-knockback", 0.3)),
        N("adrenaline", "REDSTONE", "Adrenaline", "Adrenalina", "Adrenalina", A("passive", "adrenaline", 0.05)),
        N("attack_damage", "NETHERITE_SCRAP", "Joestar Blood", "Sangue Joestar", "Sangre Joestar", S("attack-damage", 0.5)),
        N("ora_damage_2", "IRON_BLOCK", "Stone Ocean", "Stone Ocean", "Stone Ocean", A("ora_rush", "damage", 0.15), requires=["ora_damage"]),
        N("adrenaline_level", "BLAZE_POWDER", "Rush of Rage", "Onda de Raiva", "Oleada de Rabia", A("passive", "adrenaline-level", 1), cost=2),
        N("attack_speed", "GOLDEN_AXE", "Quick Jabs", "Jabs Rápidos", "Jabs Rápidos", S("attack-speed", 0.1)),
        N("health", "APPLE", "Tough Girl", "Garota Durona", "Chica Dura", S("max-health", 1)),
        N("knockback", "ANVIL", "Standing Firm", "De Pé", "De Pie", S("knockback-resistance", 0.1)),
        N("yare_yare_dawa", "NETHER_STAR", "Yare Yare Dawa", "Yare Yare Dawa", "Yare Yare Dawa"),
    ],
    "mobius": [
        N("mobius_duration", "IRON_CHAIN", "Endless Strip", "Fita sem Fim", "Cinta sin Fin", A("mobius", "duration", 0.7), max=3),
        N("mobius_reduction", "SHIELD", "Slippery Body", "Corpo Escorregadio", "Cuerpo Resbaladizo", A("mobius", "reduction", 0.05)),
        N("mobius_cooldown", "CLOCK", "Twist Again", "Torcer de Novo", "Retorcer Otra Vez", A("mobius", "cooldown", -8)),
        N("net_duration", "COBWEB", "Long Net", "Rede Longa", "Red Larga", A("string_net", "duration", 1)),
        N("net_radius", "SCAFFOLDING", "Broad Net", "Rede Larga", "Red Ancha", A("string_net", "radius", 0.7)),
        N("net_cooldown", "COMPASS", "Safety Net", "Rede de Segurança", "Red de Seguridad", A("string_net", "cooldown", -2)),
        N("armor", "IRON_CHESTPLATE", "Prison Uniform", "Uniforme da Prisão", "Uniforme de la Prisión", S("armor", 1)),
        N("mobius_duration_2", "LANTERN", "Infinite Loop", "Laço Infinito", "Bucle Infinito", A("mobius", "duration", 0.7), requires=["mobius_duration"]),
        N("mobius_health", "GOLDEN_APPLE", "Thread of Life", "Fio da Vida", "Hilo de la Vida", S("max-health", 1)),
        N("tenacity", "OBSIDIAN", "Free as Stone", "Livre como Pedra", "Libre como la Piedra", S("tenacity", 0.1)),
        N("armor_2", "CHAINMAIL_CHESTPLATE", "Woven Armour", "Armadura Tecida", "Armadura Tejida", S("armor", 1)),
        N("mobius_health_2", "ENCHANTED_GOLDEN_APPLE", "Stitched Up", "Costurada", "Cosida", S("max-health", 1), requires=["mobius_health"]),
        N("unravel", "STRING", "Unravel", "Desfiar", "Deshilachar"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Stone Free (Jolyne)", "summary": "<gray>Unravel into string: traps, pulls, nets and the Möbius strip.",
           "abilities": names({"ora_rush": "ORA ORA", "string_trap": "String Trap", "string_pull": "String Pull", "string_net": "String Net", "mobius": "Möbius Strip"}),
           "shout": {"ora": "<blue><bold>ORA ORA ORA ORA!", "mobius": "<blue><bold>Möbius strip!", "kill": "<blue>Stone Free. Free as stone."},
           "descriptions": {"web": "String Trap lays three strings in a fan.", "yare_yare_dawa": "Adrenaline kicks in at half health.",
                            "unravel": "Möbius Strip also frees you from roots, slows and grabs.", "adrenaline_level": "Adrenaline gives Strength II."}},
    "pt": {"name": "Stone Free (Jolyne)", "summary": "<gray>Se desfaça em fio: armadilhas, puxões, redes e a fita de Möbius.",
           "abilities": names({"ora_rush": "ORA ORA", "string_trap": "Armadilha de Fio", "string_pull": "Puxão", "string_net": "Rede", "mobius": "Fita de Möbius"}),
           "shout": {"ora": "<blue><bold>ORA ORA ORA ORA!", "mobius": "<blue><bold>Fita de Möbius!", "kill": "<blue>Stone Free. Livre como pedra."},
           "descriptions": {"web": "A Armadilha de Fio estica três fios em leque.", "yare_yare_dawa": "A Adrenalina começa com metade da vida.",
                            "unravel": "A Fita de Möbius também te solta de raízes, lentidão e agarrões.", "adrenaline_level": "A Adrenalina dá Força II."}},
    "es": {"name": "Stone Free (Jolyne)", "summary": "<gray>Deshazte en hilo: trampas, tirones, redes y la cinta de Möbius.",
           "abilities": names({"ora_rush": "ORA ORA", "string_trap": "Trampa de Hilo", "string_pull": "Tirón", "string_net": "Red", "mobius": "Cinta de Möbius"}),
           "shout": {"ora": "<blue><bold>¡ORA ORA ORA ORA!", "mobius": "<blue><bold>¡Cinta de Möbius!", "kill": "<blue>Stone Free. Libre como la piedra."},
           "descriptions": {"web": "La Trampa de Hilo tiende tres hilos en abanico.", "yare_yare_dawa": "La Adrenalina empieza a la mitad de la vida.",
                            "unravel": "La Cinta de Möbius también te libera de raíces, lentitud y agarres.", "adrenaline_level": "La Adrenalina da Fuerza II."}},
}
PARAMS = {
    "en": {"adrenaline": "adrenaline threshold", "adrenaline-level": "adrenaline strength", "length": "length", "pull": "pull", "grapple": "grapple", "reduction": "damage reduction"},
    "pt": {"adrenaline": "limite da adrenalina", "adrenaline-level": "força da adrenalina", "length": "comprimento", "pull": "puxão", "grapple": "gancho", "reduction": "redução de dano"},
    "es": {"adrenaline": "umbral de adrenalina", "adrenaline-level": "fuerza de la adrenalina", "length": "longitud", "pull": "tirón", "grapple": "gancho", "reduction": "reducción de daño"},
}
