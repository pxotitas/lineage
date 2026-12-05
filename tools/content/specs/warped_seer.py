ID = "warped_seer"
HEADER = "# Warped Seer. End Blood: endermen stay calm, ender pearls deal no damage, warped fungus staff hits add staff-damage with blind-chance to blind. Water and rain deal water-damage every second. Cooldowns are seconds."
ABILITIES = """
passive: { staff-damage: 3.0, blind-chance: 0.2, blind-seconds: 1.0, water-damage: 1.0 }
warped_ray: { cooldown: 5.0, windup-ticks: 5, range: 14.0, width: 0.4, damage: 6.0, slow: 1.0 }
stare: { cooldown: 14.0, range: 16.0, angle: 35.0, glow: 3.0, stun: 1.5, weakness: 4.0, slow: 2.0 }
swap: { cooldown: 12.0, range: 20.0, windup: 0.3, betray-blind: 1.5, betray-window: 4.0, betray-bonus: 0.3 }
blink: { cooldown: 6.0, range: 16.0, echo: 3.0 }
end_rift: { cooldown: 100.0, range: 20.0, radius: 6.0, windup: 1.0, duration: 6.0, interval: 1.0, damage: 3.0, nausea: 3.0 }
"""
STATS = "[{ stat: max-health, add: -2 }, { stat: movement-speed, add: 3 }]"
BRANCHES = [
    ("void", "ENDER_EYE", {"en": "Void", "pt": "Vazio", "es": "Vacío"}),
    ("gaze", "ENDERMAN_SPAWN_EGG", {"en": "Gaze", "pt": "Olhar", "es": "Mirada"}),
    ("step", "ENDER_PEARL", {"en": "Step", "pt": "Passo", "es": "Paso"}),
]
NODES = {
    "void": [
        N("ray_damage", "AMETHYST_SHARD", "Sharp Ray", "Raio Afiado", "Rayo Afilado", A("warped_ray", "damage", 0.5), max=3),
        N("ray_range", "SPYGLASS", "Long Ray", "Raio Longo", "Rayo Largo", A("warped_ray", "range", 3)),
        N("staff_damage", "WARPED_FUNGUS_ON_A_STICK", "Heavy Staff", "Cajado Pesado", "Bastón Pesado", A("passive", "staff-damage", 0.5)),
        N("blind_chance", "INK_SAC", "Dark Touch", "Toque Sombrio", "Toque Oscuro", A("passive", "blind-chance", 0.05)),
        N("ray_slow", "COBWEB", "Heavy Ray", "Raio Pesado", "Rayo Pesado", A("warped_ray", "slow", 0.5)),
        N("ray_cooldown", "CLOCK", "Quick Ray", "Raio Rápido", "Rayo Rápido", A("warped_ray", "cooldown", -0.5)),
        N("rift_damage", "END_CRYSTAL", "Tearing Rift", "Fenda Cortante", "Grieta Cortante", A("end_rift", "damage", 1)),
        N("ray_damage_2", "PURPLE_DYE", "Void Ray", "Raio do Vazio", "Rayo del Vacío", A("warped_ray", "damage", 0.5), requires=["ray_damage"]),
        N("rift_radius", "END_STONE", "Wide Rift", "Fenda Larga", "Grieta Amplia", A("end_rift", "radius", 1)),
        N("rift_duration", "CLOCK", "Long Rift", "Fenda Longa", "Grieta Larga", A("end_rift", "duration", 2)),
        N("rift_cooldown", "RECOVERY_COMPASS", "Thin Veil", "Véu Fino", "Velo Fino", A("end_rift", "cooldown", -10)),
        N("ray_windup", "BLAZE_POWDER", "Quick Cast", "Conjuração Rápida", "Conjuro Rápido", A("warped_ray", "windup-ticks", -2)),
        N("void_gaze", "ENDER_EYE", "Void Gaze", "Olhar do Vazio", "Mirada del Vacío"),
    ],
    "gaze": [
        N("stare_stun", "CARVED_PUMPKIN", "Piercing Gaze", "Olhar Penetrante", "Mirada Penetrante", A("stare", "stun", 0.2), max=3),
        N("stare_range", "SPYGLASS", "Far Gaze", "Olhar Distante", "Mirada Lejana", A("stare", "range", 4)),
        N("stare_angle", "OBSERVER", "Wide Eyes", "Olhos Abertos", "Ojos Abiertos", A("stare", "angle", 10)),
        N("swap_range", "ENDER_PEARL", "Far Swap", "Troca Distante", "Cambio Lejano", A("swap", "range", 4)),
        N("stare_weakness", "FERMENTED_SPIDER_EYE", "Dread", "Pavor", "Pavor", A("stare", "weakness", 2)),
        N("stare_cooldown", "CLOCK", "Quick Gaze", "Olhar Rápido", "Mirada Rápida", A("stare", "cooldown", -1)),
        N("swap_cooldown", "COMPASS", "Quick Swap", "Troca Rápida", "Cambio Rápido", A("swap", "cooldown", -1)),
        N("stare_stun_2", "JACK_O_LANTERN", "Petrifying Gaze", "Olhar Petrificante", "Mirada Petrificante", A("stare", "stun", 0.2), requires=["stare_stun"]),
        N("stare_slow", "COBWEB", "Heavy Gaze", "Olhar Pesado", "Mirada Pesada", A("stare", "slow", 1)),
        N("stare_glow", "GLOWSTONE_DUST", "Marked", "Marcado", "Marcado", A("stare", "glow", 2)),
        N("swap_windup", "FEATHER", "Quick Swap Cast", "Troca Instantânea", "Cambio Instantáneo", A("swap", "windup", -0.1)),
        N("cooldowns", "AMETHYST_CLUSTER", "Foresight", "Presságio", "Presagio", S("cooldown-reduction", 3)),
        N("treacherous_swap", "CHORUS_FRUIT", "Treacherous Swap", "Troca Traiçoeira", "Cambio Traicionero"),
    ],
    "step": [
        N("blink_range", "ENDER_PEARL", "Long Step", "Passo Longo", "Paso Largo", A("blink", "range", 2), max=3),
        N("blink_cooldown", "CLOCK", "Quick Step", "Passo Rápido", "Paso Rápido", A("blink", "cooldown", -0.5)),
        N("echo_seconds", "ECHO_SHARD", "Lingering Echo", "Eco Persistente", "Eco Persistente", A("blink", "echo", 1)),
        N("speed", "LEATHER_BOOTS", "Light Feet", "Pés Leves", "Pies Ligeros", S("movement-speed", 3)),
        N("health", "APPLE", "Endurance", "Resistência", "Resistencia", S("max-health", 1)),
        N("water_resist", "TURTLE_HELMET", "Dry Skin", "Pele Seca", "Piel Seca", A("passive", "water-damage", -0.25)),
        N("blink_cooldown_2", "COMPASS", "Restless", "Inquieta", "Inquieta", A("blink", "cooldown", -0.5), requires=["blink_cooldown"]),
        N("speed_2", "RABBIT_FOOT", "Phase Runner", "Corredora de Fase", "Corredora de Fase", S("movement-speed", 3), requires=["speed"]),
        N("health_2", "GOLDEN_APPLE", "End Born", "Nascida no Fim", "Nacida en el Fin", S("max-health", 1), requires=["health"]),
        N("armor", "CHAINMAIL_CHESTPLATE", "Shimmering Skin", "Pele Cintilante", "Piel Brillante", S("armor", 1)),
        N("blind_seconds", "BLACK_DYE", "Long Dark", "Escuridão Longa", "Oscuridad Larga", A("passive", "blind-seconds", 0.5)),
        N("rift_nausea", "POISONOUS_POTATO", "Disorienting", "Desorientadora", "Desorientadora", A("end_rift", "nausea", 1)),
        N("double_echo", "END_ROD", "Double Echo", "Eco Duplo", "Eco Doble"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Warped Seer", "summary": "<gray>Seer of the warped forest. Vanishes and reappears like an enderman.",
           "abilities": names({"warped_ray": "Warped Ray", "stare": "Stare", "swap": "Swap", "blink": "Blink", "end_rift": "End Rift"}),
           "shout": {"end_rift": "<light_purple><bold>The End opens!", "kill": "<light_purple>Lost in the void."},
           "descriptions": {"void_gaze": "Stare stuns even if the target isn't looking at you.", "treacherous_swap": "After Swap the target is blinded for 1.5s and your next hit deals +30%.",
                            "double_echo": "Blink has 2 charges. With a charge left, sneak to go back to the Echo."}},
    "pt": {"name": "Warped Seer", "summary": "<gray>Vidente da floresta distorcida. Some e aparece como um enderman.",
           "abilities": names({"warped_ray": "Raio Distorcido", "stare": "Encarar", "swap": "Trocar", "blink": "Piscar", "end_rift": "Fenda do Fim"}),
           "shout": {"end_rift": "<light_purple><bold>O Fim se abre!", "kill": "<light_purple>Perdido no vazio."},
           "descriptions": {"void_gaze": "O Encarar atordoa mesmo se o alvo não estiver olhando pra você.", "treacherous_swap": "Depois de Trocar, o alvo fica cego 1,5s e seu próximo golpe dá +30%.",
                            "double_echo": "O Piscar tem 2 cargas. Com carga sobrando, agache pra voltar pro Eco."}},
    "es": {"name": "Warped Seer", "summary": "<gray>Vidente del bosque distorsionado. Desaparece y aparece como un enderman.",
           "abilities": names({"warped_ray": "Rayo Distorsionado", "stare": "Mirar", "swap": "Intercambio", "blink": "Parpadeo", "end_rift": "Grieta del Fin"}),
           "shout": {"end_rift": "<light_purple><bold>¡El Fin se abre!", "kill": "<light_purple>Perdido en el vacío."},
           "descriptions": {"void_gaze": "Mirar aturde aunque el objetivo no te esté mirando.", "treacherous_swap": "Tras el Intercambio el objetivo queda ciego 1,5s y tu siguiente golpe hace +30%.",
                            "double_echo": "El Parpadeo tiene 2 cargas. Con carga de sobra, agáchate para volver al Eco."}},
}
PARAMS = {
    "en": {"staff-damage": "staff damage", "blind-chance": "blind chance", "blind-seconds": "blind (s)", "water-damage": "water damage", "windup-ticks": "windup (ticks)", "width": "width",
           "slow": "slow (s)", "angle": "eye contact angle", "glow": "glow (s)", "stun": "stun (s)", "weakness": "Weakness (s)", "windup": "windup (s)", "betray-blind": "betrayal blind (s)",
           "betray-window": "betrayal window (s)", "betray-bonus": "betrayal bonus", "echo": "Echo lasts (s)", "interval": "interval (s)", "nausea": "Nausea (s)"},
    "pt": {"staff-damage": "dano do cajado", "blind-chance": "chance de cegar", "blind-seconds": "cegueira (s)", "water-damage": "dano da água", "windup-ticks": "preparo (ticks)", "width": "largura",
           "slow": "lentidão (s)", "angle": "ângulo do olhar", "glow": "brilho (s)", "stun": "atordoado (s)", "weakness": "Weakness (s)", "windup": "preparo (s)", "betray-blind": "cegueira da traição (s)",
           "betray-window": "janela da traição (s)", "betray-bonus": "bônus da traição", "echo": "duração do Eco (s)", "interval": "intervalo (s)", "nausea": "Náusea (s)"},
    "es": {"staff-damage": "daño del bastón", "blind-chance": "probabilidad de cegar", "blind-seconds": "ceguera (s)", "water-damage": "daño del agua", "windup-ticks": "preparación (ticks)", "width": "anchura",
           "slow": "lentitud (s)", "angle": "ángulo de la mirada", "glow": "brillo (s)", "stun": "aturdido (s)", "weakness": "Debilidad (s)", "windup": "preparación (s)", "betray-blind": "ceguera de la traición (s)",
           "betray-window": "ventana de la traición (s)", "betray-bonus": "bonus de la traición", "echo": "duración del Eco (s)", "interval": "intervalo (s)", "nausea": "Náusea (s)"},
}
