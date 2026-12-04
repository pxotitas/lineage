ID = "spin"
HEADER = "# Tusk (Johnny Joestar). Nails fired with the Spin (nails regrow every regrow seconds). act_2/act_3/act_4 unlock Golden Hole, Wormhole and the Infinite Rotation. Off the horse he crawls."
ABILITIES = """
passive: { nails: 10, regrow: 2.0, mounted-bonus: 0.15, crawl: 0.15, rotation-per-block: 0.6 }
nail_shot: { cooldown: 0.8, speed: 2.0, damage: 3.5, golden-multiplier: 2.5 }
golden_hole: { cooldown: 12.0, range: 20, duration: 4, damage: 1.5 }
wormhole: { cooldown: 10.0, range: 10 }
slow_dancer: { cooldown: 5.0, speed: 0.32, jump: 0.8, health: 30, respawn: 60 }
infinite_rotation: { cooldown: 100.0, range: 30, duration: 6, damage: 2.5 }
"""
STATS = "[{ stat: max-health, add: 1 }]"
BRANCHES = [
    ("tusk", "PRISMARINE_SHARD", {"en": "Tusk", "pt": "Tusk", "es": "Tusk"}),
    ("nails", "IRON_NUGGET", {"en": "Nails", "pt": "Unhas", "es": "Uñas"}),
    ("slow_dancer", "SADDLE", {"en": "Slow Dancer", "pt": "Slow Dancer", "es": "Slow Dancer"}),
]
NODES = {
    "tusk": [
        N("nail_damage", "PRISMARINE_SHARD", "Sharper Nails", "Unhas Mais Afiadas", "Uñas Más Afiladas", A("nail_shot", "damage", 0.4), max=3),
        N("nail_speed", "ARROW", "Faster Spin", "Giro Mais Rápido", "Giro Más Rápido", P("nail_shot", "speed", 15)),
        N("golden_multiplier", "GOLD_NUGGET", "Golden Nails", "Unhas Douradas", "Uñas Doradas", A("nail_shot", "golden-multiplier", 0.5)),
        N("act_2", "ECHO_SHARD", "Act 2", "Ato 2", "Acto 2", cost=2),
        N("hole_damage", "BLACK_DYE", "Deeper Hole", "Buraco Mais Fundo", "Agujero Más Profundo", A("golden_hole", "damage", 0.4)),
        N("hole_duration", "CLOCK", "Chasing Hole", "Buraco Perseguidor", "Agujero Perseguidor", A("golden_hole", "duration", 1)),
        N("hole_cooldown", "COMPASS", "Another Hole", "Outro Buraco", "Otro Agujero", A("golden_hole", "cooldown", -1.5)),
        N("act_3", "ENDER_PEARL", "Act 3", "Ato 3", "Acto 3", cost=2, requires=["act_2"]),
        N("wormhole_range", "CHORUS_FRUIT", "Long Wormhole", "Buraco de Minhoca Longo", "Agujero de Gusano Largo", A("wormhole", "range", 3)),
        N("wormhole_cooldown", "CLOCK", "Through Again", "Atravessar de Novo", "Atravesar Otra Vez", A("wormhole", "cooldown", -2)),
        N("act_4", "NETHER_STAR", "Act 4", "Ato 4", "Acto 4", cost=3, requires=["act_3"]),
        N("infinite_damage", "GOLD_BLOCK", "Infinite Spin", "Giro Infinito", "Giro Infinito", A("infinite_rotation", "damage", 0.6)),
        N("golden_nails", "GOLDEN_APPLE", "Golden Spin", "Spin Dourado", "Spin Dorado", A("nail_shot", "golden-multiplier", 1.5), A("infinite_rotation", "duration", 2)),
    ],
    "nails": [
        N("nail_count", "IRON_NUGGET", "Ten Nails", "Dez Unhas", "Diez Uñas", A("passive", "nails", 1), max=3),
        N("regrow", "BONE_MEAL", "Fast Regrowth", "Crescem Rápido", "Crecen Rápido", A("passive", "regrow", -0.3)),
        N("nail_cooldown", "CLOCK", "Rapid Fire", "Tiro Rápido", "Fuego Rápido", A("nail_shot", "cooldown", -0.1)),
        N("nail_damage_2", "DIAMOND", "Nail Bullet", "Unha Bala", "Uña Bala", A("nail_shot", "damage", 0.4), requires=["nail_damage"]),
        N("regrow_2", "GLOW_BERRIES", "Endless Nails", "Unhas sem Fim", "Uñas sin Fin", A("passive", "regrow", -0.3), requires=["regrow"]),
        N("hole_range", "SPYGLASS", "Far Hole", "Buraco Distante", "Agujero Lejano", A("golden_hole", "range", 5)),
        N("attack_speed", "GOLDEN_AXE", "Trigger Finger", "Dedo no Gatilho", "Dedo en el Gatillo", S("attack-speed", 0.1)),
        N("infinite_duration", "CLOCK", "It Never Ends", "Nunca Acaba", "Nunca Termina", A("infinite_rotation", "duration", 1)),
        N("infinite_cooldown", "RECOVERY_COMPASS", "Again, Infinitely", "De Novo, Infinitamente", "Otra Vez, Infinitamente", A("infinite_rotation", "cooldown", -10)),
        N("infinite_range", "ENDER_EYE", "Long Shot", "Tiro Longo", "Tiro Largo", A("infinite_rotation", "range", 6)),
        N("cooldowns", "AMETHYST_SHARD", "Focus", "Foco", "Enfoque", S("cooldown-reduction", 3)),
        N("tenacity", "OBSIDIAN", "Resolve", "Determinação", "Determinación", S("tenacity", 0.1)),
        N("walk_again", "LEATHER_BOOTS", "I Can Walk Again", "Eu Posso Andar de Novo", "Puedo Volver a Caminar"),
    ],
    "slow_dancer": [
        N("horse_speed", "SADDLE", "Fast Horse", "Cavalo Rápido", "Caballo Rápido", A("slow_dancer", "speed", 0.02), max=3),
        N("horse_jump", "RABBIT_FOOT", "High Jump", "Salto Alto", "Salto Alto", A("slow_dancer", "jump", 0.1)),
        N("horse_health", "HAY_BLOCK", "Sturdy Horse", "Cavalo Forte", "Caballo Fuerte", A("slow_dancer", "health", 6)),
        N("horse_respawn", "CLOCK", "Loyal Horse", "Cavalo Leal", "Caballo Leal", A("slow_dancer", "respawn", -15)),
        N("mounted_bonus", "IRON_SWORD", "Rider's Aim", "Mira do Cavaleiro", "Puntería del Jinete", A("passive", "mounted-bonus", 0.05)),
        N("rotation_rate", "GOLD_NUGGET", "Rider's Rhythm", "Ritmo do Cavaleiro", "Ritmo del Jinete", A("passive", "rotation-per-block", 0.15)),
        N("crawl", "LEATHER_LEGGINGS", "Strong Arms", "Braços Fortes", "Brazos Fuertes", A("passive", "crawl", -0.05)),
        N("horse_speed_2", "IRON_HORSE_ARMOR", "Race Horse", "Cavalo de Corrida", "Caballo de Carreras", A("slow_dancer", "speed", 0.02), requires=["horse_speed"]),
        N("rotation_rate_2", "GOLD_INGOT", "Natural Rotation", "Rotação Natural", "Rotación Natural", A("passive", "rotation-per-block", 0.15), requires=["rotation_rate"]),
        N("health", "APPLE", "Joestar Blood", "Sangue Joestar", "Sangre Joestar", S("max-health", 1)),
        N("armor", "LEATHER_CHESTPLATE", "Riding Gear", "Equipamento de Montaria", "Equipo de Montar", S("armor", 1)),
        N("knockback", "ANVIL", "Steady Seat", "Sela Firme", "Silla Firme", S("knockback-resistance", 0.1)),
        N("slow_dancer_bond", "DIAMOND_HORSE_ARMOR", "Slow Dancer", "Slow Dancer", "Slow Dancer", A("slow_dancer", "speed", 0.05), A("slow_dancer", "health", 15), A("passive", "mounted-bonus", 0.1)),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
AB = {"en": {"nail_shot": "Nail Shot", "golden_hole": "Golden Hole", "wormhole": "Wormhole", "slow_dancer": "Slow Dancer", "infinite_rotation": "Infinite Rotation"},
      "pt": {"nail_shot": "Tiro de Unha", "golden_hole": "Buraco Dourado", "wormhole": "Buraco de Minhoca", "slow_dancer": "Slow Dancer", "infinite_rotation": "Rotação Infinita"},
      "es": {"nail_shot": "Disparo de Uña", "golden_hole": "Agujero Dorado", "wormhole": "Agujero de Gusano", "slow_dancer": "Slow Dancer", "infinite_rotation": "Rotación Infinita"}}
LANG = {
    "en": {"name": "Tusk (Johnny)", "summary": "<gray>Spinning nails, four Acts and the Infinite Rotation from horseback.", "abilities": names(AB["en"]),
           "shout": {"golden": "<gold><bold>Golden nail!", "act4": "<gold><bold>Tusk Act 4!", "kill": "<aqua>I'm going to walk again."},
           "hud": "<light_purple>Act <act></light_purple> <dark_gray>·</dark_gray> <white><ammo>/<max></white> <gray>nails <dark_gray>·</dark_gray> <gold>⟳ <rotation>%",
           "horse": "<aqua>Slow Dancer", "no-nails": "<red>Out of nails.", "need-act": "<red>Tusk hasn't reached that Act yet.", "need-rotation": "<red>The Golden Rotation isn't full.",
           "need-horse": "<red>You need to be on Slow Dancer.", "no-room": "<red>No room ahead.",
           "descriptions": {"act_2": "Unlocks Golden Hole.", "act_3": "Unlocks Wormhole.", "act_4": "Unlocks the Infinite Rotation.",
                            "golden_nails": "Golden nails hit far harder and the Infinite Rotation lasts longer.", "walk_again": "You no longer crawl off the horse.",
                            "slow_dancer_bond": "Slow Dancer is faster and tougher, and you hit harder while riding."}},
    "pt": {"name": "Tusk (Johnny)", "summary": "<gray>Unhas giratórias, quatro Atos e a Rotação Infinita a cavalo.", "abilities": names(AB["pt"]),
           "shout": {"golden": "<gold><bold>Unha dourada!", "act4": "<gold><bold>Tusk Ato 4!", "kill": "<aqua>Eu vou andar de novo."},
           "hud": "<light_purple>Ato <act></light_purple> <dark_gray>·</dark_gray> <white><ammo>/<max></white> <gray>unhas <dark_gray>·</dark_gray> <gold>⟳ <rotation>%",
           "horse": "<aqua>Slow Dancer", "no-nails": "<red>Sem unhas.", "need-act": "<red>O Tusk ainda não chegou nesse Ato.", "need-rotation": "<red>A Rotação Dourada não está cheia.",
           "need-horse": "<red>Você precisa estar no Slow Dancer.", "no-room": "<red>Sem espaço na frente.",
           "descriptions": {"act_2": "Libera o Buraco Dourado.", "act_3": "Libera o Buraco de Minhoca.", "act_4": "Libera a Rotação Infinita.",
                            "golden_nails": "As unhas douradas batem bem mais forte e a Rotação Infinita dura mais.", "walk_again": "Você não rasteja mais fora do cavalo.",
                            "slow_dancer_bond": "O Slow Dancer fica mais rápido e resistente, e você bate mais forte montado."}},
    "es": {"name": "Tusk (Johnny)", "summary": "<gray>Uñas giratorias, cuatro Actos y la Rotación Infinita a caballo.", "abilities": names(AB["es"]),
           "shout": {"golden": "<gold><bold>¡Uña dorada!", "act4": "<gold><bold>¡Tusk Acto 4!", "kill": "<aqua>Voy a volver a caminar."},
           "hud": "<light_purple>Acto <act></light_purple> <dark_gray>·</dark_gray> <white><ammo>/<max></white> <gray>uñas <dark_gray>·</dark_gray> <gold>⟳ <rotation>%",
           "horse": "<aqua>Slow Dancer", "no-nails": "<red>Sin uñas.", "need-act": "<red>Tusk aún no ha llegado a ese Acto.", "need-rotation": "<red>La Rotación Dorada no está llena.",
           "need-horse": "<red>Tienes que estar sobre Slow Dancer.", "no-room": "<red>No hay espacio delante.",
           "descriptions": {"act_2": "Desbloquea el Agujero Dorado.", "act_3": "Desbloquea el Agujero de Gusano.", "act_4": "Desbloquea la Rotación Infinita.",
                            "golden_nails": "Las uñas doradas golpean mucho más y la Rotación Infinita dura más.", "walk_again": "Ya no te arrastras fuera del caballo.",
                            "slow_dancer_bond": "Slow Dancer es más rápido y resistente, y golpeas más fuerte montado."}},
}
PARAMS = {
    "en": {"nails": "nails", "regrow": "nail regrow (s)", "mounted-bonus": "damage while riding", "crawl": "slow off the horse"},
    "pt": {"nails": "unhas", "regrow": "recrescer unha (s)", "mounted-bonus": "dano montado", "crawl": "lentidão fora do cavalo"},
    "es": {"nails": "uñas", "regrow": "regenerar uña (s)", "mounted-bonus": "daño montado", "crawl": "lentitud fuera del caballo"},
}
