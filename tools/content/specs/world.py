ID = "world"
HEADER = "# The World (DIO). A predator vampire who stops time. Regenerates at night, Weakness in direct sunlight. time-resist is how long he moves in someone else's stopped time."
ABILITIES = """
passive: { hunt: 1.0, night-regen-level: 0, time-resist: 1.5 }
muda_rush: { cooldown: 7.0, duration: 1.5, interval-ticks: 3, range: 3.2, damage: 1.4, finisher-knockback: 1.2 }
knives: { cooldown: 6.0, count: 5, spread: 30, speed: 1.6, damage: 2.5 }
road_roller: { cooldown: 25.0, range: 12, radius: 3, damage: 12.0, stun: 1.0, windup-ticks: 12 }
vampire_drain: { cooldown: 14.0, reach: 3, hits: 4, damage: 1.5, lifesteal: 1.0 }
za_warudo: { cooldown: 90.0, duration: 4, radius: 20 }
"""
STATS = "[{ stat: max-health, add: 2 }, { stat: attack-damage, add: 0.5 }]"
BRANCHES = [
    ("the_world", "CLOCK", {"en": "The World", "pt": "The World", "es": "The World"}),
    ("knives", "IRON_SWORD", {"en": "Knives", "pt": "Facas", "es": "Cuchillos"}),
    ("vampire", "REDSTONE", {"en": "Vampire", "pt": "Vampiro", "es": "Vampiro"}),
]
NODES = {
    "the_world": [
        N("muda_damage", "IRON_INGOT", "MUDA MUDA", "MUDA MUDA", "MUDA MUDA", A("muda_rush", "damage", 0.15), max=3),
        N("muda_duration", "CLOCK", "Longer Rush", "Rajada Mais Longa", "Ráfaga Más Larga", A("muda_rush", "duration", 0.3)),
        N("muda_range", "STICK", "Long Arms", "Braços Longos", "Brazos Largos", A("muda_rush", "range", 0.4)),
        N("stop_duration", "CLOCK", "One More Second", "Mais Um Segundo", "Un Segundo Más", A("za_warudo", "duration", 0.5)),
        N("stop_radius", "ENDER_EYE", "Wider World", "Mundo Maior", "Mundo Más Grande", A("za_warudo", "radius", 4)),
        N("stop_cooldown", "COMPASS", "Toki wo Tomare", "Toki wo Tomare", "Toki wo Tomare", A("za_warudo", "cooldown", -8)),
        N("muda_cooldown", "AMETHYST_SHARD", "Useless!", "Inútil!", "¡Inútil!", A("muda_rush", "cooldown", -0.8)),
        N("muda_damage_2", "GOLD_BLOCK", "WRYYY", "WRYYY", "WRYYY", A("muda_rush", "damage", 0.15), requires=["muda_damage"]),
        N("roller_damage", "IRON_BLOCK", "Heavier Roller", "Rolo Mais Pesado", "Apisonadora Más Pesada", A("road_roller", "damage", 2)),
        N("roller_radius", "ANVIL", "Wide Roller", "Rolo Largo", "Apisonadora Ancha", A("road_roller", "radius", 0.5)),
        N("time_resist", "RECOVERY_COMPASS", "Ruler of Time", "Senhor do Tempo", "Señor del Tiempo", A("passive", "time-resist", 0.5)),
        N("muda_knockback", "PISTON", "Final Blow", "Golpe Final", "Golpe Final", A("muda_rush", "finisher-knockback", 0.3)),
        N("nine_seconds", "NETHER_STAR", "Nine Seconds", "Nove Segundos", "Nueve Segundos", A("za_warudo", "duration", 2), A("za_warudo", "radius", 5)),
    ],
    "knives": [
        N("knife_damage", "IRON_SWORD", "Sharpened", "Afiadas", "Afilados", A("knives", "damage", 0.4), max=3),
        N("knife_count", "SHEARS", "More Knives", "Mais Facas", "Más Cuchillos", A("knives", "count", 1), cost=2),
        N("knife_speed", "ARROW", "Faster Throw", "Arremesso Rápido", "Lanzamiento Rápido", P("knives", "speed", 15)),
        N("knife_cooldown", "CLOCK", "Endless Supply", "Estoque sem Fim", "Reserva sin Fin", A("knives", "cooldown", -0.8)),
        N("knife_spread", "TRIPWIRE_HOOK", "Wide Fan", "Leque Largo", "Abanico Ancho", A("knives", "spread", 10)),
        N("knife_damage_2", "DIAMOND_SWORD", "Silver Knives", "Facas de Prata", "Cuchillos de Plata", A("knives", "damage", 0.4), requires=["knife_damage"]),
        N("roller_cooldown", "MINECART", "Another Roller", "Outro Rolo", "Otra Apisonadora", A("road_roller", "cooldown", -4)),
        N("knife_count_2", "IRON_NUGGET", "Knife Wall", "Muro de Facas", "Muro de Cuchillos", A("knives", "count", 2), cost=2, requires=["knife_count"]),
        N("roller_stun", "COBWEB", "Flattened", "Achatado", "Aplastado", A("road_roller", "stun", 0.5)),
        N("attack_speed", "GOLDEN_AXE", "Quick Hands", "Mãos Rápidas", "Manos Rápidas", S("attack-speed", 0.1)),
        N("attack_damage", "NETHERITE_SCRAP", "Overwhelming", "Esmagador", "Abrumador", S("attack-damage", 0.5)),
        N("cooldowns", "AMETHYST_SHARD", "Patience of a Century", "Paciência de um Século", "Paciencia de un Siglo", S("cooldown-reduction", 3)),
        N("road_roller_da", "MINECART", "ROAD ROLLER DA!", "ROAD ROLLER DA!", "¡ROAD ROLLER DA!"),
    ],
    "vampire": [
        N("drain_damage", "REDSTONE", "Thirst", "Sede", "Sed", A("vampire_drain", "damage", 0.3), max=3),
        N("drain_hits", "CLOCK", "Long Drink", "Gole Longo", "Trago Largo", A("vampire_drain", "hits", 1)),
        N("drain_cooldown", "COMPASS", "Hungry", "Faminto", "Hambriento", A("vampire_drain", "cooldown", -2)),
        N("night_regen", "BLACK_DYE", "Night Lord", "Senhor da Noite", "Señor de la Noche", A("passive", "night-regen-level", 1), cost=2),
        N("health", "APPLE", "Immortal Body", "Corpo Imortal", "Cuerpo Inmortal", S("max-health", 1)),
        N("armor", "IRON_CHESTPLATE", "Stone Skin", "Pele de Pedra", "Piel de Piedra", S("armor", 1)),
        N("hunt", "CROSSBOW", "Predator", "Predador", "Depredador", A("passive", "hunt", 0.25)),
        N("lifesteal", "GHAST_TEAR", "Life Thief", "Ladrão de Vida", "Ladrón de Vida", A("vampire_drain", "lifesteal", 0.25)),
        N("health_2", "GOLDEN_APPLE", "Joestar Body", "Corpo de Joestar", "Cuerpo de Joestar", S("max-health", 1), requires=["health"]),
        N("tenacity", "OBSIDIAN", "Arrogance", "Arrogância", "Arrogancia", S("tenacity", 0.1)),
        N("knockback", "ANVIL", "Unshaken", "Inabalável", "Inquebrantable", S("knockback-resistance", 0.1)),
        N("speed", "FEATHER", "Vampire Speed", "Velocidade Vampírica", "Velocidad Vampírica", S("movement-speed", 3)),
        N("sun_mask", "CARVED_PUMPKIN", "Above the Sun", "Acima do Sol", "Por Encima del Sol"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "The World (DIO)", "summary": "<gray>A vampire who stops time. Strong at night, a predator of players.",
           "abilities": names({"muda_rush": "MUDA MUDA", "knives": "Knives", "road_roller": "Road Roller", "vampire_drain": "Vampire Drain", "za_warudo": "ZA WARUDO"}),
           "shout": {"muda": "<gold><bold>MUDA MUDA MUDA MUDA!", "za-warudo": "<gold><bold>ZA WARUDO! <yellow>Toki wo tomare!", "road-roller": "<gold><bold>ROAD ROLLER DA!",
                     "kill": "<gold>You thought you could win? But it was me, DIO!"},
           "road-roller-needs-stop": "<red>The Road Roller only drops in stopped time.", "road-roller-used": "<red>Only one Road Roller per stop.",
           "descriptions": {"nine_seconds": "ZA WARUDO lasts much longer and covers more ground.", "road_roller_da": "The Road Roller can drop outside stopped time too.",
                            "sun_mask": "Sunlight no longer weakens you.", "night_regen": "Night regeneration is one level stronger.",
                            "knife_count": "Knives throws one more knife.", "knife_count_2": "Knives throws two more knives."}},
    "pt": {"name": "The World (DIO)", "summary": "<gray>Um vampiro que para o tempo. Forte à noite, predador de jogadores.",
           "abilities": names({"muda_rush": "MUDA MUDA", "knives": "Facas", "road_roller": "Rolo Compressor", "vampire_drain": "Dreno Vampírico", "za_warudo": "ZA WARUDO"}),
           "shout": {"muda": "<gold><bold>MUDA MUDA MUDA MUDA!", "za-warudo": "<gold><bold>ZA WARUDO! <yellow>Toki wo tomare!", "road-roller": "<gold><bold>ROAD ROLLER DA!",
                     "kill": "<gold>Achou que ia ganhar? Mas era eu, o DIO!"},
           "road-roller-needs-stop": "<red>O Rolo Compressor só cai no tempo parado.", "road-roller-used": "<red>Só um Rolo Compressor por parada.",
           "descriptions": {"nine_seconds": "O ZA WARUDO dura bem mais e cobre mais área.", "road_roller_da": "O Rolo Compressor também pode cair fora do tempo parado.",
                            "sun_mask": "A luz do sol não te enfraquece mais.", "night_regen": "A regeneração noturna fica um nível mais forte.",
                            "knife_count": "As Facas lançam uma faca a mais.", "knife_count_2": "As Facas lançam duas facas a mais."}},
    "es": {"name": "The World (DIO)", "summary": "<gray>Un vampiro que detiene el tiempo. Fuerte de noche, depredador de jugadores.",
           "abilities": names({"muda_rush": "MUDA MUDA", "knives": "Cuchillos", "road_roller": "Apisonadora", "vampire_drain": "Drenaje Vampírico", "za_warudo": "ZA WARUDO"}),
           "shout": {"muda": "<gold><bold>¡MUDA MUDA MUDA MUDA!", "za-warudo": "<gold><bold>¡ZA WARUDO! <yellow>¡Toki wo tomare!", "road-roller": "<gold><bold>¡ROAD ROLLER DA!",
                     "kill": "<gold>¿Creíste que ganarías? ¡Pero era yo, DIO!"},
           "road-roller-needs-stop": "<red>La Apisonadora solo cae en el tiempo detenido.", "road-roller-used": "<red>Solo una Apisonadora por detención.",
           "descriptions": {"nine_seconds": "ZA WARUDO dura mucho más y cubre más terreno.", "road_roller_da": "La Apisonadora también puede caer fuera del tiempo detenido.",
                            "sun_mask": "La luz del sol ya no te debilita.", "night_regen": "La regeneración nocturna es un nivel más fuerte.",
                            "knife_count": "Cuchillos lanza un cuchillo más.", "knife_count_2": "Cuchillos lanza dos cuchillos más."}},
}
PARAMS = {
    "en": {"night-regen-level": "night regen level", "time-resist": "move in stopped time (s)", "spread": "spread (degrees)", "lifesteal": "lifesteal", "windup-ticks": "warning (ticks)"},
    "pt": {"night-regen-level": "nível de regeneração noturna", "time-resist": "mover no tempo parado (s)", "spread": "abertura (graus)", "lifesteal": "roubo de vida", "windup-ticks": "aviso (ticks)"},
    "es": {"night-regen-level": "nivel de regeneración nocturna", "time-resist": "moverse en el tiempo detenido (s)", "spread": "apertura (grados)", "lifesteal": "robo de vida", "windup-ticks": "aviso (ticks)"},
}
