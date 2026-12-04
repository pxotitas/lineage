ID = "crazy_diamond"
HEADER = "# Crazy Diamond (Josuke Higashikata). memory is how far back (seconds) Restore remembers broken blocks, capped at 15 minutes."
ABILITIES = """
passive: { fury-threshold: 0.3, fury-cooldown: 60, fury-duration: 5, fury-level: 0 }
dorarara: { cooldown: 7.0, duration: 1.5, interval-ticks: 3, range: 3.2, damage: 1.4, finisher-knockback: 1.1 }
restore: { cooldown: 20.0, radius: 8, memory: 600, max-blocks: 300, blocks-per-tick: 12, repair: 0.1 }
fragment: { cooldown: 12.0, count: 1, speed: 1.5, flight: 1.0, damage: 4.0, pull: 1.2, pull-speed: 0.9 }
fix: { cooldown: 15.0, reach: 5, heal: 6.0 }
angelo_rock: { cooldown: 90.0, range: 12, close: 0.5, root: 3.0, damage: 4.0, crush: 1.0 }
"""
STATS = "[{ stat: max-health, add: 2 }]"
BRANCHES = [
    ("diamond", "DIAMOND", {"en": "Diamond", "pt": "Diamante", "es": "Diamante"}),
    ("restoration", "AMETHYST_CLUSTER", {"en": "Restoration", "pt": "Restauração", "es": "Restauración"}),
    ("fragments", "PRISMARINE_SHARD", {"en": "Fragments", "pt": "Fragmentos", "es": "Fragmentos"}),
]
NODES = {
    "diamond": [
        N("dora_damage", "DIAMOND", "Harder Punches", "Socos Mais Fortes", "Golpes Más Fuertes", A("dorarara", "damage", 0.15), max=3),
        N("dora_duration", "CLOCK", "Longer Rush", "Rajada Mais Longa", "Ráfaga Más Larga", A("dorarara", "duration", 0.3)),
        N("dora_range", "STICK", "Long Reach", "Alcance Longo", "Alcance Largo", A("dorarara", "range", 0.4)),
        N("dora_cooldown", "COMPASS", "DORARARA", "DORARARA", "DORARARA", A("dorarara", "cooldown", -0.8)),
        N("dora_knockback", "PISTON", "Final Blow", "Golpe Final", "Golpe Final", A("dorarara", "finisher-knockback", 0.3)),
        N("fury_duration", "BLAZE_POWDER", "Don't Touch My Hair", "Não Mexe no Meu Cabelo", "No Toques Mi Pelo", A("passive", "fury-duration", 2)),
        N("fury_cooldown", "FLINT_AND_STEEL", "Short Fuse", "Pavio Curto", "Mecha Corta", A("passive", "fury-cooldown", -15)),
        N("dora_damage_2", "DIAMOND_BLOCK", "Diamond Fists", "Punhos de Diamante", "Puños de Diamante", A("dorarara", "damage", 0.15), requires=["dora_damage"]),
        N("fury_level", "NETHER_WART", "Pompadour Rage", "Fúria do Topete", "Furia del Tupé", A("passive", "fury-level", 1), cost=2),
        N("coat", "LEATHER_CHESTPLATE", "Delinquent's Coat", "Casaco de Delinquente", "Abrigo de Delincuente", S("armor", 1)),
        N("morioh_born", "APPLE", "Morioh Born", "Nascido em Morioh", "Nacido en Morioh", S("max-health", 1)),
        N("firm_stance", "ANVIL", "Firm Stance", "Postura Firme", "Postura Firme", S("knockback-resistance", 0.1)),
        N("unbreakable", "NETHER_STAR", "Diamond is Unbreakable", "Diamond is Unbreakable", "Diamond is Unbreakable", A("dorarara", "duration", 1), A("dorarara", "damage", 0.4), A("dorarara", "cooldown", 3)),
    ],
    "restoration": [
        N("restore_radius", "AMETHYST_SHARD", "Wider Repair", "Conserto Amplo", "Reparación Amplia", A("restore", "radius", 2), max=3),
        N("heal_power", "GLISTERING_MELON_SLICE", "Gentle Hands", "Mãos Gentis", "Manos Gentiles", A("fix", "heal", 1.5)),
        N("repair", "ANVIL", "Good as New", "Novo em Folha", "Como Nuevo", A("restore", "repair", 0.05)),
        N("memory", "WRITABLE_BOOK", "Long Memory", "Memória Longa", "Memoria Larga", A("restore", "memory", 150)),
        N("fix_cooldown", "COMPASS", "First Aid", "Primeiros Socorros", "Primeros Auxilios", A("fix", "cooldown", -2)),
        N("restore_cooldown", "CLOCK", "Rebuild", "Reconstruir", "Reconstruir", A("restore", "cooldown", -3)),
        N("fix_reach", "STICK", "Reaching Out", "Mão Estendida", "Mano Extendida", A("fix", "reach", 1.5)),
        N("restore_speed", "SUGAR", "Fast Rewind", "Rebobinar Rápido", "Rebobinado Rápido", A("restore", "blocks-per-tick", 6)),
        N("max_blocks", "BRICKS", "Whole Buildings", "Prédios Inteiros", "Edificios Enteros", A("restore", "max-blocks", 150)),
        N("heal_power_2", "GOLDEN_APPLE", "Crazy Diamond's Touch", "Toque do Crazy Diamond", "Toque de Crazy Diamond", A("fix", "heal", 1.5), requires=["heal_power"]),
        N("stubborn", "OBSIDIAN", "Stubborn", "Teimoso", "Terco", S("tenacity", 0.1)),
        N("kind_heart", "PINK_TULIP", "Kind Heart", "Coração Bondoso", "Corazón Bondadoso", S("max-health", 1)),
        N("diamond_heart", "DIAMOND_CHESTPLATE", "Diamond Heart", "Coração de Diamante", "Corazón de Diamante"),
    ],
    "fragments": [
        N("frag_damage", "PRISMARINE_SHARD", "Sharp Shards", "Cacos Afiados", "Fragmentos Afilados", A("fragment", "damage", 0.8), max=3),
        N("pull_time", "LEAD", "Long Pull", "Puxão Longo", "Tirón Largo", A("fragment", "pull", 0.4)),
        N("frag_speed", "FEATHER", "Fast Throw", "Arremesso Rápido", "Lanzamiento Rápido", P("fragment", "speed", 15)),
        N("frag_cooldown", "COMPASS", "Spare Pieces", "Peças Sobrando", "Piezas de Sobra", A("fragment", "cooldown", -1.5)),
        N("frag_count", "DIAMOND", "Many Pieces", "Muitos Pedaços", "Muchos Pedazos", A("fragment", "count", 1), cost=2),
        N("pull_speed", "FISHING_ROD", "Strong Pull", "Puxão Forte", "Tirón Fuerte", A("fragment", "pull-speed", 0.2)),
        N("rock_range", "SPYGLASS", "Long Arm", "Braço Longo", "Brazo Largo", A("angelo_rock", "range", 3)),
        N("rock_root", "STONE", "Hard Rock", "Rocha Dura", "Roca Dura", A("angelo_rock", "root", 0.5)),
        N("rock_crush", "COBBLESTONE", "Crushing Stone", "Pedra que Esmaga", "Piedra Aplastante", A("angelo_rock", "crush", 0.5)),
        N("rock_close", "SUGAR", "Quick Stone", "Pedra Rápida", "Piedra Rápida", A("angelo_rock", "close", -0.1)),
        N("rock_cooldown", "MOSSY_COBBLESTONE", "Angelo's Lesson", "Lição do Angelo", "Lección de Angelo", A("angelo_rock", "cooldown", -10)),
        N("morioh_streets", "LEATHER_BOOTS", "Morioh Streets", "Ruas de Morioh", "Calles de Morioh", S("movement-speed", 3)),
        N("back_home", "RED_BED", "Back Home", "Volta Pra Casa", "De Vuelta a Casa"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
AB = {"en": {"dorarara": "DORARARA", "restore": "Restore", "fragment": "Fragment", "fix": "Fix", "angelo_rock": "Angelo Rock"},
      "pt": {"dorarara": "DORARARA", "restore": "Restaurar", "fragment": "Fragmento", "fix": "Curar", "angelo_rock": "Pedra do Angelo"},
      "es": {"dorarara": "DORARARA", "restore": "Restaurar", "fragment": "Fragmento", "fix": "Curar", "angelo_rock": "Roca de Angelo"}}
LANG = {
    "en": {"name": "Crazy Diamond", "summary": "<gray>Fixes everything except Josuke himself: blocks, gear, friends, enemies into rocks.", "abilities": names(AB["en"]),
           "shout": {"dora": "<light_purple><bold>DORARARARARA!", "hair": "<red><bold>What did you say about my hair?!", "kill": "<light_purple>Crazy Diamond fixes everything... almost."},
           "nothing-to-restore": "<red>Nothing to restore nearby.", "not-himself": "<red>Crazy Diamond can't heal Josuke himself.",
           "descriptions": {"fury_level": "Pompadour rage gives Strength II instead of I.", "diamond_heart": "Fix also mends 25% of a player's armour durability.",
                            "back_home": "Fragments drag the target to you instead of to where you threw them.", "unbreakable": "DORARARA lasts a second longer and hits harder, but recharges slower."}},
    "pt": {"name": "Crazy Diamond", "summary": "<gray>Conserta tudo menos o próprio Josuke: blocos, equipamento, amigos, inimigos em pedra.", "abilities": names(AB["pt"]),
           "shout": {"dora": "<light_purple><bold>DORARARARARA!", "hair": "<red><bold>O que você falou do meu cabelo?!", "kill": "<light_purple>O Crazy Diamond conserta tudo... quase."},
           "nothing-to-restore": "<red>Nada pra restaurar por perto.", "not-himself": "<red>O Crazy Diamond não cura o próprio Josuke.",
           "descriptions": {"fury_level": "A fúria do topete dá Força II em vez de I.", "diamond_heart": "Curar também conserta 25% da durabilidade da armadura de um jogador.",
                            "back_home": "Os fragmentos arrastam o alvo até você em vez do ponto de onde você jogou.", "unbreakable": "O DORARARA dura um segundo a mais e bate mais forte, mas demora mais pra recarregar."}},
    "es": {"name": "Crazy Diamond", "summary": "<gray>Arregla todo menos al propio Josuke: bloques, equipo, amigos, enemigos en roca.", "abilities": names(AB["es"]),
           "shout": {"dora": "<light_purple><bold>¡DORARARARARA!", "hair": "<red><bold>¡¿Qué dijiste de mi pelo?!", "kill": "<light_purple>Crazy Diamond lo arregla todo... casi."},
           "nothing-to-restore": "<red>Nada que restaurar cerca.", "not-himself": "<red>Crazy Diamond no puede curar al propio Josuke.",
           "descriptions": {"fury_level": "La furia del tupé da Fuerza II en vez de I.", "diamond_heart": "Curar también repara el 25% de la durabilidad de la armadura de un jugador.",
                            "back_home": "Los fragmentos arrastran al objetivo hasta ti en vez de al punto desde donde lanzaste.", "unbreakable": "DORARARA dura un segundo más y golpea más fuerte, pero tarda más en recargarse."}},
}
PARAMS = {
    "en": {"fury-threshold": "rage threshold", "fury-cooldown": "rage cooldown (s)", "fury-duration": "rage duration (s)", "fury-level": "rage strength", "memory": "memory (s)", "max-blocks": "max blocks", "blocks-per-tick": "blocks per tick", "repair": "gear repair", "flight": "flight (s)", "pull": "pull (s)", "pull-speed": "pull speed", "close": "closing time (s)", "crush": "crush damage"},
    "pt": {"fury-threshold": "limite da fúria", "fury-cooldown": "recarga da fúria (s)", "fury-duration": "duração da fúria (s)", "fury-level": "força da fúria", "memory": "memória (s)", "max-blocks": "blocos máximos", "blocks-per-tick": "blocos por tick", "repair": "conserto do equipamento", "flight": "voo (s)", "pull": "puxão (s)", "pull-speed": "velocidade do puxão", "close": "tempo pra fechar (s)", "crush": "dano de esmagamento"},
    "es": {"fury-threshold": "umbral de furia", "fury-cooldown": "recarga de la furia (s)", "fury-duration": "duración de la furia (s)", "fury-level": "fuerza de la furia", "memory": "memoria (s)", "max-blocks": "bloques máximos", "blocks-per-tick": "bloques por tick", "repair": "reparación del equipo", "flight": "vuelo (s)", "pull": "tirón (s)", "pull-speed": "velocidad del tirón", "close": "tiempo de cierre (s)", "crush": "daño de aplastamiento"},
}
