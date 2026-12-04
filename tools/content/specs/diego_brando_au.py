ID = "diego_brando_au"
HEADER = "# Diego Brando (another world) with The World. A predator jockey: stronger mounted (mounted-bonus) and inside his own stopped time (stopped-bonus)."
ABILITIES = """
passive: { hunt: 1.0, mounted-bonus: 0.1, stopped-bonus: 0.15, time-resist: 1.0 }
the_world_rush: { cooldown: 7.0, duration: 1.4, interval-ticks: 3, range: 3.2, damage: 1.3, finisher-knockback: 1.2 }
knives: { cooldown: 6.0, count: 4, spread: 25, speed: 1.6, damage: 2.5 }
jockey_kick: { cooldown: 5.0, reach: 3.5, damage: 5.0, knockback: 1.2 }
silver_bullet: { cooldown: 5.0, speed: 0.34, jump: 0.85, health: 28, respawn: 60 }
the_world_au: { cooldown: 95.0, duration: 3, radius: 16 }
"""
STATS = "[{ stat: max-health, add: 1 }, { stat: movement-speed, add: 3 }]"
BRANCHES = [
    ("the_world", "CLOCK", {"en": "The World", "pt": "The World", "es": "The World"}),
    ("jockey", "SADDLE", {"en": "Jockey", "pt": "Jóquei", "es": "Jinete"}),
    ("predator", "CROSSBOW", {"en": "Predator", "pt": "Predador", "es": "Depredador"}),
]
NODES = {
    "the_world": [
        N("rush_damage", "IRON_INGOT", "MUDA MUDA", "MUDA MUDA", "MUDA MUDA", A("the_world_rush", "damage", 0.15), max=3),
        N("rush_duration", "CLOCK", "Longer Rush", "Rajada Mais Longa", "Ráfaga Más Larga", A("the_world_rush", "duration", 0.3)),
        N("rush_cooldown", "COMPASS", "Useless", "Inútil", "Inútil", A("the_world_rush", "cooldown", -0.8)),
        N("stop_duration", "CLOCK", "One More Second", "Mais Um Segundo", "Un Segundo Más", A("the_world_au", "duration", 0.5)),
        N("stop_radius", "ENDER_EYE", "Wider World", "Mundo Maior", "Mundo Más Grande", A("the_world_au", "radius", 3)),
        N("stop_cooldown", "RECOVERY_COMPASS", "Another World", "Outro Mundo", "Otro Mundo", A("the_world_au", "cooldown", -8)),
        N("stopped_bonus", "DIAMOND_SWORD", "Stopped Prey", "Presa Parada", "Presa Detenida", A("passive", "stopped-bonus", 0.05)),
        N("rush_damage_2", "GOLD_BLOCK", "The World's Fists", "Punhos do The World", "Puños de The World", A("the_world_rush", "damage", 0.15), requires=["rush_damage"]),
        N("knife_damage", "IRON_SWORD", "Sharpened", "Afiadas", "Afilados", A("knives", "damage", 0.4)),
        N("knife_count", "SHEARS", "More Knives", "Mais Facas", "Más Cuchillos", A("knives", "count", 1), cost=2),
        N("time_resist", "ENDER_PEARL", "Same Power", "Mesmo Poder", "Mismo Poder", A("passive", "time-resist", 0.5)),
        N("knife_cooldown", "COMPASS", "Quick Throw", "Arremesso Rápido", "Lanzamiento Rápido", A("knives", "cooldown", -0.8)),
        N("the_world_over_heaven", "NETHER_STAR", "My World", "Meu Mundo", "Mi Mundo", A("the_world_au", "duration", 1.5), A("passive", "stopped-bonus", 0.15)),
    ],
    "jockey": [
        N("horse_speed", "SADDLE", "Champion Horse", "Cavalo Campeão", "Caballo Campeón", A("silver_bullet", "speed", 0.02), max=3),
        N("horse_jump", "RABBIT_FOOT", "Clean Jump", "Salto Limpo", "Salto Limpio", A("silver_bullet", "jump", 0.1)),
        N("horse_health", "HAY_BLOCK", "Sturdy Horse", "Cavalo Forte", "Caballo Fuerte", A("silver_bullet", "health", 6)),
        N("horse_respawn", "CLOCK", "Loyal Horse", "Cavalo Leal", "Caballo Leal", A("silver_bullet", "respawn", -15)),
        N("mounted_bonus", "IRON_SWORD", "Mounted Strike", "Golpe Montado", "Golpe Montado", A("passive", "mounted-bonus", 0.05)),
        N("kick_damage", "LEATHER_BOOTS", "Heavy Kick", "Chute Pesado", "Patada Pesada", A("jockey_kick", "damage", 1)),
        N("kick_knockback", "PISTON", "Sent Flying", "Mandado Longe", "Mandado Lejos", A("jockey_kick", "knockback", 0.3)),
        N("horse_speed_2", "IRON_HORSE_ARMOR", "Silver Bullet", "Silver Bullet", "Silver Bullet", A("silver_bullet", "speed", 0.02), requires=["horse_speed"]),
        N("kick_cooldown", "COMPASS", "Quick Feet", "Pés Rápidos", "Pies Rápidos", A("jockey_kick", "cooldown", -1)),
        N("speed", "FEATHER", "Light Rider", "Cavaleiro Leve", "Jinete Ligero", S("movement-speed", 3)),
        N("knockback", "ANVIL", "Steady Seat", "Sela Firme", "Silla Firme", S("knockback-resistance", 0.1)),
        N("armor", "LEATHER_CHESTPLATE", "Racing Silks", "Roupa de Corrida", "Ropa de Carreras", S("armor", 1)),
        N("winner", "GOLDEN_HORSE_ARMOR", "Winner of the Race", "Vencedor da Corrida", "Ganador de la Carrera", A("silver_bullet", "speed", 0.05), A("passive", "mounted-bonus", 0.15)),
    ],
    "predator": [
        N("hunt", "CROSSBOW", "Hunter", "Caçador", "Cazador", A("passive", "hunt", 0.2), max=3),
        N("attack_damage", "NETHERITE_SCRAP", "Ruthless", "Implacável", "Despiadado", S("attack-damage", 0.5)),
        N("attack_speed", "GOLDEN_AXE", "Quick Hands", "Mãos Rápidas", "Manos Rápidas", S("attack-speed", 0.1)),
        N("health", "APPLE", "Survivor", "Sobrevivente", "Superviviente", S("max-health", 1)),
        N("tenacity", "OBSIDIAN", "Ambition", "Ambição", "Ambición", S("tenacity", 0.1)),
        N("cooldowns", "AMETHYST_SHARD", "Calculated", "Calculista", "Calculador", S("cooldown-reduction", 3)),
        N("armor_2", "IRON_CHESTPLATE", "Another World's Armour", "Armadura de Outro Mundo", "Armadura de Otro Mundo", S("armor", 1)),
        N("health_2", "GOLDEN_APPLE", "Hungry", "Faminto", "Hambriento", S("max-health", 1), requires=["health"]),
        N("tenacity_2", "CRYING_OBSIDIAN", "Pride", "Orgulho", "Orgullo", S("tenacity", 0.1), requires=["tenacity"]),
        N("attack_damage_2", "IRON_SWORD", "Killer Instinct", "Instinto Assassino", "Instinto Asesino", S("attack-damage", 0.5), requires=["attack_damage"]),
        N("speed_2", "LEATHER_BOOTS", "Chase", "Perseguição", "Persecución", S("movement-speed", 3)),
        N("knockback_2", "IRON_BLOCK", "Unmoved", "Imóvel", "Inmóvil", S("knockback-resistance", 0.1)),
        N("apex", "WITHER_SKELETON_SKULL", "Apex Predator", "Predador Alfa", "Depredador Alfa", A("passive", "hunt", 1), S("attack-damage", 1)),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
AB = {"en": {"the_world_rush": "MUDA MUDA", "knives": "Knives", "jockey_kick": "Jockey Kick", "silver_bullet": "Silver Bullet", "the_world_au": "THE WORLD"},
      "pt": {"the_world_rush": "MUDA MUDA", "knives": "Facas", "jockey_kick": "Chute de Jóquei", "silver_bullet": "Silver Bullet", "the_world_au": "THE WORLD"},
      "es": {"the_world_rush": "MUDA MUDA", "knives": "Cuchillos", "jockey_kick": "Patada de Jinete", "silver_bullet": "Silver Bullet", "the_world_au": "THE WORLD"}}
LANG = {
    "en": {"name": "Diego Brando (Another World)", "summary": "<gray>A jockey with The World: stops time, throws knives, hunts players.", "abilities": names(AB["en"]),
           "shout": {"muda": "<gold><bold>MUDA MUDA MUDA!", "the-world": "<gold><bold>THE WORLD!", "kill": "<gold>I'm the one who wins this race."},
           "horse": "<gold>Silver Bullet",
           "descriptions": {"knife_count": "Knives throws one more knife.", "the_world_over_heaven": "Your stopped time lasts longer and you hit even harder inside it.",
                            "winner": "Silver Bullet runs much faster and you hit much harder while riding.", "apex": "Much more XP from hunting players, and harder punches."}},
    "pt": {"name": "Diego Brando (Outro Mundo)", "summary": "<gray>Um jóquei com o The World: para o tempo, joga facas e caça jogadores.", "abilities": names(AB["pt"]),
           "shout": {"muda": "<gold><bold>MUDA MUDA MUDA!", "the-world": "<gold><bold>THE WORLD!", "kill": "<gold>Quem ganha essa corrida sou eu."},
           "horse": "<gold>Silver Bullet",
           "descriptions": {"knife_count": "As Facas lançam uma faca a mais.", "the_world_over_heaven": "Seu tempo parado dura mais e você bate ainda mais forte nele.",
                            "winner": "O Silver Bullet corre bem mais e você bate bem mais forte montado.", "apex": "Muito mais XP caçando jogadores e socos mais fortes."}},
    "es": {"name": "Diego Brando (Otro Mundo)", "summary": "<gray>Un jinete con The World: detiene el tiempo, lanza cuchillos y caza jugadores.", "abilities": names(AB["es"]),
           "shout": {"muda": "<gold><bold>¡MUDA MUDA MUDA!", "the-world": "<gold><bold>¡THE WORLD!", "kill": "<gold>El que gana esta carrera soy yo."},
           "horse": "<gold>Silver Bullet",
           "descriptions": {"knife_count": "Cuchillos lanza un cuchillo más.", "the_world_over_heaven": "Tu tiempo detenido dura más y golpeas aún más fuerte dentro.",
                            "winner": "Silver Bullet corre mucho más y golpeas mucho más fuerte montado.", "apex": "Mucha más XP cazando jugadores y golpes más fuertes."}},
}
PARAMS = {
    "en": {"stopped-bonus": "damage in stopped time"},
    "pt": {"stopped-bonus": "dano no tempo parado"},
    "es": {"stopped-bonus": "daño en el tiempo detenido"},
}
