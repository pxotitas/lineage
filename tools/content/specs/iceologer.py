ID = "iceologer"
HEADER = "# Iceologer. Illager Conclave: illagers, ravagers and vexes ignore her, powder snow can't freeze her, crossbow bolts slow. Villagers refuse to trade and iron golems attack. Cooldowns are seconds."
ABILITIES = """
passive: { bolt-slow: 1.0 }
fangs: { cooldown: 5.0, length: 8, gap-ticks: 2, damage: 5.0, lift: 0.35, fan-angle: 25.0 }
ice_chunk: { cooldown: 10.0, range: 20.0, follow: 1.0, pause-ticks: 6, size: 2.4, height: 5.0, radius: 2.0, damage: 8.0, stun: 0.5, glacier-radius: 3.0, glacier-duration: 3.0 }
blizzard: { cooldown: 24.0, range: 20.0, radius: 5.0, windup-ticks: 12, duration: 5.0, damage: 2.0, slow: 0.35 }
vexes: { cooldown: 25.0, range: 24.0, count: 2, duration: 10.0, damage: 3.0, queen-heal: 1.0 }
avalanche: { cooldown: 100.0, duration: 8.0, interval: 1.0, search: 12.0, follow: 1.0, pause-ticks: 6, size: 2.4, height: 5.0, radius: 2.0, damage: 6.0, stun: 0.5, glacier-radius: 3.0, glacier-duration: 3.0 }
"""
STATS = "[]"
BRANCHES = [
    ("ice", "PACKED_ICE", {"en": "Ice", "pt": "Gelo", "es": "Hielo"}),
    ("sorcery", "TOTEM_OF_UNDYING", {"en": "Sorcery", "pt": "Feitiçaria", "es": "Hechicería"}),
    ("conclave", "CROSSBOW", {"en": "Conclave", "pt": "Conclave", "es": "Cónclave"}),
]
NODES = {
    "ice": [
        N("chunk_damage", "PACKED_ICE", "Heavier Ice", "Gelo Mais Pesado", "Hielo Más Pesado", A("ice_chunk", "damage", 1), max=3),
        N("chunk_radius", "BLUE_ICE", "Wide Crash", "Queda Larga", "Caída Amplia", A("ice_chunk", "radius", 0.5)),
        N("chunk_range", "SPYGLASS", "Far Sight", "Vista Longa", "Vista Lejana", A("ice_chunk", "range", 4)),
        N("blizzard_damage", "SNOWBALL", "Biting Snow", "Neve que Morde", "Nieve que Muerde", A("blizzard", "damage", 0.5)),
        N("blizzard_radius", "SNOW_BLOCK", "Wide Blizzard", "Nevasca Larga", "Ventisca Amplia", A("blizzard", "radius", 1)),
        N("chunk_cooldown", "CLOCK", "Quick Chunk", "Bloco Rápido", "Bloque Rápido", A("ice_chunk", "cooldown", -1)),
        N("blizzard_duration", "POWDER_SNOW_BUCKET", "Long Blizzard", "Nevasca Longa", "Ventisca Larga", A("blizzard", "duration", 1)),
        N("chunk_damage_2", "ICE", "Glacier Weight", "Peso de Geleira", "Peso de Glaciar", A("ice_chunk", "damage", 1), requires=["chunk_damage"]),
        N("blizzard_cooldown", "COMPASS", "Quick Storm", "Tempestade Rápida", "Tormenta Rápida", A("blizzard", "cooldown", -2)),
        N("avalanche_damage", "SNOW", "Heavy Avalanche", "Avalanche Pesada", "Avalancha Pesada", A("avalanche", "damage", 1)),
        N("avalanche_duration", "WHITE_WOOL", "Long Avalanche", "Avalanche Longa", "Avalancha Larga", A("avalanche", "duration", 2)),
        N("avalanche_cooldown", "RECOVERY_COMPASS", "Endless Snow", "Neve sem Fim", "Nieve sin Fin", A("avalanche", "cooldown", -10)),
        N("glacier", "BLUE_ICE", "Glacier", "Geleira", "Glaciar"),
    ],
    "sorcery": [
        N("fang_damage", "IRON_NUGGET", "Sharp Fangs", "Presas Afiadas", "Colmillos Afilados", A("fangs", "damage", 0.5), max=3),
        N("fang_length", "STICK", "Long Row", "Fileira Longa", "Hilera Larga", A("fangs", "length", 2)),
        N("fang_cooldown", "CLOCK", "Quick Spell", "Feitiço Rápido", "Hechizo Rápido", A("fangs", "cooldown", -0.5)),
        N("fang_lift", "FEATHER", "Biting Upward", "Mordida pra Cima", "Mordida Hacia Arriba", A("fangs", "lift", 0.15)),
        N("fang_gap", "SUGAR", "Swift Fangs", "Presas Ligeiras", "Colmillos Veloces", A("fangs", "gap-ticks", -1)),
        N("bolt_slow", "CROSSBOW", "Frost Bolts", "Virotes Gélidos", "Virotes Helados", A("passive", "bolt-slow", 0.5)),
        N("cooldowns", "AMETHYST_SHARD", "Arcana", "Arcano", "Arcano", S("cooldown-reduction", 3)),
        N("fang_damage_2", "EMERALD", "Evoker's Gift", "Dom do Evocador", "Don del Evocador", A("fangs", "damage", 0.5), requires=["fang_damage"]),
        N("blizzard_slow", "COBWEB", "Numbing Cold", "Frio Dormente", "Frío Adormecedor", A("blizzard", "slow", 0.1)),
        N("chunk_stun", "ANVIL", "Crushing Ice", "Gelo Esmagador", "Hielo Aplastante", A("ice_chunk", "stun", 0.25)),
        N("fang_angle", "BOW", "Wide Fan", "Leque Aberto", "Abanico Amplio", A("fangs", "fan-angle", 10)),
        N("chunk_pause", "ENDER_EYE", "Sure Aim", "Mira Certeira", "Puntería Segura", A("ice_chunk", "follow", 0.25)),
        N("fang_fan", "TOTEM_OF_UNDYING", "Fan of Fangs", "Leque de Presas", "Abanico de Colmillos"),
    ],
    "conclave": [
        N("vex_damage", "IRON_SWORD", "Sharp Vexes", "Vexes Afiados", "Vexes Afilados", A("vexes", "damage", 0.5), max=3),
        N("vex_duration", "CLOCK", "Lasting Vexes", "Vexes Duradouros", "Vexes Duraderos", A("vexes", "duration", 2)),
        N("vex_cooldown", "COMPASS", "Quick Summon", "Invocação Rápida", "Invocación Rápida", A("vexes", "cooldown", -2)),
        N("health", "APPLE", "Illager Blood", "Sangue Illager", "Sangre Illager", S("max-health", 1)),
        N("vex_count", "VEX_SPAWN_EGG", "Third Vex", "Terceiro Vex", "Tercer Vex", A("vexes", "count", 1)),
        N("armor", "LEATHER_CHESTPLATE", "Robes", "Mantos", "Túnicas", S("armor", 1)),
        N("speed", "LEATHER_BOOTS", "Swift Robes", "Mantos Ligeiros", "Túnicas Ligeras", S("movement-speed", 3)),
        N("vex_damage_2", "DIAMOND_SWORD", "Cruel Vexes", "Vexes Cruéis", "Vexes Crueles", A("vexes", "damage", 0.5), requires=["vex_damage"]),
        N("health_2", "GOLDEN_APPLE", "Conclave Blessing", "Bênção do Conclave", "Bendición del Cónclave", S("max-health", 1)),
        N("queen_heal", "GLISTERING_MELON_SLICE", "Loyal Vexes", "Vexes Leais", "Vexes Leales", A("vexes", "queen-heal", 0.5)),
        N("tenacity", "OBSIDIAN", "Stubborn", "Teimosa", "Terca", S("tenacity", 0.1)),
        N("vex_range", "SPYGLASS", "Marked Prey", "Presa Marcada", "Presa Marcada", A("vexes", "range", 8)),
        N("vex_queen", "VEX_SPAWN_EGG", "Vex Queen", "Rainha dos Vexes", "Reina de los Vexes"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Iceologer", "summary": "<gray>Illager mage of the snowy taiga. Fangs, falling ice, blizzards and vexes.",
           "abilities": names({"fangs": "Fangs", "ice_chunk": "Ice Chunk", "blizzard": "Blizzard", "vexes": "Vexes", "avalanche": "Avalanche"}),
           "shout": {"avalanche": "<aqua><bold>Look up.", "kill": "<aqua>Buried in ice."},
           "descriptions": {"glacier": "Ice Chunk leaves icy ground in a 3 block radius for 3s that slows whoever steps on it.", "fang_fan": "Fangs come out in three rows, fanned out.",
                            "vex_queen": "Vexes come in four and each of their hits heals you 1 health."}},
    "pt": {"name": "Iceologer", "summary": "<gray>Maga illager da taiga nevada. Presas, gelo caindo, nevascas e vexes.",
           "abilities": names({"fangs": "Presas", "ice_chunk": "Bloco de Gelo", "blizzard": "Nevasca", "vexes": "Vexes", "avalanche": "Avalanche"}),
           "shout": {"avalanche": "<aqua><bold>Olha pra cima.", "kill": "<aqua>Enterrado no gelo."},
           "descriptions": {"glacier": "O Bloco de Gelo deixa o chão gelado num raio de 3 por 3s, deixando lento quem pisar.", "fang_fan": "As Presas saem em três fileiras abertas em leque.",
                            "vex_queen": "Os Vexes vêm em quatro e cada golpe deles cura você 1 de vida."}},
    "es": {"name": "Iceologer", "summary": "<gray>Maga illager de la taiga nevada. Colmillos, hielo que cae, ventiscas y vexes.",
           "abilities": names({"fangs": "Colmillos", "ice_chunk": "Bloque de Hielo", "blizzard": "Ventisca", "vexes": "Vexes", "avalanche": "Avalancha"}),
           "shout": {"avalanche": "<aqua><bold>Mira arriba.", "kill": "<aqua>Enterrado en hielo."},
           "descriptions": {"glacier": "El Bloque de Hielo deja el suelo helado en un radio de 3 por 3s y ralentiza a quien lo pise.", "fang_fan": "Los Colmillos salen en tres hileras abiertas en abanico.",
                            "vex_queen": "Los Vexes vienen de a cuatro y cada golpe suyo te cura 1 de vida."}},
}
PARAMS = {
    "en": {"bolt-slow": "bolt slow (s)", "length": "length (blocks)", "gap-ticks": "gap (ticks)", "lift": "lift", "fan-angle": "fan angle", "follow": "follow (s)",
           "pause-ticks": "pause (ticks)", "size": "size", "height": "height", "stun": "stun (s)", "glacier-radius": "icy ground radius", "glacier-duration": "icy ground (s)",
           "windup-ticks": "windup (ticks)", "count": "vexes", "queen-heal": "heal per hit", "interval": "interval (s)", "search": "search radius"},
    "pt": {"bolt-slow": "lentidão do virote (s)", "length": "comprimento (blocos)", "gap-ticks": "intervalo (ticks)", "lift": "levantamento", "fan-angle": "abertura do leque", "follow": "perseguição (s)",
           "pause-ticks": "parada (ticks)", "size": "tamanho", "height": "altura", "stun": "atordoado (s)", "glacier-radius": "raio do chão gelado", "glacier-duration": "chão gelado (s)",
           "windup-ticks": "preparo (ticks)", "count": "vexes", "queen-heal": "cura por golpe", "interval": "intervalo (s)", "search": "raio de busca"},
    "es": {"bolt-slow": "lentitud del virote (s)", "length": "longitud (bloques)", "gap-ticks": "intervalo (ticks)", "lift": "elevación", "fan-angle": "apertura del abanico", "follow": "persecución (s)",
           "pause-ticks": "pausa (ticks)", "size": "tamaño", "height": "altura", "stun": "aturdido (s)", "glacier-radius": "radio del suelo helado", "glacier-duration": "suelo helado (s)",
           "windup-ticks": "preparación (ticks)", "count": "vexes", "queen-heal": "curación por golpe", "interval": "intervalo (s)", "search": "radio de búsqueda"},
}
