ID = "gold_experience"
HEADER = "# Gold Experience (Giorno Giovanna). Gives life. Reaching level 40 lets a Stand Arrow (crafted, see config.yml) awaken Gold Experience Requiem."
ABILITIES = """
passive: { kill-heal: 2.0, projectile: 1.15, unlock-level: 40 }
muda_muda: { cooldown: 7.0, duration: 1.5, interval-ticks: 3, range: 3.2, damage: 1.3, finisher-knockback: 1.0 }
life_giving: { cooldown: 10.0, range: 12, lifetime: 12, count: 1, reflect: 1.0, lifesteal: 0.0 }
life_overload: { cooldown: 12.0, reach: 3.5, damage: 2.0, slow: 0.5, duration: 3, delayed: 5.0 }
body_parts: { cooldown: 16.0, reach: 6, heal: 6.0 }
golden_wind: { cooldown: 90.0, range: 16, radius: 5, root: 3.0, damage: 1.5, heal: 0.0 }
"""
STATS = "[{ stat: max-health, add: 2 }]"
BRANCHES = [
    ("muda", "GOLD_INGOT", {"en": "MUDA", "pt": "MUDA", "es": "MUDA"}),
    ("life", "TURTLE_EGG", {"en": "Life", "pt": "Vida", "es": "Vida"}),
    ("wind", "OAK_SAPLING", {"en": "Golden Wind", "pt": "Vento Dourado", "es": "Viento Dorado"}),
]
NODES = {
    "muda": [
        N("muda_damage", "GOLD_INGOT", "MUDA MUDA", "MUDA MUDA", "MUDA MUDA", A("muda_muda", "damage", 0.15), max=3),
        N("muda_duration", "CLOCK", "Longer Rush", "Rajada Mais Longa", "Ráfaga Más Larga", A("muda_muda", "duration", 0.3)),
        N("muda_range", "STICK", "Long Arms", "Braços Longos", "Brazos Largos", A("muda_muda", "range", 0.4)),
        N("muda_cooldown", "COMPASS", "Useless!", "Inútil!", "¡Inútil!", A("muda_muda", "cooldown", -0.8)),
        N("overload_damage", "GLOWSTONE_DUST", "Delayed Pain", "Dor Atrasada", "Dolor Retrasado", A("life_overload", "delayed", 1.0)),
        N("overload_slow", "COBWEB", "Slow Senses", "Sentidos Lentos", "Sentidos Lentos", A("life_overload", "slow", 0.08)),
        N("overload_cooldown", "CLOCK", "Overflowing Life", "Vida Transbordando", "Vida Desbordante", A("life_overload", "cooldown", -1.5)),
        N("muda_damage_2", "GOLD_BLOCK", "Golden Fists", "Punhos de Ouro", "Puños de Oro", A("muda_muda", "damage", 0.15), requires=["muda_damage"]),
        N("overload_duration", "SPIDER_EYE", "Endless Moment", "Momento Sem Fim", "Momento Sin Fin", A("life_overload", "duration", 0.5)),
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
        N("parts_heal", "GLISTERING_MELON_SLICE", "Spare Parts", "Peças de Reposição", "Piezas de Repuesto", A("body_parts", "heal", 1.5)),
        N("parts_reach", "STICK", "Reaching Hand", "Mão Estendida", "Mano Extendida", A("body_parts", "reach", 2)),
        N("parts_cooldown", "CLOCK", "Field Surgeon", "Cirurgião de Campo", "Cirujano de Campo", A("body_parts", "cooldown", -2)),
        N("life_reflect_2", "SWEET_BERRIES", "Thorns of Life", "Espinhos da Vida", "Espinas de la Vida", A("life_giving", "reflect", 0.2), requires=["life_reflect"]),
        N("life_count", "FROGSPAWN", "Two Lives", "Duas Vidas", "Dos Vidas", A("life_giving", "count", 1), cost=2),
        N("parts_heal_2", "GOLDEN_APPLE", "New Organs", "Órgãos Novos", "Órganos Nuevos", A("body_parts", "heal", 1.5), requires=["parts_heal"]),
        N("kill_heal", "APPLE", "Life Flows Back", "A Vida Volta", "La Vida Vuelve", A("passive", "kill-heal", 1.0)),
        N("vitality", "TOTEM_OF_UNDYING", "Vitality", "Vitalidade", "Vitalidad", S("max-health", 1)),
        N("ladybug", "NETHER_STAR", "Ladybug Brooch", "Broche de Joaninha", "Broche de Mariquita", A("life_giving", "lifesteal", 0.5), cost=3),
    ],
    "wind": [
        N("wind_radius", "OAK_SAPLING", "Wide Growth", "Crescimento Amplo", "Crecimiento Amplio", A("golden_wind", "radius", 1), max=3),
        N("wind_root", "VINE", "Deep Roots", "Raízes Fundas", "Raíces Profundas", A("golden_wind", "root", 0.5)),
        N("wind_damage", "SWEET_BERRIES", "Thorny Vines", "Vinhas com Espinhos", "Enredaderas con Espinas", A("golden_wind", "damage", 0.5)),
        N("wind_cooldown", "COMPASS", "Golden Wind", "Vento Dourado", "Viento Dorado", A("golden_wind", "cooldown", -8)),
        N("wind_range", "SPYGLASS", "Carried by the Wind", "Levado pelo Vento", "Llevado por el Viento", A("golden_wind", "range", 4)),
        N("projectile_guard", "SHIELD", "Bulletproof Skin", "Pele à Prova de Bala", "Piel Antibalas", A("passive", "projectile", -0.05)),
        N("naples", "LEATHER_BOOTS", "Naples Streets", "Ruas de Nápoles", "Calles de Nápoles", S("movement-speed", 3)),
        N("wind_radius_2", "AZALEA", "Garden", "Jardim", "Jardín", A("golden_wind", "radius", 1), requires=["wind_radius"]),
        N("projectile_guard_2", "TURTLE_HELMET", "Hardened Life", "Vida Endurecida", "Vida Endurecida", A("passive", "projectile", -0.05), requires=["projectile_guard"]),
        N("passione", "GOLD_NUGGET", "Passione", "Passione", "Passione", S("cooldown-reduction", 3)),
        N("stubborn", "OBSIDIAN", "Stubborn", "Teimoso", "Terco", S("tenacity", 0.1)),
        N("heart", "GOLDEN_CARROT", "Golden Heart", "Coração de Ouro", "Corazón de Oro", S("max-health", 1)),
        N("dream", "NETHER_STAR", "I Have a Dream", "Eu Tenho um Sonho", "Tengo un Sueño", A("golden_wind", "heal", 4.0), A("golden_wind", "root", 1.0), cost=3),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
AB = {"en": {"muda_muda": "MUDA MUDA", "life_giving": "Life Giving", "life_overload": "Life Overload", "body_parts": "Body Parts", "golden_wind": "Golden Wind"},
      "pt": {"muda_muda": "MUDA MUDA", "life_giving": "Dar Vida", "life_overload": "Sobrecarga de Vida", "body_parts": "Partes do Corpo", "golden_wind": "Vento Dourado"},
      "es": {"muda_muda": "MUDA MUDA", "life_giving": "Dar Vida", "life_overload": "Sobrecarga de Vida", "body_parts": "Partes del Cuerpo", "golden_wind": "Viento Dorado"}}
LANG = {
    "en": {"name": "Gold Experience (Giorno)", "summary": "<gray>Gives life to anything. Hit what it creates and the damage comes back to you.", "abilities": names(AB["en"]),
           "shout": {"muda": "<gold><bold>MUDA MUDA MUDA!", "wind": "<gold><bold>I, Giorno Giovanna, have a dream.", "kill": "<gold>Arrivederci."},
           "no-spot": "<red>There's nothing there to give life to.",
           "descriptions": {"overdrive": "Every MUDA MUDA hit also overloads the target's senses, but it recharges slower.",
                            "ladybug": "Damage your creatures reflect also heals you for half of it.",
                            "dream": "Golden Wind holds enemies longer and heals you and your allies inside."}},
    "pt": {"name": "Gold Experience (Giorno)", "summary": "<gray>Dá vida a qualquer coisa. Bata no que ele cria e o dano volta pra você.", "abilities": names(AB["pt"]),
           "shout": {"muda": "<gold><bold>MUDA MUDA MUDA!", "wind": "<gold><bold>Eu, Giorno Giovanna, tenho um sonho.", "kill": "<gold>Arrivederci."},
           "no-spot": "<red>Não tem nada ali pra dar vida.",
           "descriptions": {"overdrive": "Cada soco do MUDA MUDA também sobrecarrega os sentidos do alvo, mas demora mais pra recarregar.",
                            "ladybug": "O dano que suas criaturas devolvem também te cura pela metade.",
                            "dream": "O Vento Dourado prende os inimigos por mais tempo e cura você e seus aliados dentro dele."}},
    "es": {"name": "Gold Experience (Giorno)", "summary": "<gray>Da vida a cualquier cosa. Golpea lo que crea y el daño vuelve a ti.", "abilities": names(AB["es"]),
           "shout": {"muda": "<gold><bold>¡MUDA MUDA MUDA!", "wind": "<gold><bold>Yo, Giorno Giovanna, tengo un sueño.", "kill": "<gold>Arrivederci."},
           "no-spot": "<red>No hay nada ahí a lo que dar vida.",
           "descriptions": {"overdrive": "Cada golpe de MUDA MUDA también sobrecarga los sentidos del objetivo, pero tarda más en recargarse.",
                            "ladybug": "El daño que devuelven tus criaturas también te cura la mitad.",
                            "dream": "Viento Dorado retiene a los enemigos más tiempo y te cura a ti y a tus aliados dentro."}},
}
PARAMS = {
    "en": {"kill-heal": "heal on kill", "projectile": "projectile damage taken", "lifetime": "lifetime (s)", "reflect": "reflected damage", "lifesteal": "reflect lifesteal", "delayed": "delayed damage", "root": "root (s)", "heal": "heal"},
    "pt": {"kill-heal": "cura ao matar", "projectile": "dano de projétil recebido", "lifetime": "duração (s)", "reflect": "dano refletido", "lifesteal": "roubo de vida refletido", "delayed": "dano atrasado", "root": "enraizar (s)", "heal": "cura"},
    "es": {"kill-heal": "curación al matar", "projectile": "daño de proyectil recibido", "lifetime": "duración (s)", "reflect": "daño reflejado", "lifesteal": "robo de vida reflejado", "delayed": "daño retrasado", "root": "enraizar (s)", "heal": "curación"},
}
