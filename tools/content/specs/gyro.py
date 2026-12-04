ID = "gyro"
HEADER = "# Gyro Zeppeli. Steel balls with the Spin, Zeppeli medicine and Valkyrie. Riding fills the Golden Rotation (rotation-per-block); a full meter makes the next ball golden."
ABILITIES = """
passive: { rotation-per-block: 0.6 }
steel_ball: { cooldown: 3.0, speed: 1.4, damage: 4.5, golden-multiplier: 2.0, spin: 1.5, slow: 0.3, golden-stun: 1.0 }
spin_heal: { cooldown: 14.0, range: 6, heal: 6.0 }
spin_shield: { cooldown: 12.0, radius: 3.5, duration: 3 }
valkyrie: { cooldown: 5.0, speed: 0.3, jump: 0.8, health: 30, respawn: 60 }
ball_breaker: { cooldown: 90.0, range: 20, damage: 16.0, aging: 8 }
"""
STATS = "[{ stat: max-health, add: 1 }]"
BRANCHES = [
    ("steel_ball", "SLIME_BALL", {"en": "Steel Ball", "pt": "Steel Ball", "es": "Steel Ball"}),
    ("medicine", "GLISTERING_MELON_SLICE", {"en": "Zeppeli Medicine", "pt": "Medicina Zeppeli", "es": "Medicina Zeppeli"}),
    ("valkyrie", "SADDLE", {"en": "Valkyrie", "pt": "Valkyrie", "es": "Valkyrie"}),
]
NODES = {
    "steel_ball": [
        N("ball_damage", "SLIME_BALL", "Heavier Ball", "Bola Mais Pesada", "Bola Más Pesada", A("steel_ball", "damage", 0.6), max=3),
        N("ball_speed", "ARROW", "Faster Throw", "Arremesso Rápido", "Lanzamiento Rápido", P("steel_ball", "speed", 15)),
        N("ball_spin", "CLOCK", "Longer Spin", "Giro Mais Longo", "Giro Más Largo", A("steel_ball", "spin", 0.5)),
        N("ball_cooldown", "COMPASS", "Second Ball", "Segunda Bola", "Segunda Bola", A("steel_ball", "cooldown", -0.4)),
        N("ball_slow", "COBWEB", "Dizzy", "Tonto", "Mareado", A("steel_ball", "slow", 0.1)),
        N("golden_multiplier", "GOLD_INGOT", "Golden Ratio", "Proporção Áurea", "Proporción Áurea", A("steel_ball", "golden-multiplier", 0.4)),
        N("golden_stun", "GOLD_BLOCK", "Golden Stun", "Atordoamento Dourado", "Aturdimiento Dorado", A("steel_ball", "golden-stun", 0.3)),
        N("ball_damage_2", "EMERALD", "Steel Ball Run", "Steel Ball Run", "Steel Ball Run", A("steel_ball", "damage", 0.6), requires=["ball_damage"]),
        N("breaker_damage", "NETHER_STAR", "Breaker", "Quebrador", "Rompedor", A("ball_breaker", "damage", 2)),
        N("breaker_aging", "BONE", "Aging Wave", "Onda de Envelhecimento", "Onda de Envejecimiento", A("ball_breaker", "aging", 2)),
        N("breaker_cooldown", "RECOVERY_COMPASS", "Again, Ball Breaker", "De Novo, Ball Breaker", "Otra Vez, Ball Breaker", A("ball_breaker", "cooldown", -10)),
        N("attack_damage", "NETHERITE_SCRAP", "Executioner Family", "Família de Carrascos", "Familia de Verdugos", S("attack-damage", 0.5)),
        N("perfect_rotation", "GOLDEN_APPLE", "Perfect Rotation", "Rotação Perfeita", "Rotación Perfecta"),
    ],
    "medicine": [
        N("heal_amount", "GLISTERING_MELON_SLICE", "Steady Hands", "Mãos Firmes", "Manos Firmes", A("spin_heal", "heal", 1.5), max=3),
        N("heal_cooldown", "CLOCK", "House Call", "Visita Médica", "Visita Médica", A("spin_heal", "cooldown", -2)),
        N("heal_range", "SPYGLASS", "Long Reach", "Alcance Longo", "Alcance Largo", A("spin_heal", "range", 2)),
        N("shield_duration", "SHIELD", "Spinning Guard", "Guarda Giratória", "Guardia Giratoria", A("spin_shield", "duration", 1)),
        N("shield_radius", "IRON_BARS", "Wide Guard", "Guarda Larga", "Guardia Ancha", A("spin_shield", "radius", 0.7)),
        N("shield_cooldown", "COMPASS", "Ready Ball", "Bola Pronta", "Bola Lista", A("spin_shield", "cooldown", -2)),
        N("health", "APPLE", "Doctor's Son", "Filho de Médico", "Hijo de Médico", S("max-health", 1)),
        N("heal_amount_2", "GOLDEN_CARROT", "Spin Surgery", "Cirurgia de Spin", "Cirugía de Spin", A("spin_heal", "heal", 1.5), requires=["heal_amount"]),
        N("tenacity", "OBSIDIAN", "Pizza Mozzarella", "Pizza Mozzarella", "Pizza Mozzarella", S("tenacity", 0.1)),
        N("armor", "LEATHER_CHESTPLATE", "Riding Gear", "Equipamento de Montaria", "Equipo de Montar", S("armor", 1)),
        N("cooldowns", "AMETHYST_SHARD", "Practice", "Prática", "Práctica", S("cooldown-reduction", 3)),
        N("health_2", "GOLDEN_APPLE", "Hardy", "Resistente", "Resistente", S("max-health", 1), requires=["health"]),
        N("zeppeli_medicine", "TOTEM_OF_UNDYING", "Zeppeli Medicine", "Medicina Zeppeli", "Medicina Zeppeli", A("spin_heal", "heal", 4), A("spin_heal", "cooldown", -3)),
    ],
    "valkyrie": [
        N("horse_speed", "SADDLE", "Fast Horse", "Cavalo Rápido", "Caballo Rápido", A("valkyrie", "speed", 0.02), max=3),
        N("horse_jump", "RABBIT_FOOT", "High Jump", "Salto Alto", "Salto Alto", A("valkyrie", "jump", 0.1)),
        N("horse_health", "HAY_BLOCK", "Sturdy Horse", "Cavalo Forte", "Caballo Fuerte", A("valkyrie", "health", 6)),
        N("horse_respawn", "CLOCK", "Loyal Horse", "Cavalo Leal", "Caballo Leal", A("valkyrie", "respawn", -15)),
        N("rotation_rate", "GOLD_NUGGET", "Rider's Rhythm", "Ritmo do Cavaleiro", "Ritmo del Jinete", A("passive", "rotation-per-block", 0.15)),
        N("speed", "LEATHER_BOOTS", "Sure Footed", "Passo Firme", "Paso Firme", S("movement-speed", 3)),
        N("knockback", "ANVIL", "Steady Seat", "Sela Firme", "Silla Firme", S("knockback-resistance", 0.1)),
        N("horse_speed_2", "IRON_HORSE_ARMOR", "Race Horse", "Cavalo de Corrida", "Caballo de Carreras", A("valkyrie", "speed", 0.02), requires=["horse_speed"]),
        N("rotation_rate_2", "GOLD_INGOT", "Natural Rotation", "Rotação Natural", "Rotación Natural", A("passive", "rotation-per-block", 0.15), requires=["rotation_rate"]),
        N("horse_health_2", "GOLDEN_CARROT", "Well Fed", "Bem Alimentado", "Bien Alimentado", A("valkyrie", "health", 6), requires=["horse_health"]),
        N("attack_speed", "GOLDEN_AXE", "Quick Draw", "Saque Rápido", "Desenfunde Rápido", S("attack-speed", 0.1)),
        N("tenacity_2", "CRYING_OBSIDIAN", "Gyro's Pride", "Orgulho do Gyro", "Orgullo de Gyro", S("tenacity", 0.1)),
        N("steel_ball_run", "DIAMOND_HORSE_ARMOR", "Steel Ball Run", "Steel Ball Run", "Steel Ball Run", A("valkyrie", "speed", 0.05), A("passive", "rotation-per-block", 0.4)),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
AB = {"en": {"steel_ball": "Steel Ball", "spin_heal": "Spin Heal", "spin_shield": "Spin Shield", "valkyrie": "Valkyrie", "ball_breaker": "Ball Breaker"},
      "pt": {"steel_ball": "Steel Ball", "spin_heal": "Cura de Spin", "spin_shield": "Escudo de Spin", "valkyrie": "Valkyrie", "ball_breaker": "Ball Breaker"},
      "es": {"steel_ball": "Steel Ball", "spin_heal": "Curación de Spin", "spin_shield": "Escudo de Spin", "valkyrie": "Valkyrie", "ball_breaker": "Ball Breaker"}}
LANG = {
    "en": {"name": "Gyro Zeppeli", "summary": "<gray>Steel balls with the Spin. Ride to fill the Golden Rotation.", "abilities": names(AB["en"]),
           "shout": {"golden": "<gold><bold>Golden Rotation!", "ball-breaker": "<gold><bold>BALL BREAKER!", "kill": "<green>Nyo-ho-ho!"},
           "hud": "<gold>⟳ <white><rotation>%", "horse": "<green>Valkyrie", "need-rotation": "<red>The Golden Rotation isn't full.", "need-horse": "<red>You need to be on Valkyrie.",
           "descriptions": {"perfect_rotation": "Ball Breaker no longer needs the horse.", "zeppeli_medicine": "Spin Heal heals much more and recharges faster.",
                            "steel_ball_run": "Valkyrie runs much faster and fills the Golden Rotation quicker."}},
    "pt": {"name": "Gyro Zeppeli", "summary": "<gray>Bolas de aço com o Spin. Cavalgue pra encher a Rotação Dourada.", "abilities": names(AB["pt"]),
           "shout": {"golden": "<gold><bold>Rotação Dourada!", "ball-breaker": "<gold><bold>BALL BREAKER!", "kill": "<green>Nyo-ho-ho!"},
           "hud": "<gold>⟳ <white><rotation>%", "horse": "<green>Valkyrie", "need-rotation": "<red>A Rotação Dourada não está cheia.", "need-horse": "<red>Você precisa estar na Valkyrie.",
           "descriptions": {"perfect_rotation": "O Ball Breaker não precisa mais do cavalo.", "zeppeli_medicine": "A Cura de Spin cura bem mais e recarrega mais rápido.",
                            "steel_ball_run": "A Valkyrie corre bem mais e enche a Rotação Dourada mais rápido."}},
    "es": {"name": "Gyro Zeppeli", "summary": "<gray>Bolas de acero con el Spin. Cabalga para llenar la Rotación Dorada.", "abilities": names(AB["es"]),
           "shout": {"golden": "<gold><bold>¡Rotación Dorada!", "ball-breaker": "<gold><bold>¡BALL BREAKER!", "kill": "<green>¡Nyo-ho-ho!"},
           "hud": "<gold>⟳ <white><rotation>%", "horse": "<green>Valkyrie", "need-rotation": "<red>La Rotación Dorada no está llena.", "need-horse": "<red>Tienes que estar sobre Valkyrie.",
           "descriptions": {"perfect_rotation": "Ball Breaker ya no necesita el caballo.", "zeppeli_medicine": "La Curación de Spin cura mucho más y se recarga antes.",
                            "steel_ball_run": "Valkyrie corre mucho más y llena la Rotación Dorada más rápido."}},
}
PARAMS = {
    "en": {"rotation-per-block": "rotation per block", "golden-multiplier": "golden multiplier", "spin": "spin (s)", "golden-stun": "golden stun (s)", "heal": "heal", "jump": "jump", "health": "health", "respawn": "respawn (s)", "aging": "aging (s)"},
    "pt": {"rotation-per-block": "rotação por bloco", "golden-multiplier": "multiplicador dourado", "spin": "giro (s)", "golden-stun": "atordoamento dourado (s)", "heal": "cura", "jump": "pulo", "health": "vida", "respawn": "volta (s)", "aging": "envelhecimento (s)"},
    "es": {"rotation-per-block": "rotación por bloque", "golden-multiplier": "multiplicador dorado", "spin": "giro (s)", "golden-stun": "aturdimiento dorado (s)", "heal": "curación", "jump": "salto", "health": "vida", "respawn": "regreso (s)", "aging": "envejecimiento (s)"},
}
