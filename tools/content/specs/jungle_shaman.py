ID = "jungle_shaman"
HEADER = "# Jungle Shaman. Child of the Jungle: crossbow bolts poison, Jump Boost in jungles, no fall damage on leaves, shoulder parrot warns of enemies. Explosions hurt 50% more. Cooldowns are seconds."
ABILITIES = """
passive: { bolt-poison: 3.0, explosion-weakness: 0.5, parrot-range: 10.0 }
poison_dart: { cooldown: 5.0, speed: 2.6, range-ticks: 14, damage: 3.0, burst: 4.0, poison: 3.0, curare-slow: 0.25, jaguar-cooldown: 0.5 }
spirit_totem: { cooldown: 25.0, duration: 10.0, radius: 5.0, heal: 1.0 }
jungle_mist: { cooldown: 20.0, duration: 6.0, radius: 5.0 }
vine_swing: { cooldown: 12.0, power: 1.8, lift: 0.55, fall-grace: 4.0 }
jaguar_spirit: { cooldown: 90.0, duration: 8.0 }
"""
STATS = "[]"
BRANCHES = [
    ("venom", "SPIDER_EYE", {"en": "Venom", "pt": "Veneno", "es": "Veneno"}),
    ("spirits", "CARVED_PUMPKIN", {"en": "Spirits", "pt": "Espíritos", "es": "Espíritus"}),
    ("canopy", "VINE", {"en": "Canopy", "pt": "Copa", "es": "Copa"}),
]
NODES = {
    "venom": [
        N("dart_damage", "ARROW", "Sharp Darts", "Dardos Afiados", "Dardos Afilados", A("poison_dart", "damage", 0.4), max=3),
        N("dart_burst", "SLIME_BALL", "Bursting Venom", "Veneno Explosivo", "Veneno Explosivo", A("poison_dart", "burst", 1)),
        N("dart_poison", "SPIDER_EYE", "Strong Venom", "Veneno Forte", "Veneno Fuerte", A("poison_dart", "poison", 1)),
        N("bolt_poison", "CROSSBOW", "Dipped Bolts", "Virotes Molhados", "Virotes Mojados", A("passive", "bolt-poison", 1)),
        N("dart_speed", "FEATHER", "Strong Breath", "Sopro Forte", "Soplo Fuerte", A("poison_dart", "speed", 0.4)),
        N("dart_cooldown", "CLOCK", "Quick Reload", "Recarga Rápida", "Recarga Rápida", A("poison_dart", "cooldown", -0.5)),
        N("dart_range", "SPYGLASS", "Long Blowgun", "Zarabatana Longa", "Cerbatana Larga", A("poison_dart", "range-ticks", 4)),
        N("dart_damage_2", "FERMENTED_SPIDER_EYE", "Frog Venom", "Veneno de Sapo", "Veneno de Rana", A("poison_dart", "damage", 0.4), requires=["dart_damage"]),
        N("dart_burst_2", "POISONOUS_POTATO", "Rot", "Podridão", "Podredumbre", A("poison_dart", "burst", 1), requires=["dart_burst"]),
        N("curare_slow", "COBWEB", "Numbing Venom", "Veneno Dormente", "Veneno Adormecedor", A("poison_dart", "curare-slow", 0.1)),
        N("mist_duration", "LILY_PAD", "Thick Mist", "Névoa Densa", "Niebla Densa", A("jungle_mist", "duration", 1)),
        N("mist_radius", "FERN", "Wide Mist", "Névoa Larga", "Niebla Amplia", A("jungle_mist", "radius", 1)),
        N("curare", "TIPPED_ARROW", "Curare", "Curare", "Curare"),
    ],
    "spirits": [
        N("totem_heal", "CARVED_PUMPKIN", "Healing Spirits", "Espíritos Curandeiros", "Espíritus Sanadores", A("spirit_totem", "heal", 0.25), max=3),
        N("totem_radius", "JUNGLE_LOG", "Tall Totem", "Totem Alto", "Tótem Alto", A("spirit_totem", "radius", 1)),
        N("totem_duration", "CLOCK", "Lasting Totem", "Totem Duradouro", "Tótem Duradero", A("spirit_totem", "duration", 2)),
        N("health", "APPLE", "Jungle Blood", "Sangue da Selva", "Sangre de la Selva", S("max-health", 1)),
        N("totem_cooldown", "COMPASS", "Ancestor Calls", "Chamado Ancestral", "Llamada Ancestral", A("spirit_totem", "cooldown", -2)),
        N("mist_cooldown", "CLOCK", "Rising Mist", "Névoa que Sobe", "Niebla que Sube", A("jungle_mist", "cooldown", -1)),
        N("armor", "JUNGLE_PLANKS", "Bark Mask", "Máscara de Casca", "Máscara de Corteza", S("armor", 1)),
        N("totem_heal_2", "GLISTERING_MELON_SLICE", "Ancestor Blessing", "Bênção Ancestral", "Bendición Ancestral", A("spirit_totem", "heal", 0.25), requires=["totem_heal"]),
        N("health_2", "GOLDEN_APPLE", "Shaman's Body", "Corpo de Xamã", "Cuerpo de Chamán", S("max-health", 1)),
        N("cooldowns", "AMETHYST_SHARD", "Rituals", "Rituais", "Rituales", S("cooldown-reduction", 3)),
        N("explosion_resist", "TNT", "Thick Hide", "Couro Grosso", "Cuero Grueso", A("passive", "explosion-weakness", -0.15)),
        N("jaguar_cooldown", "RECOVERY_COMPASS", "Restless Spirit", "Espírito Inquieto", "Espíritu Inquieto", A("jaguar_spirit", "cooldown", -10)),
        N("ancestral_totem", "TOTEM_OF_UNDYING", "Ancestral Totem", "Totem Ancestral", "Tótem Ancestral"),
    ],
    "canopy": [
        N("swing_power", "VINE", "Long Swing", "Balanço Longo", "Balanceo Largo", A("vine_swing", "power", 0.15), max=3),
        N("swing_lift", "FEATHER", "High Swing", "Balanço Alto", "Balanceo Alto", A("vine_swing", "lift", 0.1)),
        N("swing_cooldown", "CLOCK", "Agile", "Ágil", "Ágil", A("vine_swing", "cooldown", -1)),
        N("speed", "LEATHER_BOOTS", "Light Steps", "Passos Leves", "Pasos Ligeros", S("movement-speed", 3)),
        N("jaguar_duration", "OCELOT_SPAWN_EGG", "Long Hunt", "Caçada Longa", "Caza Larga", A("jaguar_spirit", "duration", 1)),
        N("parrot_range", "PARROT_SPAWN_EGG", "Sharp Parrot", "Papagaio Atento", "Loro Atento", A("passive", "parrot-range", 4)),
        N("speed_2", "RABBIT_FOOT", "Canopy Runner", "Corredora da Copa", "Corredora de la Copa", S("movement-speed", 3)),
        N("swing_power_2", "LEAD", "Strong Vines", "Cipós Fortes", "Lianas Fuertes", A("vine_swing", "power", 0.15), requires=["swing_power"]),
        N("jaguar_darts", "ARROW", "Frenzy", "Frenesi", "Frenesí", A("poison_dart", "jaguar-cooldown", -0.1)),
        N("fall_grace", "HAY_BLOCK", "Soft Landing", "Pouso Suave", "Aterrizaje Suave", A("vine_swing", "fall-grace", 1)),
        N("jaguar_duration_2", "COCOA_BEANS", "Spirit Bond", "Laço Espiritual", "Lazo Espiritual", A("jaguar_spirit", "duration", 1), requires=["jaguar_duration"]),
        N("health_3", "MELON_SLICE", "Fruit Diet", "Dieta de Frutas", "Dieta de Frutas", S("max-health", 1)),
        N("canopy_queen", "JUNGLE_LEAVES", "Canopy Queen", "Rainha da Copa", "Reina de la Copa"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Jungle Shaman", "summary": "<gray>Spirit caller of the jungle. Poison darts, totems, mist and vines.",
           "abilities": names({"poison_dart": "Poison Dart", "spirit_totem": "Spirit Totem", "jungle_mist": "Jungle Mist", "vine_swing": "Vine Swing", "jaguar_spirit": "Jaguar Spirit"}),
           "shout": {"jaguar_spirit": "<green><bold>The jaguar hunts!", "kill": "<green>The jungle takes you.", "parrot": "<yellow>Squawk! Enemy nearby!"},
           "descriptions": {"curare": "Poison from your darts also slows.", "ancestral_totem": "You can keep two Spirit Totems up at once.",
                            "canopy_queen": "Vine Swing has two charges."}},
    "pt": {"name": "Jungle Shaman", "summary": "<gray>Xamã dos espíritos da selva. Dardos venenosos, totens, névoa e cipós.",
           "abilities": names({"poison_dart": "Dardo Venenoso", "spirit_totem": "Totem Espiritual", "jungle_mist": "Névoa da Selva", "vine_swing": "Balanço no Cipó", "jaguar_spirit": "Espírito da Onça"}),
           "shout": {"jaguar_spirit": "<green><bold>A onça caça!", "kill": "<green>A selva te leva.", "parrot": "<yellow>Currupaco! Inimigo perto!"},
           "descriptions": {"curare": "O veneno dos dardos também deixa lento.", "ancestral_totem": "Você pode ter dois Totens Espirituais ao mesmo tempo.",
                            "canopy_queen": "O Balanço no Cipó tem duas cargas."}},
    "es": {"name": "Jungle Shaman", "summary": "<gray>Chamana de los espíritus de la selva. Dardos venenosos, tótems, niebla y lianas.",
           "abilities": names({"poison_dart": "Dardo Venenoso", "spirit_totem": "Tótem Espiritual", "jungle_mist": "Niebla de la Selva", "vine_swing": "Balanceo en Liana", "jaguar_spirit": "Espíritu del Jaguar"}),
           "shout": {"jaguar_spirit": "<green><bold>¡El jaguar caza!", "kill": "<green>La selva te lleva.", "parrot": "<yellow>¡Cruac! ¡Enemigo cerca!"},
           "descriptions": {"curare": "El veneno de tus dardos también ralentiza.", "ancestral_totem": "Puedes tener dos Tótems Espirituales a la vez.",
                            "canopy_queen": "El Balanceo en Liana tiene dos cargas."}},
}
PARAMS = {
    "en": {"bolt-poison": "bolt poison (s)", "explosion-weakness": "explosion weakness", "parrot-range": "parrot range", "burst": "burst damage", "curare-slow": "Curare slow",
           "jaguar-cooldown": "jaguar dart cooldown (s)", "power": "swing power", "lift": "lift", "fall-grace": "fall grace (s)"},
    "pt": {"bolt-poison": "veneno do virote (s)", "explosion-weakness": "fraqueza a explosões", "parrot-range": "alcance do papagaio", "burst": "dano da detonação", "curare-slow": "lentidão do Curare",
           "jaguar-cooldown": "recarga do dardo na onça (s)", "power": "força do balanço", "lift": "impulso pra cima", "fall-grace": "sem dano de queda (s)"},
    "es": {"bolt-poison": "veneno del virote (s)", "explosion-weakness": "debilidad a explosiones", "parrot-range": "alcance del loro", "burst": "daño de detonación", "curare-slow": "lentitud del Curare",
           "jaguar-cooldown": "recarga del dardo en jaguar (s)", "power": "fuerza del balanceo", "lift": "impulso hacia arriba", "fall-grace": "sin daño de caída (s)"},
}
