ID = "dinosaur"
HEADER = "# Scary Monsters (Diego Brando). Claws infect; whatever dies infected rises as a raptor (max-raptors at once). A predator. Raptors never give XP."
ABILITIES = """
passive: { hunt: 1.0, primal-damage: 0.25, max-raptors: 4 }
claw: { cooldown: 3.0, reach: 3.5, damage: 4.5, infection: 10, bleed: 0.5, bleed-hits: 3 }
pounce: { cooldown: 9.0, strength: 1.3, damage: 5.0, pin: 1.0, infection: 10 }
raptor_pack: { cooldown: 30.0, count: 2, lifetime: 20, raptor-damage: 3.0 }
dino_sense: { cooldown: 20.0, radius: 24, duration: 6 }
primal_form: { cooldown: 80.0, duration: 15, scale: 0.25, speed: 0.25, jump: 0.3 }
"""
STATS = "[{ stat: max-health, add: 2 }, { stat: movement-speed, add: 3 }]"
BRANCHES = [
    ("claws", "BONE", {"en": "Claws", "pt": "Garras", "es": "Garras"}),
    ("pack", "LEAD", {"en": "Pack", "pt": "Bando", "es": "Manada"}),
    ("primal", "TURTLE_EGG", {"en": "Primal", "pt": "Primitivo", "es": "Primitivo"}),
]
NODES = {
    "claws": [
        N("claw_damage", "BONE", "Sharper Claws", "Garras Mais Afiadas", "Garras Más Afiladas", A("claw", "damage", 0.6), max=3),
        N("claw_bleed", "REDSTONE", "Deep Cuts", "Cortes Fundos", "Cortes Profundos", A("claw", "bleed", 0.2)),
        N("claw_cooldown", "CLOCK", "Frenzy", "Frenesi", "Frenesí", A("claw", "cooldown", -0.4)),
        N("infection", "MOSS_BLOCK", "Lasting Infection", "Infecção Duradoura", "Infección Duradera", A("claw", "infection", 4), A("pounce", "infection", 4)),
        N("pounce_damage", "RABBIT_FOOT", "Heavy Landing", "Pouso Pesado", "Aterrizaje Pesado", A("pounce", "damage", 1)),
        N("pounce_strength", "FEATHER", "Long Leap", "Salto Longo", "Salto Largo", A("pounce", "strength", 0.2)),
        N("pounce_cooldown", "COMPASS", "Ambusher", "Emboscador", "Emboscador", A("pounce", "cooldown", -1.5)),
        N("claw_damage_2", "SKELETON_SKULL", "Raptor Claws", "Garras de Raptor", "Garras de Raptor", A("claw", "damage", 0.6), requires=["claw_damage"]),
        N("pin", "COBWEB", "Pinned Down", "Preso no Chão", "Clavado", A("pounce", "pin", 0.4)),
        N("bleed_hits", "NETHER_WART", "Open Wounds", "Feridas Abertas", "Heridas Abiertas", A("claw", "bleed-hits", 1)),
        N("attack_damage", "NETHERITE_SCRAP", "Jaws", "Mandíbulas", "Mandíbulas", S("attack-damage", 0.5)),
        N("attack_speed", "GOLDEN_AXE", "Fast Bites", "Mordidas Rápidas", "Mordidas Rápidas", S("attack-speed", 0.1)),
        N("rending", "NETHER_STAR", "Rending Claws", "Garras Dilacerantes", "Garras Desgarradoras", A("claw", "damage", 2), A("claw", "bleed", 0.5)),
    ],
    "pack": [
        N("pack_count", "LEAD", "Bigger Pack", "Bando Maior", "Manada Mayor", A("raptor_pack", "count", 1), max=2, cost=2),
        N("pack_lifetime", "CLOCK", "Loyal Pack", "Bando Leal", "Manada Leal", A("raptor_pack", "lifetime", 5)),
        N("pack_damage", "BONE_BLOCK", "Fierce Raptors", "Raptors Ferozes", "Raptores Feroces", A("raptor_pack", "raptor-damage", 0.5)),
        N("pack_cooldown", "COMPASS", "Call Again", "Chamar de Novo", "Llamar Otra Vez", A("raptor_pack", "cooldown", -4)),
        N("max_raptors", "TURTLE_EGG", "Infected Horde", "Horda Infectada", "Horda Infectada", A("passive", "max-raptors", 1)),
        N("sense_radius", "SPYGLASS", "Keen Eyes", "Olhos Atentos", "Ojos Atentos", A("dino_sense", "radius", 6)),
        N("sense_duration", "CLOCK", "Patient Hunter", "Caçador Paciente", "Cazador Paciente", A("dino_sense", "duration", 2)),
        N("pack_damage_2", "WITHER_SKELETON_SKULL", "Alpha Pack", "Bando Alfa", "Manada Alfa", A("raptor_pack", "raptor-damage", 0.5), requires=["pack_damage"]),
        N("sense_cooldown", "RECOVERY_COMPASS", "Always Watching", "Sempre Vigiando", "Siempre Vigilando", A("dino_sense", "cooldown", -4)),
        N("hunt", "CROSSBOW", "Predator", "Predador", "Depredador", A("passive", "hunt", 0.25)),
        N("speed", "LEATHER_BOOTS", "Raptor Legs", "Pernas de Raptor", "Patas de Raptor", S("movement-speed", 3)),
        N("cooldowns", "AMETHYST_SHARD", "Cold Blood", "Sangue Frio", "Sangre Fría", S("cooldown-reduction", 3)),
        N("extinction", "DRAGON_HEAD", "Extinction Event", "Evento de Extinção", "Evento de Extinción", A("raptor_pack", "count", 2), A("passive", "max-raptors", 3)),
    ],
    "primal": [
        N("primal_duration", "CLOCK", "Longer Hunt", "Caçada Mais Longa", "Caza Más Larga", A("primal_form", "duration", 2), max=3),
        N("primal_damage", "IRON_SWORD", "Primal Strength", "Força Primitiva", "Fuerza Primitiva", A("passive", "primal-damage", 0.05)),
        N("primal_speed", "SUGAR", "Primal Speed", "Velocidade Primitiva", "Velocidad Primitiva", A("primal_form", "speed", 0.05)),
        N("primal_cooldown", "RECOVERY_COMPASS", "Shed Skin", "Trocar de Pele", "Mudar de Piel", A("primal_form", "cooldown", -8)),
        N("primal_scale", "TURTLE_SCUTE", "Bigger Beast", "Fera Maior", "Bestia Mayor", A("primal_form", "scale", 0.1)),
        N("primal_jump", "RABBIT_FOOT", "Big Legs", "Pernas Fortes", "Patas Fuertes", A("primal_form", "jump", 0.1)),
        N("health", "APPLE", "Thick Hide", "Couro Grosso", "Piel Gruesa", S("max-health", 1)),
        N("primal_damage_2", "DIAMOND_SWORD", "Apex", "Topo da Cadeia", "Cima de la Cadena", A("passive", "primal-damage", 0.05), requires=["primal_damage"]),
        N("armor", "IRON_CHESTPLATE", "Scales", "Escamas", "Escamas", S("armor", 1)),
        N("tenacity", "OBSIDIAN", "Wild", "Selvagem", "Salvaje", S("tenacity", 0.1)),
        N("health_2", "GOLDEN_APPLE", "Survival of the Fittest", "Sobrevivência do Mais Forte", "Supervivencia del Más Fuerte", S("max-health", 1), requires=["health"]),
        N("knockback", "ANVIL", "Heavy Body", "Corpo Pesado", "Cuerpo Pesado", S("knockback-resistance", 0.1)),
        N("tyrant", "DRAGON_EGG", "Tyrant", "Tirano", "Tirano", A("primal_form", "duration", 5), A("passive", "primal-damage", 0.2), A("primal_form", "scale", 0.2)),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
AB = {"en": {"claw": "Claw", "pounce": "Pounce", "raptor_pack": "Raptor Pack", "dino_sense": "Dino Sense", "primal_form": "Primal Form"},
      "pt": {"claw": "Garra", "pounce": "Bote", "raptor_pack": "Bando de Raptors", "dino_sense": "Sentido de Dinossauro", "primal_form": "Forma Primitiva"},
      "es": {"claw": "Garra", "pounce": "Salto", "raptor_pack": "Manada de Raptores", "dino_sense": "Sentido de Dinosaurio", "primal_form": "Forma Primitiva"}}
LANG = {
    "en": {"name": "Scary Monsters (Diego)", "summary": "<gray>Claws that infect, a raptor pack, and a primal form. A predator.", "abilities": names(AB["en"]),
           "shout": {"pack": "<green>The pack answers.", "primal": "<dark_green><bold>Scary Monsters!", "kill": "<dark_green>Survival of the fittest."},
           "descriptions": {"pack_count": "Raptor Pack calls one more raptor.", "rending": "Claw hits much harder and bleeds more.",
                            "extinction": "Raptor Pack calls two more raptors and the infection can raise more at once.", "tyrant": "Primal Form lasts much longer, hits harder and makes you bigger."}},
    "pt": {"name": "Scary Monsters (Diego)", "summary": "<gray>Garras que infectam, um bando de raptors e uma forma primitiva. Um predador.", "abilities": names(AB["pt"]),
           "shout": {"pack": "<green>O bando responde.", "primal": "<dark_green><bold>Scary Monsters!", "kill": "<dark_green>Sobrevivência do mais forte."},
           "descriptions": {"pack_count": "O Bando de Raptors chama um raptor a mais.", "rending": "A Garra bate bem mais forte e sangra mais.",
                            "extinction": "O Bando de Raptors chama dois raptors a mais e a infecção levanta mais de uma vez.", "tyrant": "A Forma Primitiva dura bem mais, bate mais forte e te deixa maior."}},
    "es": {"name": "Scary Monsters (Diego)", "summary": "<gray>Garras que infectan, una manada de raptores y una forma primitiva. Un depredador.", "abilities": names(AB["es"]),
           "shout": {"pack": "<green>La manada responde.", "primal": "<dark_green><bold>¡Scary Monsters!", "kill": "<dark_green>La supervivencia del más fuerte."},
           "descriptions": {"pack_count": "La Manada de Raptores llama a un raptor más.", "rending": "La Garra golpea mucho más fuerte y hace sangrar más.",
                            "extinction": "La Manada de Raptores llama a dos raptores más y la infección levanta más a la vez.", "tyrant": "La Forma Primitiva dura mucho más, golpea más fuerte y te hace más grande."}},
}
PARAMS = {
    "en": {"primal-damage": "primal damage", "max-raptors": "max raptors", "infection": "infection (s)", "pin": "pin (s)", "lifetime": "lifetime (s)", "raptor-damage": "raptor damage", "scale": "size", "jump": "jump"},
    "pt": {"primal-damage": "dano primitivo", "max-raptors": "raptors máximos", "infection": "infecção (s)", "pin": "preso (s)", "lifetime": "duração (s)", "raptor-damage": "dano do raptor", "scale": "tamanho", "jump": "pulo"},
    "es": {"primal-damage": "daño primitivo", "max-raptors": "raptores máximos", "infection": "infección (s)", "pin": "clavado (s)", "lifetime": "duración (s)", "raptor-damage": "daño del raptor", "scale": "tamaño", "jump": "salto"},
}
