ID = "druid"
HEADER = "# Druid. Forest Keeper: crops nearby grow faster, bees never attack, Regeneration in flower forests, hoe hits add staff-damage and may slow. Weakness I in the Nether. Cooldowns are seconds."
ABILITIES = """
passive: { staff-damage: 3.0, slow-chance: 0.25, slow-seconds: 1.5, roots-bonus: 0.2, grow-radius: 6, grow-tries: 4 }
thorns: { cooldown: 6.0, length: 8, width: 1.5, windup-ticks: 8, damage: 4.0, slow: 0.3, slow-duration: 1.5 }
roots: { cooldown: 16.0, range: 16, radius: 4.0, windup-ticks: 12, root: 1.5 }
bloom: { cooldown: 18.0, radius: 6.0, heal: 6.0, thorns-damage: 3.0 }
wild_shape: { cooldown: 24.0, duration: 8.0, armor: 4.0, melee-bonus: 0.3, bear-heal: 1.0 }
ancient_grove: { cooldown: 100.0, radius: 8.0, windup-ticks: 20, duration: 8.0, damage: 1.0, slow: 0.3, final-root: 2.0 }
"""
STATS = "[{ stat: max-health, add: 2 }]"
BRANCHES = [
    ("thorns", "SWEET_BERRIES", {"en": "Thorns", "pt": "Espinhos", "es": "Espinas"}),
    ("roots", "MANGROVE_ROOTS", {"en": "Roots", "pt": "Raízes", "es": "Raíces"}),
    ("bloom", "FLOWERING_AZALEA", {"en": "Bloom", "pt": "Florada", "es": "Floración"}),
]
NODES = {
    "thorns": [
        N("thorns_damage", "SWEET_BERRIES", "Sharper Thorns", "Espinhos Afiados", "Espinas Afiladas", A("thorns", "damage", 0.5), max=3),
        N("thorns_length", "BAMBOO", "Long Row", "Fileira Longa", "Hilera Larga", A("thorns", "length", 2)),
        N("thorns_slow", "COBWEB", "Snagging", "Enroscar", "Enganchar", A("thorns", "slow-duration", 0.5)),
        N("staff_damage", "STONE_HOE", "Heavy Staff", "Cajado Pesado", "Bastón Pesado", A("passive", "staff-damage", 1)),
        N("thorns_width", "DEAD_BUSH", "Thicket", "Matagal", "Matorral", A("thorns", "width", 0.5)),
        N("thorns_cooldown", "CLOCK", "Fast Growth", "Crescimento Rápido", "Crecimiento Rápido", A("thorns", "cooldown", -0.5)),
        N("slow_chance", "VINE", "Grasping Staff", "Cajado que Agarra", "Bastón que Agarra", A("passive", "slow-chance", 0.1)),
        N("thorns_damage_2", "CACTUS", "Cactus Spines", "Espinhos de Cacto", "Púas de Cactus", A("thorns", "damage", 0.5), requires=["thorns_damage"]),
        N("thorns_windup", "BONE_MEAL", "Sudden Sprout", "Broto Repentino", "Brote Repentino", A("thorns", "windup-ticks", -2)),
        N("bloom_thorns", "ROSE_BUSH", "Bitter Petals", "Pétalas Amargas", "Pétalos Amargos", A("bloom", "thorns-damage", 1)),
        N("grove_damage", "OAK_SAPLING", "Hungry Grove", "Bosque Faminto", "Bosque Hambriento", A("ancient_grove", "damage", 0.5)),
        N("grove_slow", "POWDER_SNOW_BUCKET", "Thick Undergrowth", "Mato Fechado", "Maleza Espesa", A("ancient_grove", "slow", 0.1)),
        N("rose_thorns", "ROSE_BUSH", "Rose with Thorns", "Rosa com Espinhos", "Rosa con Espinas"),
    ],
    "roots": [
        N("roots_duration", "MANGROVE_ROOTS", "Strong Roots", "Raízes Fortes", "Raíces Fuertes", A("roots", "root", 0.2), max=3),
        N("roots_radius", "MUDDY_MANGROVE_ROOTS", "Spreading Roots", "Raízes que se Espalham", "Raíces que se Extienden", A("roots", "radius", 0.5)),
        N("roots_range", "SPYGLASS", "Far Reach", "Longo Alcance", "Largo Alcance", A("roots", "range", 4)),
        N("health", "APPLE", "Bark Skin", "Pele de Casca", "Piel de Corteza", S("max-health", 1)),
        N("roots_windup", "HANGING_ROOTS", "Quick Grip", "Agarrão Rápido", "Agarre Rápido", A("roots", "windup-ticks", -2)),
        N("roots_cooldown", "CLOCK", "Regrowth", "Rebrota", "Rebrote", A("roots", "cooldown", -1)),
        N("tenacity", "OBSIDIAN", "Rooted Self", "Enraizada", "Enraizada", S("tenacity", 0.1)),
        N("roots_duration_2", "OAK_LOG", "Ancient Roots", "Raízes Antigas", "Raíces Antiguas", A("roots", "root", 0.2), requires=["roots_duration"]),
        N("armor", "OAK_PLANKS", "Wooden Ward", "Proteção de Madeira", "Protección de Madera", S("armor", 1)),
        N("cooldowns", "AMETHYST_SHARD", "Seasons", "Estações", "Estaciones", S("cooldown-reduction", 3)),
        N("final_root", "DARK_OAK_LOG", "Grove's Grip", "Abraço do Bosque", "Abrazo del Bosque", A("ancient_grove", "final-root", 0.5)),
        N("grove_cooldown", "RECOVERY_COMPASS", "Old Forest", "Floresta Antiga", "Bosque Antiguo", A("ancient_grove", "cooldown", -10)),
        N("deep_roots", "ROOTED_DIRT", "Deep Roots", "Raízes Profundas", "Raíces Profundas"),
    ],
    "bloom": [
        N("bloom_heal", "POPPY", "Full Bloom", "Florada Plena", "Floración Plena", A("bloom", "heal", 1), max=3),
        N("bloom_radius", "DANDELION", "Wide Bloom", "Florada Larga", "Floración Amplia", A("bloom", "radius", 1)),
        N("bloom_cooldown", "CLOCK", "Quick Bloom", "Florada Rápida", "Floración Rápida", A("bloom", "cooldown", -1)),
        N("bear_duration", "BROWN_WOOL", "Long Hibernation", "Hibernação Longa", "Hibernación Larga", A("wild_shape", "duration", 1)),
        N("bear_armor", "LEATHER_CHESTPLATE", "Thick Fur", "Pelo Grosso", "Pelaje Grueso", A("wild_shape", "armor", 1)),
        N("bear_melee", "IRON_SWORD", "Heavy Paws", "Patas Pesadas", "Zarpas Pesadas", A("wild_shape", "melee-bonus", 0.1)),
        N("health_2", "GOLDEN_APPLE", "Sap", "Seiva", "Savia", S("max-health", 1)),
        N("bloom_heal_2", "PEONY", "Spring", "Primavera", "Primavera", A("bloom", "heal", 1), requires=["bloom_heal"]),
        N("bear_cooldown", "COMPASS", "Wild Again", "Selvagem de Novo", "Salvaje Otra Vez", A("wild_shape", "cooldown", -2)),
        N("speed", "LEATHER_BOOTS", "Forest Paths", "Trilhas da Floresta", "Senderos del Bosque", S("movement-speed", 3)),
        N("bear_heal", "HONEY_BOTTLE", "Honey Paws", "Patas de Mel", "Zarpas de Miel", A("wild_shape", "bear-heal", 0.5)),
        N("grove_radius", "AZALEA", "Wide Grove", "Bosque Largo", "Bosque Amplio", A("ancient_grove", "radius", 1)),
        N("ancient_bear", "POLAR_BEAR_SPAWN_EGG", "Ancient Bear", "Urso Ancião", "Oso Anciano"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Druid", "summary": "<gray>Keeper of the flower forests. Thorns, roots, healing and a bear form.",
           "abilities": names({"thorns": "Thorns", "roots": "Roots", "bloom": "Bloom", "wild_shape": "Wild Shape", "ancient_grove": "Ancient Grove"}),
           "shout": {"ancient_grove": "<green><bold>The old forest wakes.", "kill": "<green>Back to the soil."},
           "descriptions": {"rose_thorns": "Bloom also hurts the enemies in its radius.", "deep_roots": "Enemies held by Roots take 20% more damage from you.",
                            "ancient_bear": "Wild Shape lasts twice as long and every hit heals you."}},
    "pt": {"name": "Druid", "summary": "<gray>Guardiã das florestas de flores. Espinhos, raízes, cura e forma de urso.",
           "abilities": names({"thorns": "Espinhos", "roots": "Raízes", "bloom": "Florescer", "wild_shape": "Forma Selvagem", "ancient_grove": "Bosque Ancestral"}),
           "shout": {"ancient_grove": "<green><bold>A floresta antiga acorda.", "kill": "<green>De volta pra terra."},
           "descriptions": {"rose_thorns": "O Florescer também machuca os inimigos do raio.", "deep_roots": "Quem está preso pelas Raízes leva 20% a mais de dano seu.",
                            "ancient_bear": "A Forma Selvagem dura o dobro e cada golpe cura você."}},
    "es": {"name": "Druid", "summary": "<gray>Guardiana de los bosques de flores. Espinas, raíces, curación y forma de oso.",
           "abilities": names({"thorns": "Espinas", "roots": "Raíces", "bloom": "Florecer", "wild_shape": "Forma Salvaje", "ancient_grove": "Bosque Ancestral"}),
           "shout": {"ancient_grove": "<green><bold>El bosque antiguo despierta.", "kill": "<green>De vuelta a la tierra."},
           "descriptions": {"rose_thorns": "Florecer también daña a los enemigos del radio.", "deep_roots": "Quien está atrapado por las Raíces recibe un 20% más de daño tuyo.",
                            "ancient_bear": "La Forma Salvaje dura el doble y cada golpe te cura."}},
}
PARAMS = {
    "en": {"staff-damage": "staff damage", "slow-chance": "slow chance", "slow-seconds": "slow (s)", "roots-bonus": "Deep Roots bonus", "grow-radius": "growth radius",
           "grow-tries": "growth tries", "length": "length (blocks)", "width": "width (blocks)", "windup-ticks": "windup (ticks)", "slow-duration": "slow (s)",
           "thorns-damage": "thorn damage", "armor": "armour", "melee-bonus": "melee bonus", "bear-heal": "heal per hit", "final-root": "final root (s)"},
    "pt": {"staff-damage": "dano do cajado", "slow-chance": "chance de lentidão", "slow-seconds": "lentidão (s)", "roots-bonus": "bônus das Raízes Profundas", "grow-radius": "raio de crescimento",
           "grow-tries": "tentativas de crescimento", "length": "comprimento (blocos)", "width": "largura (blocos)", "windup-ticks": "preparo (ticks)", "slow-duration": "lentidão (s)",
           "thorns-damage": "dano dos espinhos", "armor": "armadura", "melee-bonus": "bônus corpo a corpo", "bear-heal": "cura por golpe", "final-root": "prisão final (s)"},
    "es": {"staff-damage": "daño del bastón", "slow-chance": "probabilidad de lentitud", "slow-seconds": "lentitud (s)", "roots-bonus": "bonus de Raíces Profundas", "grow-radius": "radio de crecimiento",
           "grow-tries": "intentos de crecimiento", "length": "longitud (bloques)", "width": "anchura (bloques)", "windup-ticks": "preparación (ticks)", "slow-duration": "lentitud (s)",
           "thorns-damage": "daño de espinas", "armor": "armadura", "melee-bonus": "bonus cuerpo a cuerpo", "bear-heal": "curación por golpe", "final-root": "atrapada final (s)"},
}
