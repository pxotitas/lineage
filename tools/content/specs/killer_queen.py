ID = "killer_queen"
HEADER = "# Killer Queen (Yoshikage Kira). Touch something to make it the First Bomb, then detonate. Explosions never break blocks and never hurt Kira."
ABILITIES = """
passive: { hunt: 1.0, blast-bonus: 0.0 }
first_bomb: { cooldown: 3.0, reach: 4 }
detonate: { cooldown: 6.0, radius: 3.5, damage: 9.0, max-distance: 60 }
sheer_heart_attack: { cooldown: 18.0, range: 20, speed: 0.5, lifetime: 8, homing: 0.2, radius: 3, damage: 7.0 }
coin_bomb: { cooldown: 10.0, speed: 1.2, radius: 2.5, damage: 5.0 }
bites_the_dust: { cooldown: 100.0, duration: 10, radius: 3, damage: 8.0 }
"""
STATS = "[{ stat: max-health, add: 1 }]"
BRANCHES = [
    ("bombs", "TNT", {"en": "Bombs", "pt": "Bombas", "es": "Bombas"}),
    ("sheer_heart", "TNT_MINECART", {"en": "Sheer Heart Attack", "pt": "Sheer Heart Attack", "es": "Sheer Heart Attack"}),
    ("quiet_life", "CLOCK", {"en": "Quiet Life", "pt": "Vida Tranquila", "es": "Vida Tranquila"}),
]
NODES = {
    "bombs": [
        N("detonate_damage", "TNT", "Bigger Boom", "Explosão Maior", "Explosión Mayor", A("detonate", "damage", 1.2), max=3),
        N("detonate_radius", "FIRE_CHARGE", "Wide Blast", "Explosão Larga", "Explosión Amplia", A("detonate", "radius", 0.5)),
        N("touch_reach", "STICK", "Long Touch", "Toque Longo", "Toque Largo", A("first_bomb", "reach", 1)),
        N("detonate_cooldown", "LEVER", "Quick Click", "Clique Rápido", "Clic Rápido", A("detonate", "cooldown", -1)),
        N("blast_bonus", "GUNPOWDER", "Primed", "Engatilhado", "Cebado", A("passive", "blast-bonus", 0.1)),
        N("coin_damage", "GOLD_NUGGET", "Heavy Coin", "Moeda Pesada", "Moneda Pesada", A("coin_bomb", "damage", 1)),
        N("coin_cooldown", "CLOCK", "Loose Change", "Trocados", "Calderilla", A("coin_bomb", "cooldown", -1.5)),
        N("detonate_damage_2", "TNT_MINECART", "First Bomb", "Primeira Bomba", "Primera Bomba", A("detonate", "damage", 1.2), requires=["detonate_damage"]),
        N("coin_radius", "GOLD_INGOT", "Coin Blast", "Explosão da Moeda", "Explosión de Moneda", A("coin_bomb", "radius", 0.5)),
        N("max_distance", "SPYGLASS", "Remote", "Remoto", "Remoto", A("detonate", "max-distance", 20)),
        N("attack_damage", "NETHERITE_SCRAP", "Killer Hands", "Mãos Assassinas", "Manos Asesinas", S("attack-damage", 0.5)),
        N("cooldowns", "AMETHYST_SHARD", "Methodical", "Metódico", "Metódico", S("cooldown-reduction", 3)),
        N("deadly_queen", "NETHER_STAR", "Deadly Queen", "Deadly Queen", "Deadly Queen", A("passive", "blast-bonus", 0.3)),
    ],
    "sheer_heart": [
        N("sheer_damage", "TNT_MINECART", "Look Over Here", "Olha Aqui", "Mira Aquí", A("sheer_heart_attack", "damage", 1), max=3),
        N("sheer_speed", "MINECART", "Faster Tank", "Tanque Mais Rápido", "Tanque Más Rápido", P("sheer_heart_attack", "speed", 20)),
        N("sheer_homing", "COMPASS", "Heat Seeker", "Caçador de Calor", "Buscador de Calor", A("sheer_heart_attack", "homing", 0.08)),
        N("sheer_cooldown", "CLOCK", "Rebuilt", "Reconstruído", "Reconstruido", A("sheer_heart_attack", "cooldown", -2)),
        N("sheer_lifetime", "REDSTONE_TORCH", "Relentless", "Implacável", "Implacable", A("sheer_heart_attack", "lifetime", 3)),
        N("sheer_radius", "FIRE_CHARGE", "Bigger Tank", "Tanque Maior", "Tanque Más Grande", A("sheer_heart_attack", "radius", 0.5)),
        N("sheer_range", "SPYGLASS", "Long Hunt", "Caça Longa", "Caza Larga", A("sheer_heart_attack", "range", 6)),
        N("sheer_damage_2", "MAGMA_BLOCK", "Unstoppable", "Imparável", "Imparable", A("sheer_heart_attack", "damage", 1), requires=["sheer_damage"]),
        N("health", "APPLE", "Careful Man", "Homem Cuidadoso", "Hombre Cuidadoso", S("max-health", 1)),
        N("armor", "IRON_CHESTPLATE", "Fine Suit", "Terno Fino", "Traje Fino", S("armor", 1)),
        N("tenacity", "OBSIDIAN", "Calm Pulse", "Pulso Calmo", "Pulso Tranquilo", S("tenacity", 0.1)),
        N("speed", "LEATHER_BOOTS", "Office Walk", "Andar de Escritório", "Paso de Oficina", S("movement-speed", 3)),
        N("quiet_life", "OXEYE_DAISY", "A Quiet Life", "Uma Vida Tranquila", "Una Vida Tranquila"),
    ],
    "quiet_life": [
        N("bites_duration", "CLOCK", "Longer Loop", "Ciclo Mais Longo", "Ciclo Más Largo", A("bites_the_dust", "duration", 2), max=3),
        N("bites_damage", "TNT", "Bites the Dust", "Bites the Dust", "Bites the Dust", A("bites_the_dust", "damage", 1.5)),
        N("bites_cooldown", "RECOVERY_COMPASS", "Again and Again", "De Novo e de Novo", "Una y Otra Vez", A("bites_the_dust", "cooldown", -10)),
        N("bites_radius", "FIRE_CHARGE", "Wide Loop", "Ciclo Largo", "Ciclo Amplio", A("bites_the_dust", "radius", 0.5)),
        N("hunt", "CROSSBOW", "Hand Collector", "Colecionador de Mãos", "Coleccionista de Manos", A("passive", "hunt", 0.25)),
        N("health_2", "GOLDEN_APPLE", "Sleep Eight Hours", "Dormir Oito Horas", "Dormir Ocho Horas", S("max-health", 1)),
        N("knockback", "ANVIL", "Composed", "Composto", "Compuesto", S("knockback-resistance", 0.1)),
        N("bites_damage_2", "TNT_MINECART", "No One Escapes", "Ninguém Escapa", "Nadie Escapa", A("bites_the_dust", "damage", 1.5), requires=["bites_damage"]),
        N("attack_speed", "GOLDEN_AXE", "Steady Hands", "Mãos Firmes", "Manos Firmes", S("attack-speed", 0.1)),
        N("armor_2", "CHAINMAIL_CHESTPLATE", "Plaid Tie", "Gravata Xadrez", "Corbata a Cuadros", S("armor", 1)),
        N("tenacity_2", "CRYING_OBSIDIAN", "Unbothered", "Imperturbável", "Imperturbable", S("tenacity", 0.1), requires=["tenacity"]),
        N("speed_2", "FEATHER", "Slip Away", "Escapulir", "Escabullirse", S("movement-speed", 3)),
        N("another_one", "BELL", "Another One Bites the Dust", "Another One Bites the Dust", "Another One Bites the Dust"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
AB = {"en": {"first_bomb": "First Bomb", "detonate": "Detonate", "sheer_heart_attack": "Sheer Heart Attack", "coin_bomb": "Coin Bomb", "bites_the_dust": "Bites the Dust"},
      "pt": {"first_bomb": "Primeira Bomba", "detonate": "Detonar", "sheer_heart_attack": "Sheer Heart Attack", "coin_bomb": "Moeda-Bomba", "bites_the_dust": "Bites the Dust"},
      "es": {"first_bomb": "Primera Bomba", "detonate": "Detonar", "sheer_heart_attack": "Sheer Heart Attack", "coin_bomb": "Moneda Bomba", "bites_the_dust": "Bites the Dust"}}
LANG = {
    "en": {"name": "Killer Queen (Kira)", "summary": "<gray>Turn anything into a bomb. A predator who just wants a quiet life.", "abilities": names(AB["en"]),
           "shout": {"touched": "<light_purple>Killer Queen has already touched it.", "click": "<light_purple><bold>*click*", "sheer": "<light_purple>Look over here!",
                     "bites": "<light_purple><bold>Bites the Dust.", "loop": "<light_purple>Time loops back.", "kill": "<light_purple>I just want to live a quiet life."},
           "hud-bomb": "<light_purple>💣", "hud-dust": "<light_purple>Bites the Dust",
           "no-bomb": "<red>No bomb set.", "too-far": "<red>The bomb is too far away.",
           "descriptions": {"deadly_queen": "Every explosion hits a lot harder.", "quiet_life": "After a while without taking damage, you slowly heal.",
                            "another_one": "Marked enemies explode a second time."}},
    "pt": {"name": "Killer Queen (Kira)", "summary": "<gray>Transforme qualquer coisa em bomba. Um predador que só quer uma vida tranquila.", "abilities": names(AB["pt"]),
           "shout": {"touched": "<light_purple>O Killer Queen já tocou nisso.", "click": "<light_purple><bold>*clique*", "sheer": "<light_purple>Olha aqui!",
                     "bites": "<light_purple><bold>Bites the Dust.", "loop": "<light_purple>O tempo volta.", "kill": "<light_purple>Eu só quero viver uma vida tranquila."},
           "hud-bomb": "<light_purple>💣", "hud-dust": "<light_purple>Bites the Dust",
           "no-bomb": "<red>Nenhuma bomba armada.", "too-far": "<red>A bomba está longe demais.",
           "descriptions": {"deadly_queen": "Toda explosão bate bem mais forte.", "quiet_life": "Depois de um tempo sem levar dano, você se cura devagar.",
                            "another_one": "Os inimigos marcados explodem uma segunda vez."}},
    "es": {"name": "Killer Queen (Kira)", "summary": "<gray>Convierte cualquier cosa en bomba. Un depredador que solo quiere una vida tranquila.", "abilities": names(AB["es"]),
           "shout": {"touched": "<light_purple>Killer Queen ya lo ha tocado.", "click": "<light_purple><bold>*clic*", "sheer": "<light_purple>¡Mira aquí!",
                     "bites": "<light_purple><bold>Bites the Dust.", "loop": "<light_purple>El tiempo vuelve atrás.", "kill": "<light_purple>Solo quiero vivir una vida tranquila."},
           "hud-bomb": "<light_purple>💣", "hud-dust": "<light_purple>Bites the Dust",
           "no-bomb": "<red>No hay bomba puesta.", "too-far": "<red>La bomba está demasiado lejos.",
           "descriptions": {"deadly_queen": "Cada explosión golpea mucho más fuerte.", "quiet_life": "Tras un rato sin recibir daño, te curas poco a poco.",
                            "another_one": "Los enemigos marcados explotan una segunda vez."}},
}
PARAMS = {
    "en": {"blast-bonus": "explosion bonus", "max-distance": "max bomb distance"},
    "pt": {"blast-bonus": "bônus de explosão", "max-distance": "distância máxima da bomba"},
    "es": {"blast-bonus": "bonus de explosión", "max-distance": "distancia máxima de la bomba"},
}
