ID = "ringo"
HEADER = "# Ringo Roadagain. A six-shooter that reloads itself (reload seconds per bullet) and Mandom, six seconds back in time."
ABILITIES = """
passive: { bullets: 6, reload: 1.5, ambush-bonus: 0.5, duel-break: 30 }
quick_draw: { cooldown: 1.5, damage: 3.5, range: 30 }
precise_shot: { cooldown: 8.0, damage: 9.0, range: 40, windup-ticks: 10 }
ambush: { cooldown: 14.0, duration: 6 }
duel: { cooldown: 30.0, range: 20, duration: 15, bonus: 0.25, penalty: 0.25 }
mandom: { cooldown: 90.0, radius: 20 }
"""
STATS = "[{ stat: movement-speed, add: 3 }]"
BRANCHES = [
    ("revolver", "CROSSBOW", {"en": "Revolver", "pt": "Revólver", "es": "Revólver"}),
    ("mandom", "CLOCK", {"en": "Mandom", "pt": "Mandom", "es": "Mandom"}),
    ("real_men", "IRON_SWORD", {"en": "Real Men", "pt": "Homens de Verdade", "es": "Hombres de Verdad"}),
]
NODES = {
    "revolver": [
        N("draw_damage", "IRON_NUGGET", "Heavy Caliber", "Calibre Pesado", "Calibre Pesado", A("quick_draw", "damage", 0.5), max=3),
        N("draw_cooldown", "CLOCK", "Fast Hands", "Mãos Rápidas", "Manos Rápidas", A("quick_draw", "cooldown", -0.2)),
        N("reload", "GUNPOWDER", "Quick Reload", "Recarga Rápida", "Recarga Rápida", A("passive", "reload", -0.2)),
        N("draw_range", "SPYGLASS", "Long Barrel", "Cano Longo", "Cañón Largo", A("quick_draw", "range", 8)),
        N("precise_damage", "TARGET", "Headshot", "Tiro na Cabeça", "Tiro a la Cabeza", A("precise_shot", "damage", 1.5)),
        N("precise_windup", "TRIPWIRE_HOOK", "Steady Aim", "Mira Firme", "Puntería Firme", A("precise_shot", "windup-ticks", -2)),
        N("precise_cooldown", "COMPASS", "Patient Shooter", "Atirador Paciente", "Tirador Paciente", A("precise_shot", "cooldown", -1)),
        N("draw_damage_2", "GOLD_NUGGET", "Gunslinger", "Pistoleiro", "Pistolero", A("quick_draw", "damage", 0.5), requires=["draw_damage"]),
        N("precise_damage_2", "BOW", "Perfect Shot", "Tiro Perfeito", "Disparo Perfecto", A("precise_shot", "damage", 1.5), requires=["precise_damage"]),
        N("reload_2", "FIREWORK_STAR", "Spinning Cylinder", "Tambor Girando", "Tambor Girando", A("passive", "reload", -0.2), requires=["reload"]),
        N("attack_speed", "GOLDEN_AXE", "Fast Fingers", "Dedos Rápidos", "Dedos Rápidos", S("attack-speed", 0.1)),
        N("precise_range", "ENDER_EYE", "Sharpshooter", "Atirador de Elite", "Tirador de Élite", A("precise_shot", "range", 10)),
        N("seventh_bullet", "NETHERITE_SCRAP", "The Seventh Bullet", "A Sétima Bala", "La Séptima Bala"),
    ],
    "mandom": [
        N("mandom_cooldown", "CLOCK", "Six Seconds", "Seis Segundos", "Seis Segundos", A("mandom", "cooldown", -6), max=3),
        N("mandom_radius", "COMPASS", "Wide Rewind", "Retrocesso Amplo", "Retroceso Amplio", A("mandom", "radius", 4)),
        N("health", "APPLE", "Hard to Kill", "Difícil de Matar", "Difícil de Matar", S("max-health", 1)),
        N("armor", "LEATHER_CHESTPLATE", "Doctor's Coat", "Jaleco de Médico", "Bata de Médico", S("armor", 1)),
        N("tenacity", "OBSIDIAN", "Cold Blood", "Sangue Frio", "Sangre Fría", S("tenacity", 0.1)),
        N("speed", "LEATHER_BOOTS", "Light Steps", "Passos Leves", "Pasos Ligeros", S("movement-speed", 3)),
        N("cooldowns", "AMETHYST_SHARD", "Time on My Side", "O Tempo do Meu Lado", "El Tiempo de Mi Lado", S("cooldown-reduction", 3)),
        N("mandom_cooldown_2", "RECOVERY_COMPASS", "Twist the Watch", "Girar o Relógio", "Girar el Reloj", A("mandom", "cooldown", -8), requires=["mandom_cooldown"]),
        N("health_2", "GOLDEN_APPLE", "Again and Again", "De Novo e de Novo", "Una y Otra Vez", S("max-health", 1), requires=["health"]),
        N("knockback", "ANVIL", "Planted", "Plantado", "Plantado", S("knockback-resistance", 0.1)),
        N("mandom_radius_2", "ENDER_PEARL", "Everyone Goes Back", "Todos Voltam", "Todos Vuelven", A("mandom", "radius", 4), requires=["mandom_radius"]),
        N("armor_2", "CHAINMAIL_CHESTPLATE", "Cabin in the Woods", "Cabana na Floresta", "Cabaña en el Bosque", S("armor", 1)),
        N("together", "TOTEM_OF_UNDYING", "Bring Them Back", "Trazer Junto", "Traerlos de Vuelta"),
    ],
    "real_men": [
        N("duel_bonus", "IRON_SWORD", "Real Man", "Homem de Verdade", "Hombre de Verdad", A("duel", "bonus", 0.05), max=3),
        N("duel_duration", "CLOCK", "Long Duel", "Duelo Longo", "Duelo Largo", A("duel", "duration", 3)),
        N("duel_cooldown", "COMPASS", "Challenger", "Desafiante", "Retador", A("duel", "cooldown", -4)),
        N("ambush_duration", "FERN", "Patient Hunter", "Caçador Paciente", "Cazador Paciente", A("ambush", "duration", 1.5)),
        N("ambush_bonus", "SPIDER_EYE", "Shot from the Shadows", "Tiro das Sombras", "Disparo desde las Sombras", A("passive", "ambush-bonus", 0.15)),
        N("ambush_cooldown", "CLOCK", "Disappear Again", "Sumir de Novo", "Desaparecer Otra Vez", A("ambush", "cooldown", -2)),
        N("duel_break", "LEAD", "No Running", "Sem Fugir", "Sin Huir", A("passive", "duel-break", 10)),
        N("duel_bonus_2", "DIAMOND_SWORD", "Justice", "Justiça", "Justicia", A("duel", "bonus", 0.05), requires=["duel_bonus"]),
        N("duel_penalty", "SHIELD", "Only You", "Só Você", "Solo Tú", A("duel", "penalty", -0.05)),
        N("duel_range", "SPYGLASS", "Call Out", "Chamar pra Briga", "Desafiar", A("duel", "range", 6)),
        N("attack_damage", "NETHERITE_SCRAP", "Resolve", "Determinação", "Determinación", S("attack-damage", 0.5)),
        N("speed_2", "RABBIT_FOOT", "Footwork", "Jogo de Pés", "Juego de Pies", S("movement-speed", 3)),
        N("true_men_world", "NETHER_STAR", "World of Real Men", "Mundo dos Homens de Verdade", "Mundo de Hombres de Verdad"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Ringo Roadagain", "summary": "<gray>A duelist with a six-shooter who can turn time back six seconds.",
           "abilities": names({"quick_draw": "Quick Draw", "precise_shot": "Precise Shot", "ambush": "Ambush", "duel": "Duel", "mandom": "Mandom"}),
           "shout": {"duel": "<gold><bold>Welcome to the world of real men.", "mandom": "<light_purple><bold>Mandom. <gray>Six seconds back.", "kill": "<gold>You were not yet a real man."},
           "hud": "<gold><ammo>/<max> <gray>bullets", "reloading": "<red>Reloading...", "no-past": "<red>Mandom has nothing to go back to yet.", "duel-broken": "<gray>The duel is broken.",
           "descriptions": {"seventh_bullet": "One extra bullet; the last one in the cylinder ignores armour.", "together": "Mandom also takes your allies back, health included.",
                            "true_men_world": "During a Duel, Mandom has half its cooldown."}},
    "pt": {"name": "Ringo Roadagain", "summary": "<gray>Um duelista de revólver que volta o tempo em seis segundos.",
           "abilities": names({"quick_draw": "Saque Rápido", "precise_shot": "Tiro Preciso", "ambush": "Emboscada", "duel": "Duelo", "mandom": "Mandom"}),
           "shout": {"duel": "<gold><bold>Bem-vindo ao mundo dos homens de verdade.", "mandom": "<light_purple><bold>Mandom. <gray>Seis segundos atrás.", "kill": "<gold>Você ainda não era um homem de verdade."},
           "hud": "<gold><ammo>/<max> <gray>balas", "reloading": "<red>Recarregando...", "no-past": "<red>O Mandom ainda não tem pra onde voltar.", "duel-broken": "<gray>O duelo foi quebrado.",
           "descriptions": {"seventh_bullet": "Uma bala a mais; a última do tambor ignora armadura.", "together": "O Mandom também leva seus aliados de volta, com a vida junto.",
                            "true_men_world": "Durante um Duelo, o Mandom tem metade da recarga."}},
    "es": {"name": "Ringo Roadagain", "summary": "<gray>Un duelista con revólver que retrocede el tiempo seis segundos.",
           "abilities": names({"quick_draw": "Desenfunde Rápido", "precise_shot": "Disparo Preciso", "ambush": "Emboscada", "duel": "Duelo", "mandom": "Mandom"}),
           "shout": {"duel": "<gold><bold>Bienvenido al mundo de los hombres de verdad.", "mandom": "<light_purple><bold>Mandom. <gray>Seis segundos atrás.", "kill": "<gold>Todavía no eras un hombre de verdad."},
           "hud": "<gold><ammo>/<max> <gray>balas", "reloading": "<red>Recargando...", "no-past": "<red>Mandom aún no tiene a dónde volver.", "duel-broken": "<gray>El duelo se rompió.",
           "descriptions": {"seventh_bullet": "Una bala más; la última del tambor ignora la armadura.", "together": "Mandom también lleva de vuelta a tus aliados, con su vida.",
                            "true_men_world": "Durante un Duelo, Mandom tiene la mitad de recarga."}},
}
PARAMS = {
    "en": {"bullets": "bullets", "reload": "reload (s)", "ambush-bonus": "ambush bonus", "duel-break": "duel break distance", "windup-ticks": "aim time (ticks)", "bonus": "duel bonus", "penalty": "duel penalty"},
    "pt": {"bullets": "balas", "reload": "recarga (s)", "ambush-bonus": "bônus da emboscada", "duel-break": "distância que quebra o duelo", "windup-ticks": "tempo de mira (ticks)", "bonus": "bônus do duelo", "penalty": "penalidade do duelo"},
    "es": {"bullets": "balas", "reload": "recarga (s)", "ambush-bonus": "bonus de emboscada", "duel-break": "distancia que rompe el duelo", "windup-ticks": "tiempo de puntería (ticks)", "bonus": "bonus del duelo", "penalty": "penalización del duelo"},
}
