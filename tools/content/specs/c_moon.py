ID = "c_moon"
HEADER = "# C-Moon (Enrico Pucci). Turns gravity inside out. Reaching level 40 and standing above y 200 on a new moon night unlocks Made in Heaven."
ABILITIES = """
passive: { fall: 0.5, fist: 2.0, explosion: 1.3, unlock-level: 40, unlock-height: 200 }
gravity_inversion: { cooldown: 8.0, reach: 3.5, damage: 4.0, float: 1.2, lift: 0.55, slam: 1.4, inside-out: 3.0 }
gravity_field: { cooldown: 15.0, radius: 7, duration: 4, pull: 0.35, deflect: 1.0, damage: 0.0 }
wall_walk: { cooldown: 18.0, duration: 6, climb: 0.32 }
repulsion: { cooldown: 12.0, radius: 5, push: 1.6, damage: 3.0 }
center_of_gravity: { cooldown: 100.0, radius: 20, duration: 6, pull: 0.6, impact: 2.5, impact-cooldown: 1.0 }
"""
STATS = "[{ stat: max-health, add: 2 }]"
BRANCHES = [
    ("inversion", "END_ROD", {"en": "Inversion", "pt": "Inversão", "es": "Inversión"}),
    ("gravity", "HEAVY_CORE", {"en": "Gravity", "pt": "Gravidade", "es": "Gravedad"}),
    ("moon", "ENDER_EYE", {"en": "Moon", "pt": "Lua", "es": "Luna"}),
]
NODES = {
    "inversion": [
        N("inv_damage", "END_ROD", "Heavy Punch", "Soco Pesado", "Golpe Pesado", A("gravity_inversion", "damage", 0.8), max=3),
        N("inv_float", "FEATHER", "Long Fall", "Queda Longa", "Caída Larga", A("gravity_inversion", "float", 0.3)),
        N("inv_reach", "STICK", "Long Reach", "Alcance Longo", "Alcance Largo", A("gravity_inversion", "reach", 0.5)),
        N("inv_cooldown", "COMPASS", "Quick Inversion", "Inversão Rápida", "Inversión Rápida", A("gravity_inversion", "cooldown", -1)),
        N("inv_slam", "ANVIL", "Hard Landing", "Aterrissagem Dura", "Aterrizaje Duro", A("gravity_inversion", "slam", 0.3)),
        N("inv_inside", "FERMENTED_SPIDER_EYE", "Inside Out", "Do Avesso", "Del Revés", A("gravity_inversion", "inside-out", 1.0)),
        N("fist", "IRON_INGOT", "Empty Hand", "Mão Vazia", "Mano Vacía", A("passive", "fist", 0.5)),
        N("inv_damage_2", "NETHERITE_SCRAP", "Pucci's Resolve", "Determinação do Pucci", "Determinación de Pucci", A("gravity_inversion", "damage", 0.8), requires=["inv_damage"]),
        N("inv_lift", "PHANTOM_MEMBRANE", "Skyward", "Rumo ao Céu", "Hacia el Cielo", A("gravity_inversion", "lift", 0.1)),
        N("fist_2", "GOLD_INGOT", "Heavy Hand", "Mão Pesada", "Mano Pesada", A("passive", "fist", 0.5), requires=["fist"]),
        N("priest_robe", "LEATHER_CHESTPLATE", "Priest's Robe", "Batina", "Sotana", S("armor", 1)),
        N("faith", "TOTEM_OF_UNDYING", "Faith", "Fé", "Fe", S("max-health", 1)),
        N("upside_down", "NETHER_STAR", "Upside Down", "De Cabeça Pra Baixo", "De Cabeza", A("gravity_inversion", "cooldown", 2), cost=3),
    ],
    "gravity": [
        N("field_radius", "HEAVY_CORE", "Wide Field", "Campo Amplo", "Campo Amplio", A("gravity_field", "radius", 1), max=3),
        N("field_pull", "LEAD", "Strong Pull", "Puxão Forte", "Tirón Fuerte", A("gravity_field", "pull", 0.08)),
        N("field_duration", "CLOCK", "Longer Field", "Campo Mais Longo", "Campo Más Largo", A("gravity_field", "duration", 1)),
        N("field_cooldown", "COMPASS", "Quick Field", "Campo Rápido", "Campo Rápido", A("gravity_field", "cooldown", -1.5)),
        N("rep_push", "PISTON", "Repel", "Repelir", "Repeler", A("repulsion", "push", 0.3)),
        N("rep_damage", "TNT", "Shockwave", "Onda de Choque", "Onda Expansiva", A("repulsion", "damage", 1.0)),
        N("rep_cooldown", "STICKY_PISTON", "Quick Repulsion", "Repulsão Rápida", "Repulsión Rápida", A("repulsion", "cooldown", -1.5)),
        N("field_radius_2", "LODESTONE", "Gravity Well", "Poço Gravitacional", "Pozo Gravitatorio", A("gravity_field", "radius", 1), requires=["field_radius"]),
        N("cog_duration", "CLOCK", "Longer Pull", "Atração Mais Longa", "Atracción Más Larga", A("center_of_gravity", "duration", 1)),
        N("cog_impact", "IRON_BLOCK", "Heavier Fall", "Queda Mais Pesada", "Caída Más Pesada", A("center_of_gravity", "impact", 0.5)),
        N("cog_cooldown", "RECOVERY_COMPASS", "Orbit", "Órbita", "Órbita", A("center_of_gravity", "cooldown", -10)),
        N("anchor", "ANVIL", "Anchor Point", "Ponto de Âncora", "Punto de Anclaje", S("knockback-resistance", 0.1)),
        N("event_horizon", "NETHER_STAR", "Event Horizon", "Horizonte de Eventos", "Horizonte de Sucesos", A("gravity_field", "damage", 1.0), cost=3),
    ],
    "moon": [
        N("walk_duration", "ENDER_EYE", "Long Walk", "Caminhada Longa", "Caminata Larga", A("wall_walk", "duration", 1), max=3),
        N("walk_climb", "LADDER", "Moonwalk", "Moonwalk", "Moonwalk", A("wall_walk", "climb", 0.05)),
        N("walk_cooldown", "COMPASS", "Quick Walk", "Caminhada Rápida", "Caminata Rápida", A("wall_walk", "cooldown", -2)),
        N("feather_fall", "FEATHER", "Feather Fall", "Queda Leve", "Caída Ligera", A("passive", "fall", -0.1)),
        N("low_gravity", "SUGAR", "Low Gravity", "Gravidade Baixa", "Gravedad Baja", S("movement-speed", 3)),
        N("dense", "APPLE", "Dense", "Denso", "Denso", S("max-health", 1)),
        N("tide_lock", "CLOCK", "Tidal Lock", "Rotação Sincronizada", "Rotación Sincrónica", S("cooldown-reduction", 0.03)),
        N("walk_duration_2", "END_STONE", "Upside Down World", "Mundo Invertido", "Mundo Invertido", A("wall_walk", "duration", 1), requires=["walk_duration"]),
        N("feather_fall_2", "PHANTOM_MEMBRANE", "Weightless", "Sem Peso", "Sin Peso", A("passive", "fall", -0.15), requires=["feather_fall"]),
        N("blast_guard", "OBSIDIAN", "Blast Guard", "Proteção Contra Explosões", "Protección Contra Explosiones", A("passive", "explosion", -0.1)),
        N("stubborn", "CRYING_OBSIDIAN", "Stubborn", "Teimoso", "Terco", S("tenacity", 0.1)),
        N("green_baby", "LIME_DYE", "Green Baby", "Green Baby", "Green Baby", S("cooldown-reduction", 0.03)),
        N("new_moon", "NETHER_STAR", "New Moon", "Lua Nova", "Luna Nueva", A("wall_walk", "duration", 2), cost=3),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
AB = {"en": {"gravity_inversion": "Gravity Inversion", "gravity_field": "Gravity Field", "wall_walk": "Wall Walk", "repulsion": "Repulsion", "center_of_gravity": "Center of Gravity"},
      "pt": {"gravity_inversion": "Inversão", "gravity_field": "Campo Gravitacional", "wall_walk": "Andar nas Paredes", "repulsion": "Repulsão", "center_of_gravity": "Centro de Gravidade"},
      "es": {"gravity_inversion": "Inversión", "gravity_field": "Campo Gravitatorio", "wall_walk": "Caminar por las Paredes", "repulsion": "Repulsión", "center_of_gravity": "Centro de Gravedad"}}
LANG = {
    "en": {"name": "C-Moon (Pucci)", "summary": "<gray>Turns gravity inside out. Master it under a new moon and it evolves.", "abilities": names(AB["en"]),
           "shout": {"center": "<green><bold>Gravity is mine now.", "kill": "<green>Turned inside out."},
           "heaven": "<aqua><bold>A new moon... C-Moon is ready to become Made in Heaven.",
           "descriptions": {"upside_down": "Gravity Inversion throws the target up twice before it lands, but recharges slower.",
                            "event_horizon": "Gravity Field hurts everything caught inside and throws projectiles back at their shooter.",
                            "new_moon": "Wall Walk lasts longer and you take no fall damage while it is active."}},
    "pt": {"name": "C-Moon (Pucci)", "summary": "<gray>Vira a gravidade do avesso. Domine-o numa noite de lua nova e ele evolui.", "abilities": names(AB["pt"]),
           "shout": {"center": "<green><bold>A gravidade agora é minha.", "kill": "<green>Virado do avesso."},
           "heaven": "<aqua><bold>Lua nova... o C-Moon está pronto pra virar Made in Heaven.",
           "descriptions": {"upside_down": "A Inversão joga o alvo pro alto duas vezes antes de ele cair, mas demora mais pra recarregar.",
                            "event_horizon": "O Campo Gravitacional machuca tudo que estiver dentro e devolve projéteis pra quem atirou.",
                            "new_moon": "Andar nas Paredes dura mais e você não toma dano de queda enquanto ele estiver ativo."}},
    "es": {"name": "C-Moon (Pucci)", "summary": "<gray>Pone la gravedad del revés. Domínalo en una noche de luna nueva y evoluciona.", "abilities": names(AB["es"]),
           "shout": {"center": "<green><bold>La gravedad ahora es mía.", "kill": "<green>Puesto del revés."},
           "heaven": "<aqua><bold>Luna nueva... C-Moon está listo para convertirse en Made in Heaven.",
           "descriptions": {"upside_down": "Inversión lanza al objetivo hacia arriba dos veces antes de caer, pero tarda más en recargarse.",
                            "event_horizon": "Campo Gravitatorio daña todo lo que haya dentro y devuelve los proyectiles a quien los disparó.",
                            "new_moon": "Caminar por las Paredes dura más y no recibes daño de caída mientras está activo."}},
}
PARAMS = {
    "en": {"fall": "fall damage taken", "fist": "empty hand damage", "explosion": "explosion damage taken", "unlock-level": "evolution level", "unlock-height": "evolution height",
           "float": "float time (s)", "lift": "lift", "slam": "slam", "inside-out": "inside out damage", "deflect": "deflect", "climb": "climb speed", "impact": "impact damage", "impact-cooldown": "impact interval (s)"},
    "pt": {"fall": "dano de queda recebido", "fist": "dano da mão vazia", "explosion": "dano de explosão recebido", "unlock-level": "nível da evolução", "unlock-height": "altura da evolução",
           "float": "tempo flutuando (s)", "lift": "impulso", "slam": "queda forçada", "inside-out": "dano do avesso", "deflect": "desvio", "climb": "velocidade de escalada", "impact": "dano do impacto", "impact-cooldown": "intervalo do impacto (s)"},
    "es": {"fall": "daño de caída recibido", "fist": "daño a mano vacía", "explosion": "daño de explosión recibido", "unlock-level": "nivel de evolución", "unlock-height": "altura de evolución",
           "float": "tiempo flotando (s)", "lift": "impulso", "slam": "caída forzada", "inside-out": "daño del revés", "deflect": "desvío", "climb": "velocidad de escalada", "impact": "daño del impacto", "impact-cooldown": "intervalo del impacto (s)"},
}
