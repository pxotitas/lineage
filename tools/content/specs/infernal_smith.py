ID = "infernal_smith"
HEADER = "# Infernal Smith. Daughter of the Bastion: permanent Fire Resistance, piglins neutral. Axe hits add axe-heat, abilities add ability-heat; at 100 Heat the forge lights for forge-seconds (forge-bonus damage, burning hits). Water and rain deal water-damage every 2s. Cooldowns are seconds."
ABILITIES = """
passive: { axe-damage: 1.0, axe-heat: 10, ability-heat: 20, forge-seconds: 6.0, forge-bonus: 0.25, forge-burn: 3.0, water-damage: 1.0 }
hammer: { cooldown: 5.0, windup-ticks: 6, range: 3.0, degrees: 70.0, damage: 6.0, dent: 4.0, dent-bonus: 0.1, shield-break: 2.0 }
forge_burst: { cooldown: 16.0, windup-ticks: 8, radius: 4.0, damage: 5.0, burn: 3.0, lift: 0.6, ember-seconds: 3.0, ember-damage: 1.0 }
anvil: { cooldown: 20.0, radius: 3.0, leap: 0.7, damage: 8.0, stun: 0.6 }
molten_armor: { cooldown: 22.0, duration: 6.0, burn: 3.0, thorns: 2.0 }
bastion_forge: { cooldown: 100.0, duration: 10.0, radius: 6.0, burn: 3.0 }
"""
STATS = "[{ stat: armor, add: 2 }]"
BRANCHES = [
    ("forge", "BLAST_FURNACE", {"en": "Forge", "pt": "Forja", "es": "Forja"}),
    ("anvil", "ANVIL", {"en": "Anvil", "pt": "Bigorna", "es": "Yunque"}),
    ("bastion", "POLISHED_BLACKSTONE_BRICKS", {"en": "Bastion", "pt": "Bastião", "es": "Bastión"}),
]
NODES = {
    "forge": [
        N("hammer_damage", "IRON_AXE", "Heavy Hammer", "Martelo Pesado", "Martillo Pesado", A("hammer", "damage", 0.5), max=3),
        N("axe_damage", "GOLDEN_AXE", "Sharp Edge", "Fio Afiado", "Filo Afilado", A("passive", "axe-damage", 0.5)),
        N("axe_heat", "BLAZE_POWDER", "Hot Strikes", "Golpes Quentes", "Golpes Calientes", A("passive", "axe-heat", 2)),
        N("dent_bonus", "IRON_INGOT", "Deep Dent", "Amassado Fundo", "Abolladura Honda", A("hammer", "dent-bonus", 0.05)),
        N("forge_seconds", "CLOCK", "Long Burn", "Queima Longa", "Quema Larga", A("passive", "forge-seconds", 1)),
        N("hammer_cooldown", "COMPASS", "Quick Hammer", "Martelo Rápido", "Martillo Rápido", A("hammer", "cooldown", -0.5)),
        N("ability_heat", "MAGMA_CREAM", "Stoked", "Atiçada", "Avivada", A("passive", "ability-heat", 5)),
        N("hammer_damage_2", "DIAMOND_AXE", "Crushing Blow", "Golpe Esmagador", "Golpe Aplastante", A("hammer", "damage", 0.5), requires=["hammer_damage"]),
        N("dent_seconds", "RAW_IRON", "Lasting Dent", "Amassado Duradouro", "Abolladura Duradera", A("hammer", "dent", 1)),
        N("shield_break", "SHIELD", "Shield Breaker", "Quebra-Escudo", "Rompeescudos", A("hammer", "shield-break", 1)),
        N("forge_bonus", "FIRE_CHARGE", "White Hot", "Incandescente", "Al Rojo Blanco", A("passive", "forge-bonus", 0.05)),
        N("hammer_range", "NETHERITE_AXE", "Long Swing", "Golpe Largo", "Golpe Largo", A("hammer", "range", 0.5)),
        N("tempered_steel", "NETHERITE_INGOT", "Tempered Steel", "Aço Temperado", "Acero Templado"),
    ],
    "anvil": [
        N("anvil_damage", "ANVIL", "Heavy Anvil", "Bigorna Pesada", "Yunque Pesado", A("anvil", "damage", 0.5), max=3),
        N("anvil_radius", "CHIPPED_ANVIL", "Wide Impact", "Impacto Largo", "Impacto Amplio", A("anvil", "radius", 0.5)),
        N("anvil_stun", "IRON_BLOCK", "Ringing Blow", "Golpe Ressoante", "Golpe Resonante", A("anvil", "stun", 0.2)),
        N("burst_damage", "FIRE_CHARGE", "Bigger Burst", "Explosão Maior", "Explosión Mayor", A("forge_burst", "damage", 0.5)),
        N("burst_radius", "BLAST_FURNACE", "Wide Burst", "Explosão Larga", "Explosión Amplia", A("forge_burst", "radius", 0.5)),
        N("anvil_cooldown", "CLOCK", "Quick Anvil", "Bigorna Rápida", "Yunque Rápido", A("anvil", "cooldown", -1)),
        N("burst_burn", "BLAZE_POWDER", "Clinging Fire", "Fogo Grudento", "Fuego Pegajoso", A("forge_burst", "burn", 1)),
        N("anvil_damage_2", "DAMAGED_ANVIL", "Crushing Anvil", "Bigorna Esmagadora", "Yunque Aplastante", A("anvil", "damage", 0.5), requires=["anvil_damage"]),
        N("anvil_leap", "RABBIT_FOOT", "Long Leap", "Salto Longo", "Salto Largo", A("anvil", "leap", 0.2)),
        N("burst_cooldown", "COMPASS", "Quick Burst", "Explosão Rápida", "Explosión Rápida", A("forge_burst", "cooldown", -1)),
        N("burst_lift", "PISTON", "Updraft", "Corrente Quente", "Corriente Caliente", A("forge_burst", "lift", 0.15)),
        N("burst_windup", "FLINT_AND_STEEL", "Quick Spark", "Faísca Rápida", "Chispa Rápida", A("forge_burst", "windup-ticks", -2)),
        N("double_anvil", "SMITHING_TABLE", "Double Anvil", "Bigorna Dupla", "Yunque Doble"),
    ],
    "bastion": [
        N("health", "APPLE", "Sturdy", "Robusta", "Robusta", S("max-health", 1), max=3),
        N("armor", "IRON_CHESTPLATE", "Plated", "Blindada", "Blindada", S("armor", 1)),
        N("molten_duration", "LAVA_BUCKET", "Long Melt", "Derretida Longa", "Fundida Larga", A("molten_armor", "duration", 1)),
        N("molten_thorns", "MAGMA_BLOCK", "Searing Plates", "Placas Ardentes", "Placas Ardientes", A("molten_armor", "thorns", 0.5)),
        N("bastion_radius", "POLISHED_BLACKSTONE", "Wide Forge", "Forja Larga", "Forja Amplia", A("bastion_forge", "radius", 1)),
        N("molten_cooldown", "CLOCK", "Quick Melt", "Derretida Rápida", "Fundida Rápida", A("molten_armor", "cooldown", -1)),
        N("bastion_duration", "BLACKSTONE", "Long Forge", "Forja Longa", "Forja Larga", A("bastion_forge", "duration", 2)),
        N("health_2", "GOLDEN_APPLE", "Bastion Born", "Nascida no Bastião", "Nacida en el Bastión", S("max-health", 1), requires=["health"]),
        N("armor_2", "NETHERITE_CHESTPLATE", "Netherite Plates", "Placas de Netherite", "Placas de Netherita", S("armor", 1), requires=["armor"]),
        N("water_resist", "TURTLE_HELMET", "Quenched", "Temperada na Água", "Templada en Agua", A("passive", "water-damage", -0.25)),
        N("bastion_cooldown", "RECOVERY_COMPASS", "Eternal Forge", "Forja Eterna", "Forja Eterna", A("bastion_forge", "cooldown", -10)),
        N("cooldowns", "AMETHYST_SHARD", "Steady Hands", "Mãos Firmes", "Manos Firmes", S("cooldown-reduction", 3)),
        N("living_ember", "CAMPFIRE", "Living Ember", "Brasa Viva", "Brasa Viva"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Infernal Smith", "summary": "<gray>Smith of the crimson forest. Every blow heats up her forge.",
           "abilities": names({"hammer": "Hammer Blow", "forge_burst": "Forge Burst", "anvil": "Anvil", "molten_armor": "Molten Armor", "bastion_forge": "Bastion Forge"}),
           "shout": {"bastion_forge": "<gold><bold>The forge is lit!", "kill": "<gold>Hammered flat."},
           "descriptions": {"tempered_steel": "While your forge is lit you also have Resistance I.", "double_anvil": "A second anvil falls on the same spot a second later.",
                            "living_ember": "Forge Burst leaves the ground smouldering for 3s, burning whoever steps on it."}},
    "pt": {"name": "Infernal Smith", "summary": "<gray>Ferreira da floresta carmesim. Cada golpe esquenta a forja dela.",
           "abilities": names({"hammer": "Martelada", "forge_burst": "Explosão da Forja", "anvil": "Bigorna", "molten_armor": "Armadura Derretida", "bastion_forge": "Forja do Bastião"}),
           "shout": {"bastion_forge": "<gold><bold>A forja está acesa!", "kill": "<gold>Achatado."},
           "descriptions": {"tempered_steel": "Com a forja acesa você também ganha Resistance I.", "double_anvil": "Uma segunda bigorna cai no mesmo lugar 1s depois.",
                            "living_ember": "A Explosão da Forja deixa o chão em brasa por 3s, queimando quem pisar."}},
    "es": {"name": "Infernal Smith", "summary": "<gray>Herrera del bosque carmesí. Cada golpe calienta su forja.",
           "abilities": names({"hammer": "Martillazo", "forge_burst": "Explosión de la Forja", "anvil": "Yunque", "molten_armor": "Armadura Fundida", "bastion_forge": "Forja del Bastión"}),
           "shout": {"bastion_forge": "<gold><bold>¡La forja está encendida!", "kill": "<gold>Aplastado."},
           "descriptions": {"tempered_steel": "Con la forja encendida también tienes Resistencia I.", "double_anvil": "Un segundo yunque cae en el mismo sitio 1s después.",
                            "living_ember": "La Explosión de la Forja deja el suelo en brasas 3s, quemando a quien lo pise."}},
}
PARAMS = {
    "en": {"axe-damage": "axe damage", "axe-heat": "Heat per axe hit", "ability-heat": "Heat per ability", "forge-seconds": "forge lasts (s)", "forge-bonus": "forge damage bonus",
           "forge-burn": "forge burn (s)", "water-damage": "water damage", "windup-ticks": "windup (ticks)", "degrees": "angle", "dent": "Dented (s)", "dent-bonus": "Dented bonus",
           "shield-break": "shield disabled (s)", "burn": "burn (s)", "lift": "lift", "ember-seconds": "embers last (s)", "ember-damage": "ember damage", "leap": "leap",
           "stun": "stun (s)", "thorns": "burn damage"},
    "pt": {"axe-damage": "dano do machado", "axe-heat": "Calor por golpe", "ability-heat": "Calor por habilidade", "forge-seconds": "duração da forja (s)", "forge-bonus": "bônus da forja",
           "forge-burn": "queimadura da forja (s)", "water-damage": "dano da água", "windup-ticks": "preparo (ticks)", "degrees": "ângulo", "dent": "Amassado (s)", "dent-bonus": "bônus do Amassado",
           "shield-break": "escudo desativado (s)", "burn": "queimadura (s)", "lift": "impulso", "ember-seconds": "duração da brasa (s)", "ember-damage": "dano da brasa", "leap": "salto",
           "stun": "atordoado (s)", "thorns": "dano de queimadura"},
    "es": {"axe-damage": "daño del hacha", "axe-heat": "Calor por golpe", "ability-heat": "Calor por habilidad", "forge-seconds": "duración de la forja (s)", "forge-bonus": "bonus de la forja",
           "forge-burn": "quemadura de la forja (s)", "water-damage": "daño del agua", "windup-ticks": "preparación (ticks)", "degrees": "ángulo", "dent": "Abollado (s)", "dent-bonus": "bonus de Abollado",
           "shield-break": "escudo desactivado (s)", "burn": "quemadura (s)", "lift": "impulso", "ember-seconds": "duración de las brasas (s)", "ember-damage": "daño de las brasas", "leap": "salto",
           "stun": "aturdido (s)", "thorns": "daño de quemadura"},
}
