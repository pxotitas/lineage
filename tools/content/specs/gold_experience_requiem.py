ID = "gold_experience_requiem"
HEADER = "# Gold Experience Requiem (Giorno Giovanna). Unlocked by using a Stand Arrow as Gold Experience at level 40 (recipe in config.yml). life_overload only feeds the Life Overdrive keystone."
ABILITIES = """
passive: { kill-heal: 3.0, projectile: 1.15 }
muda_muda: { cooldown: 6.0, duration: 1.6, interval-ticks: 3, range: 3.4, damage: 1.6, finisher-knockback: 1.2 }
life_giving: { cooldown: 9.0, range: 14, lifetime: 14, count: 1, reflect: 1.3, lifesteal: 0.0 }
life_overload: { slow: 0.5, duration: 3, delayed: 6.0 }
scorpion: { cooldown: 10.0, speed: 1.4, flight: 1.5, damage: 5.0, poison: 4, poison-level: 1 }
requiem_counter: { cooldown: 14.0, window: 1.0, reflect: 1.5 }
return_to_zero: { cooldown: 110.0, radius: 12, duration: 8, rewind: 2.0, loop: 4.0 }
"""
STATS = "[{ stat: max-health, add: 4 }]"
BRANCHES = [
    ("requiem", "GOLD_BLOCK", {"en": "Requiem", "pt": "Requiem", "es": "Requiem"}),
    ("life", "TURTLE_EGG", {"en": "Life", "pt": "Vida", "es": "Vida"}),
    ("zero", "ECHO_SHARD", {"en": "Zero", "pt": "Zero", "es": "Cero"}),
]
NODES = {
    "requiem": [
        N("muda_damage", "GOLD_INGOT", "MUDA MUDA", "MUDA MUDA", "MUDA MUDA", A("muda_muda", "damage", 0.15), max=3),
        N("muda_duration", "CLOCK", "Longer Rush", "Rajada Mais Longa", "Ráfaga Más Larga", A("muda_muda", "duration", 0.3)),
        N("muda_range", "STICK", "Long Arms", "Braços Longos", "Brazos Largos", A("muda_muda", "range", 0.4)),
        N("muda_cooldown", "COMPASS", "Useless!", "Inútil!", "¡Inútil!", A("muda_muda", "cooldown", -0.8)),
        N("counter_window", "SHIELD", "Wider Window", "Janela Maior", "Ventana Mayor", A("requiem_counter", "window", 0.25)),
        N("counter_reflect", "CACTUS", "Returned Twice Over", "Devolvido em Dobro", "Devuelto al Doble", A("requiem_counter", "reflect", 0.25)),
        N("counter_cooldown", "CLOCK", "Ready Again", "Pronto de Novo", "Listo de Nuevo", A("requiem_counter", "cooldown", -2)),
        N("muda_damage_2", "GOLD_BLOCK", "Requiem Fists", "Punhos do Requiem", "Puños del Requiem", A("muda_muda", "damage", 0.15), requires=["muda_damage"]),
        N("overload_damage", "GLOWSTONE_DUST", "Delayed Pain", "Dor Atrasada", "Dolor Retrasado", A("life_overload", "delayed", 1.0)),
        N("muda_knockback", "PISTON", "Final Blow", "Golpe Final", "Golpe Final", A("muda_muda", "finisher-knockback", 0.3)),
        N("suit", "LEATHER_CHESTPLATE", "Gang-Star Suit", "Terno de Gang-Star", "Traje de Gang-Star", S("armor", 1)),
        N("resolve", "ANVIL", "Resolve", "Determinação", "Determinación", S("knockback-resistance", 0.1)),
        N("overdrive", "NETHER_STAR", "Life Overdrive", "Vida em Excesso", "Vida en Exceso", A("muda_muda", "cooldown", 1.5), cost=3),
    ],
    "life": [
        N("life_lifetime", "TURTLE_EGG", "Long Life", "Vida Longa", "Vida Larga", A("life_giving", "lifetime", 3), max=3),
        N("life_reflect", "CACTUS", "Sharp Reflex", "Reflexo Afiado", "Reflejo Afilado", A("life_giving", "reflect", 0.2)),
        N("life_range", "SPYGLASS", "Far Reach", "Longo Alcance", "Largo Alcance", A("life_giving", "range", 3)),
        N("life_cooldown", "COMPASS", "Quick Life", "Vida Rápida", "Vida Rápida", A("life_giving", "cooldown", -1.5)),
        N("scorpion_damage", "SPIDER_EYE", "Venom", "Veneno", "Veneno", A("scorpion", "damage", 1.0)),
        N("scorpion_poison", "FERMENTED_SPIDER_EYE", "Lasting Venom", "Veneno Duradouro", "Veneno Duradero", A("scorpion", "poison", 1)),
        N("scorpion_cooldown", "CLOCK", "Nest", "Ninho", "Nido", A("scorpion", "cooldown", -1.5)),
        N("life_reflect_2", "SWEET_BERRIES", "Thorns of Life", "Espinhos da Vida", "Espinas de la Vida", A("life_giving", "reflect", 0.2), requires=["life_reflect"]),
        N("life_count", "FROGSPAWN", "Two Lives", "Duas Vidas", "Dos Vidas", A("life_giving", "count", 1), cost=2),
        N("scorpion_damage_2", "POISONOUS_POTATO", "Deadly Sting", "Ferrão Mortal", "Aguijón Mortal", A("scorpion", "damage", 1.0), requires=["scorpion_damage"]),
        N("kill_heal", "APPLE", "Life Flows Back", "A Vida Volta", "La Vida Vuelve", A("passive", "kill-heal", 1.0)),
        N("vitality", "TOTEM_OF_UNDYING", "Vitality", "Vitalidade", "Vitalidad", S("max-health", 1)),
        N("ladybug", "NETHER_STAR", "Ladybug Brooch", "Broche de Joaninha", "Broche de Mariquita", A("life_giving", "lifesteal", 0.5), cost=3),
    ],
    "zero": [
        N("zero_duration", "ECHO_SHARD", "Longer Zero", "Zero Mais Longo", "Cero Más Largo", A("return_to_zero", "duration", 1), max=3),
        N("zero_radius", "ENDER_EYE", "Wider Zero", "Zero Maior", "Cero Mayor", A("return_to_zero", "radius", 2)),
        N("zero_rewind", "RECOVERY_COMPASS", "Back to the Start", "De Volta ao Início", "De Vuelta al Inicio", A("return_to_zero", "rewind", -0.3)),
        N("zero_cooldown", "COMPASS", "Requiem", "Requiem", "Requiem", A("return_to_zero", "cooldown", -10)),
        N("zero_loop", "CLOCK", "Endless Death", "Morte Sem Fim", "Muerte Sin Fin", A("return_to_zero", "loop", 1)),
        N("projectile_guard", "SHIELD", "Bulletproof Skin", "Pele à Prova de Bala", "Piel Antibalas", A("passive", "projectile", -0.05)),
        N("naples", "LEATHER_BOOTS", "Naples Streets", "Ruas de Nápoles", "Calles de Nápoles", S("movement-speed", 3)),
        N("zero_duration_2", "SCULK_CATALYST", "Never Arrive", "Nunca Chegar", "Nunca Llegar", A("return_to_zero", "duration", 1), requires=["zero_duration"]),
        N("projectile_guard_2", "TURTLE_HELMET", "Hardened Life", "Vida Endurecida", "Vida Endurecida", A("passive", "projectile", -0.05), requires=["projectile_guard"]),
        N("passione", "GOLD_NUGGET", "Passione", "Passione", "Passione", S("cooldown-reduction", 3)),
        N("stubborn", "OBSIDIAN", "Stubborn", "Teimoso", "Terco", S("tenacity", 0.1)),
        N("heart", "GOLDEN_CARROT", "Golden Heart", "Coração de Ouro", "Corazón de Oro", S("max-health", 1)),
        N("truth", "NETHER_STAR", "The Truth", "A Verdade", "La Verdad", A("return_to_zero", "loop", 3), A("return_to_zero", "duration", 2), cost=3),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
AB = {"en": {"muda_muda": "MUDA MUDA", "life_giving": "Life Giving", "life_overload": "Life Overload", "scorpion": "Scorpion", "requiem_counter": "Requiem Counter", "return_to_zero": "Return to Zero"},
      "pt": {"muda_muda": "MUDA MUDA", "life_giving": "Dar Vida", "life_overload": "Sobrecarga de Vida", "scorpion": "Escorpião", "requiem_counter": "Contra-Ataque Requiem", "return_to_zero": "Retorno a Zero"},
      "es": {"muda_muda": "MUDA MUDA", "life_giving": "Dar Vida", "life_overload": "Sobrecarga de Vida", "scorpion": "Escorpión", "requiem_counter": "Contraataque Requiem", "return_to_zero": "Retorno a Cero"}}
LANG = {
    "en": {"name": "Gold Experience Requiem (Giorno)", "summary": "<gray>Gold Experience, awakened by the Arrow. Anyone who attacks you returns to zero.", "abilities": names(AB["en"]),
           "shout": {"muda": "<gold><bold>MUDA MUDA MUDA MUDA!", "zero": "<gold><bold>You will never arrive at the truth.", "counter": "<gold>Returned to zero.", "kill": "<gold>Arrivederci."},
           "arrow": {"name": "<gold>Stand Arrow", "lore": "<gray>Pierce yourself with it as Gold Experience (level 40) to awaken Requiem.",
                     "need-giorno": "<red>Only Gold Experience can be awakened by the Arrow.", "need-level": "<red>You need level <level> to awaken Requiem.",
                     "already": "<yellow>Requiem is already awakened.", "awakened": "<gold><bold>Gold Experience Requiem awakens!"},
           "descriptions": {"overdrive": "Every MUDA MUDA hit also overloads the target's senses, but it recharges slower.",
                            "ladybug": "Damage your creatures reflect also heals you for half of it.",
                            "truth": "Return to Zero lasts longer and its endless death loop lasts much longer."}},
    "pt": {"name": "Gold Experience Requiem (Giorno)", "summary": "<gray>O Gold Experience despertado pela Flecha. Quem te ataca volta a zero.", "abilities": names(AB["pt"]),
           "shout": {"muda": "<gold><bold>MUDA MUDA MUDA MUDA!", "zero": "<gold><bold>Você nunca vai chegar à verdade.", "counter": "<gold>De volta a zero.", "kill": "<gold>Arrivederci."},
           "arrow": {"name": "<gold>Flecha do Stand", "lore": "<gray>Use-a em si mesmo como Gold Experience (nível 40) pra despertar o Requiem.",
                     "need-giorno": "<red>Só o Gold Experience pode ser despertado pela Flecha.", "need-level": "<red>Você precisa do nível <level> pra despertar o Requiem.",
                     "already": "<yellow>O Requiem já foi despertado.", "awakened": "<gold><bold>O Gold Experience Requiem desperta!"},
           "descriptions": {"overdrive": "Cada soco do MUDA MUDA também sobrecarrega os sentidos do alvo, mas demora mais pra recarregar.",
                            "ladybug": "O dano que suas criaturas devolvem também te cura pela metade.",
                            "truth": "O Retorno a Zero dura mais e o loop da morte sem fim dura muito mais."}},
    "es": {"name": "Gold Experience Requiem (Giorno)", "summary": "<gray>Gold Experience despertado por la Flecha. Quien te ataca vuelve a cero.", "abilities": names(AB["es"]),
           "shout": {"muda": "<gold><bold>¡MUDA MUDA MUDA MUDA!", "zero": "<gold><bold>Nunca llegarás a la verdad.", "counter": "<gold>De vuelta a cero.", "kill": "<gold>Arrivederci."},
           "arrow": {"name": "<gold>Flecha de Stand", "lore": "<gray>Úsala en ti mismo como Gold Experience (nivel 40) para despertar el Requiem.",
                     "need-giorno": "<red>Solo Gold Experience puede ser despertado por la Flecha.", "need-level": "<red>Necesitas el nivel <level> para despertar el Requiem.",
                     "already": "<yellow>El Requiem ya está despertado.", "awakened": "<gold><bold>¡Gold Experience Requiem despierta!"},
           "descriptions": {"overdrive": "Cada golpe de MUDA MUDA también sobrecarga los sentidos del objetivo, pero tarda más en recargarse.",
                            "ladybug": "El daño que devuelven tus criaturas también te cura la mitad.",
                            "truth": "Retorno a Cero dura más y su bucle de muerte sin fin dura mucho más."}},
}
PARAMS = {
    "en": {"poison": "poison (s)", "poison-level": "poison level", "window": "window (s)", "rewind": "rewind every (s)", "loop": "death loop (s)"},
    "pt": {"poison": "veneno (s)", "poison-level": "nível do veneno", "window": "janela (s)", "rewind": "volta a cada (s)", "loop": "loop da morte (s)"},
    "es": {"poison": "veneno (s)", "poison-level": "nivel del veneno", "window": "ventana (s)", "rewind": "retroceso cada (s)", "loop": "bucle de muerte (s)"},
}
