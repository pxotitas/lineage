ID = "beastmaster"
HEADER = "# Beastmaster. Tamer: wild horses tame on the first touch, mounted-reduction less damage taken while riding; foot-penalty less melee damage on foot. Cooldowns are seconds."
ABILITIES = """
passive: { foot-penalty: 0.1, mounted-reduction: 0.15, war-horse-damage: 2.0 }
beast_leap: { cooldown: 9.0, range: 10, damage: 5.0, command-radius: 15, prey: 3.0 }
call_herd: { cooldown: 28.0, count: 3, lifetime: 20, wolf-damage: 3.0, wolf-health: 20, bite-heal: 1.0 }
whip: { cooldown: 8.0, range: 5.0, arc: 60, damage: 4.0, slow: 0.3, slow-duration: 1.5, spur-radius: 15, spur: 4.0 }
whistle: { cooldown: 25.0, speed: 0.33, jump: 0.9, health: 34, respawn: 45 }
stampede: { cooldown: 90.0, length: 20, width: 3.0, windup: 1.0, run-ticks: 20, damage: 8.0, launch: 0.9 }
"""
STATS = "[{ stat: max-health, add: 2 }]"
BRANCHES = [
    ("mount", "SADDLE", {"en": "Mount", "pt": "Montaria", "es": "Montura"}),
    ("herd", "BONE", {"en": "Herd", "pt": "Manada", "es": "Manada"}),
    ("wild", "LEAD", {"en": "Wild", "pt": "Selvagem", "es": "Salvaje"}),
]
NODES = {
    "mount": [
        N("horse_speed", "SUGAR", "Swift Steed", "Corcel Veloz", "Corcel Veloz", A("whistle", "speed", 0.01), max=3),
        N("horse_health", "HAY_BLOCK", "Sturdy Steed", "Corcel Robusto", "Corcel Robusto", A("whistle", "health", 4)),
        N("horse_jump", "RABBIT_FOOT", "High Jumper", "Saltador", "Saltador", A("whistle", "jump", 0.05)),
        N("mounted_reduction", "IRON_HORSE_ARMOR", "Saddle Guard", "Sela Protegida", "Silla Protegida", A("passive", "mounted-reduction", 0.05)),
        N("horse_respawn", "GOLDEN_CARROT", "Quick Recovery", "Recuperação Rápida", "Recuperación Rápida", A("whistle", "respawn", -8)),
        N("whistle_cooldown", "GOAT_HORN", "Sharp Whistle", "Assobio Agudo", "Silbido Agudo", A("whistle", "cooldown", -4)),
        N("health", "APPLE", "Rider's Grit", "Garra de Amazona", "Temple de Jinete", S("max-health", 1)),
        N("horse_speed_2", "GOLDEN_HORSE_ARMOR", "Windrunner", "Corre-Vento", "Corre-Viento", A("whistle", "speed", 0.01), requires=["horse_speed"]),
        N("war_damage", "IRON_INGOT", "Iron Shoes", "Ferraduras de Ferro", "Herraduras de Hierro", A("passive", "war-horse-damage", 0.5)),
        N("knockback", "ANVIL", "Firm Saddle", "Sela Firme", "Silla Firme", S("knockback-resistance", 0.1)),
        N("foot_penalty", "LEATHER_BOOTS", "On Foot Too", "A Pé Também", "A Pie También", A("passive", "foot-penalty", -0.05)),
        N("horse_health_2", "DIAMOND_HORSE_ARMOR", "Barding", "Armadura de Cavalo", "Barda", A("whistle", "health", 6), requires=["horse_health"]),
        N("war_horse", "SADDLE", "War Horse", "Cavalo de Guerra", "Caballo de Guerra"),
    ],
    "herd": [
        N("wolf_damage", "BONE", "Sharp Fangs", "Presas Afiadas", "Colmillos Afilados", A("call_herd", "wolf-damage", 0.5), max=3),
        N("wolf_health", "COOKED_BEEF", "Well Fed", "Bem Alimentados", "Bien Alimentados", A("call_herd", "wolf-health", 4)),
        N("wolf_lifetime", "CLOCK", "Loyal", "Leais", "Leales", A("call_herd", "lifetime", 4)),
        N("herd_cooldown", "GOAT_HORN", "Quick Call", "Chamado Rápido", "Llamada Rápida", A("call_herd", "cooldown", -3)),
        N("armor", "LEATHER_CHESTPLATE", "Hide Armor", "Armadura de Couro", "Armadura de Cuero", S("armor", 1)),
        N("bite_heal", "GLISTERING_MELON_SLICE", "Shared Hunt", "Caça Dividida", "Caza Compartida", A("call_herd", "bite-heal", 0.5)),
        N("health_2", "GOLDEN_APPLE", "Wild Blood", "Sangue Selvagem", "Sangre Salvaje", S("max-health", 1)),
        N("wolf_damage_2", "WOLF_ARMOR", "Pack Hunter", "Caçador em Bando", "Cazador en Manada", A("call_herd", "wolf-damage", 0.5), requires=["wolf_damage"]),
        N("command_radius", "SPYGLASS", "Far Command", "Comando Distante", "Orden Lejana", A("beast_leap", "command-radius", 5)),
        N("tenacity", "OBSIDIAN", "Untamed", "Indomável", "Indomable", S("tenacity", 0.1)),
        N("wolf_health_2", "RABBIT_STEW", "Big Wolves", "Lobos Grandes", "Lobos Grandes", A("call_herd", "wolf-health", 4), requires=["wolf_health"]),
        N("cooldowns", "AMETHYST_SHARD", "Instinct", "Instinto", "Instinto", S("cooldown-reduction", 3)),
        N("wolfpack", "WOLF_SPAWN_EGG", "Wolfpack", "Alcateia", "Jauría"),
    ],
    "wild": [
        N("leap_damage", "IRON_SWORD", "Sharp Claws", "Garras Afiadas", "Garras Afiladas", A("beast_leap", "damage", 0.75), max=3),
        N("leap_range", "FEATHER", "Long Leap", "Salto Longo", "Salto Largo", A("beast_leap", "range", 2)),
        N("leap_cooldown", "CLOCK", "Restless", "Inquieta", "Inquieta", A("beast_leap", "cooldown", -1)),
        N("whip_damage", "LEAD", "Leather Lash", "Chicote de Couro", "Látigo de Cuero", A("whip", "damage", 0.75)),
        N("whip_slow", "COBWEB", "Stinging Lash", "Chicotada Ardida", "Latigazo Ardiente", A("whip", "slow-duration", 0.5)),
        N("whip_range", "STRING", "Long Lash", "Chicote Longo", "Látigo Largo", A("whip", "range", 1)),
        N("speed", "LEATHER_BOOTS", "Savanna Stride", "Passada da Savana", "Zancada de Sabana", S("movement-speed", 3)),
        N("leap_damage_2", "DIAMOND_SWORD", "Mauling", "Dilacerar", "Desgarrar", A("beast_leap", "damage", 0.75), requires=["leap_damage"]),
        N("whip_cooldown", "COMPASS", "Quick Wrist", "Pulso Rápido", "Muñeca Rápida", A("whip", "cooldown", -1)),
        N("stampede_damage", "HAY_BLOCK", "Heavy Hooves", "Cascos Pesados", "Cascos Pesados", A("stampede", "damage", 1.5)),
        N("stampede_width", "SAND", "Wide Herd", "Manada Larga", "Manada Ancha", A("stampede", "width", 1)),
        N("stampede_cooldown", "RECOVERY_COMPASS", "Endless Plains", "Planícies sem Fim", "Llanuras sin Fin", A("stampede", "cooldown", -8)),
        N("savanna_queen", "GOLDEN_HELMET", "Savanna Queen", "Rainha da Savana", "Reina de la Sabana"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Beastmaster", "summary": "<gray>A savanna tamer. Leaps, a wolf herd, a whip and her own horse.",
           "abilities": names({"beast_leap": "Beast Leap", "call_herd": "Call the Herd", "whip": "Whip", "whistle": "Whistle", "stampede": "Stampede"}),
           "shout": {"stampede": "<gold><bold>Run them down!", "kill": "<gold>The herd eats well tonight."},
           "wolf": "Wolf", "horse": "<player>'s Horse",
           "descriptions": {"war_horse": "Your horse also kicks whoever you hit nearby.", "wolfpack": "One more wolf, and their bites heal you.",
                            "savanna_queen": "If the Beast Leap's target dies within 3s, its cooldown resets."}},
    "pt": {"name": "Beastmaster", "summary": "<gray>Uma domadora da savana. Saltos, uma manada de lobos, chicote e o próprio cavalo.",
           "abilities": names({"beast_leap": "Salto da Fera", "call_herd": "Chamar a Manada", "whip": "Chicote", "whistle": "Assobio", "stampede": "Estouro da Manada"}),
           "shout": {"stampede": "<gold><bold>Passem por cima!", "kill": "<gold>A manada come bem hoje."},
           "wolf": "Lobo", "horse": "Cavalo de <player>",
           "descriptions": {"war_horse": "Seu cavalo também dá coice em quem você acerta por perto.", "wolfpack": "Um lobo a mais, e as mordidas deles curam você.",
                            "savanna_queen": "Se o alvo do Salto da Fera morrer em 3s, a recarga zera."}},
    "es": {"name": "Beastmaster", "summary": "<gray>Una domadora de la sabana. Saltos, una manada de lobos, látigo y su propio caballo.",
           "abilities": names({"beast_leap": "Salto de la Fiera", "call_herd": "Llamar a la Manada", "whip": "Látigo", "whistle": "Silbido", "stampede": "Estampida"}),
           "shout": {"stampede": "<gold><bold>¡Arrásenlos!", "kill": "<gold>La manada come bien esta noche."},
           "wolf": "Lobo", "horse": "Caballo de <player>",
           "descriptions": {"war_horse": "Tu caballo también patea a quien golpeas cerca.", "wolfpack": "Un lobo más, y sus mordidas te curan.",
                            "savanna_queen": "Si el objetivo del Salto de la Fiera muere en 3s, su recarga se reinicia."}},
}
PARAMS = {
    "en": {"foot-penalty": "penalty on foot", "mounted-reduction": "reduction while riding", "war-horse-damage": "War Horse kick", "command-radius": "command radius",
           "prey": "prey mark (s)", "bite-heal": "heal per bite", "spur-radius": "spur radius", "spur": "spur (s)", "respawn": "horse respawn (s)", "length": "length (blocks)",
           "width": "width (blocks)", "windup": "windup (s)", "run-ticks": "run (ticks)"},
    "pt": {"foot-penalty": "penalidade a pé", "mounted-reduction": "redução montada", "war-horse-damage": "coice do Cavalo de Guerra", "command-radius": "raio de comando",
           "prey": "marca da presa (s)", "bite-heal": "cura por mordida", "spur-radius": "raio da espora", "spur": "espora (s)", "respawn": "volta do cavalo (s)", "length": "comprimento (blocos)",
           "width": "largura (blocos)", "windup": "preparo (s)", "run-ticks": "corrida (ticks)"},
    "es": {"foot-penalty": "penalización a pie", "mounted-reduction": "reducción montada", "war-horse-damage": "patada del Caballo de Guerra", "command-radius": "radio de mando",
           "prey": "marca de presa (s)", "bite-heal": "curación por mordida", "spur-radius": "radio de espuela", "spur": "espuela (s)", "respawn": "regreso del caballo (s)", "length": "longitud (bloques)",
           "width": "anchura (bloques)", "windup": "preparación (s)", "run-ticks": "carrera (ticks)"},
}
