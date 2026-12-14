ID = "sculk_warden"
HEADER = "# Sculk Warden. Child of Sculk: never sets off sensors, immune to Darkness, Slowness I in direct sun. Enemies within listen-range who run or fight become Heard for heard-seconds and take heard-bonus more damage from her. Cooldowns are seconds."
ABILITIES = """
passive: { heard-bonus: 0.2, heard-seconds: 4.0, listen-range: 16.0, catalyst-range: 8.0, catalyst-heal: 3.0, catalyst-seconds: 2.0 }
echo_blade: { cooldown: 5.0, range: 3.5, degrees: 100.0, damage: 6.0, darkness: 2.0 }
sonic_shriek: { cooldown: 14.0, windup-ticks: 20, range: 16.0, width: 0.8, damage: 9.0, push: 1.0, awaken-cooldown: 4.0 }
sculk_grasp: { cooldown: 18.0, windup-ticks: 8, radius: 6.0, damage: 3.0, pull: 1.0, weakness: 3.0 }
echolocate: { cooldown: 20.0, radius: 20.0, seconds: 6.0, speed: 4.0 }
awakening: { cooldown: 100.0, duration: 10.0, scale: 0.3, armor: 4.0 }
"""
STATS = "[{ stat: armor, add: 1 }]"
BRANCHES = [
    ("shriek", "ECHO_SHARD", {"en": "Shriek", "pt": "Grito", "es": "Grito"}),
    ("sculk", "SCULK", {"en": "Sculk", "pt": "Sculk", "es": "Sculk"}),
    ("listen", "SCULK_SENSOR", {"en": "Listening", "pt": "Escuta", "es": "Escucha"}),
]
NODES = {
    "shriek": [
        N("shriek_damage", "ECHO_SHARD", "Booming", "Estrondoso", "Atronador", A("sonic_shriek", "damage", 0.5), max=3),
        N("shriek_range", "SPYGLASS", "Far Boom", "Estrondo Longo", "Estruendo Largo", A("sonic_shriek", "range", 2)),
        N("shriek_width", "SCULK_VEIN", "Wide Boom", "Estrondo Largo", "Estruendo Ancho", A("sonic_shriek", "width", 0.2)),
        N("blade_damage", "IRON_SWORD", "Echoing Edge", "Fio Ressoante", "Filo Resonante", A("echo_blade", "damage", 0.5)),
        N("blade_range", "COMPASS", "Long Blade", "Lâmina Longa", "Hoja Larga", A("echo_blade", "range", 0.3)),
        N("shriek_cooldown", "CLOCK", "Quick Shriek", "Grito Rápido", "Grito Rápido", A("sonic_shriek", "cooldown", -1)),
        N("blade_darkness", "INK_SAC", "Deafening Edge", "Fio Ensurdecedor", "Filo Ensordecedor", A("echo_blade", "darkness", 1)),
        N("shriek_damage_2", "ECHO_SHARD", "Thunderous", "Trovejante", "Atronador Mayor", A("sonic_shriek", "damage", 0.5), requires=["shriek_damage"]),
        N("shriek_charge", "FEATHER", "Quick Charge", "Carga Rápida", "Carga Rápida", A("sonic_shriek", "windup-ticks", -2)),
        N("blade_angle", "DIAMOND_SWORD", "Wide Arc", "Arco Largo", "Arco Amplio", A("echo_blade", "degrees", 15)),
        N("shriek_push", "PISTON", "Shockwave", "Onda de Choque", "Onda de Choque", A("sonic_shriek", "push", 0.2)),
        N("cooldowns", "AMETHYST_SHARD", "Steady Pulse", "Pulso Firme", "Pulso Firme", S("cooldown-reduction", 3)),
        N("reverberation", "RECOVERY_COMPASS", "Reverberation", "Reverberação", "Reverberación"),
    ],
    "sculk": [
        N("health", "APPLE", "Sculk Body", "Corpo de Sculk", "Cuerpo de Sculk", S("max-health", 1), max=3),
        N("armor", "IRON_CHESTPLATE", "Sculk Hide", "Pele de Sculk", "Piel de Sculk", S("armor", 1)),
        N("grasp_damage", "SCULK_CATALYST", "Hungry Sculk", "Sculk Faminto", "Sculk Hambriento", A("sculk_grasp", "damage", 0.5)),
        N("grasp_radius", "SCULK", "Wide Grasp", "Garra Larga", "Zarpa Amplia", A("sculk_grasp", "radius", 0.5)),
        N("grasp_weakness", "FERMENTED_SPIDER_EYE", "Draining Grasp", "Garra Drenante", "Zarpa Drenante", A("sculk_grasp", "weakness", 1)),
        N("grasp_cooldown", "CLOCK", "Quick Grasp", "Garra Rápida", "Zarpa Rápida", A("sculk_grasp", "cooldown", -1)),
        N("health_2", "GOLDEN_APPLE", "Warden Body", "Corpo de Warden", "Cuerpo de Warden", S("max-health", 1), requires=["health"]),
        N("armor_2", "NETHERITE_CHESTPLATE", "Ancient City", "Cidade Antiga", "Ciudad Antigua", S("armor", 1), requires=["armor"]),
        N("grasp_pull", "LEAD", "Tight Grasp", "Garra Apertada", "Zarpa Apretada", A("sculk_grasp", "pull", 0.2)),
        N("awaken_duration", "CLOCK", "Long Awakening", "Despertar Longo", "Despertar Largo", A("awakening", "duration", 2)),
        N("awaken_cooldown", "BEACON", "Light Sleeper", "Sono Leve", "Sueño Ligero", A("awakening", "cooldown", -10)),
        N("speed", "LEATHER_BOOTS", "Silent Step", "Passo Silencioso", "Paso Silencioso", S("movement-speed", 3)),
        N("catalyst", "SCULK_CATALYST", "Catalyst", "Catalisador", "Catalizador"),
    ],
    "listen": [
        N("heard_bonus", "SCULK_SENSOR", "Keen Ears", "Ouvidos Atentos", "Oídos Atentos", A("passive", "heard-bonus", 0.03), max=3),
        N("heard_seconds", "CLOCK", "Lingering Echo", "Eco Persistente", "Eco Persistente", A("passive", "heard-seconds", 1)),
        N("listen_range", "CALIBRATED_SCULK_SENSOR", "Wide Ears", "Ouvidos Largos", "Oídos Amplios", A("passive", "listen-range", 3)),
        N("echo_radius", "SPYGLASS", "Wide Pulse", "Pulso Largo", "Pulso Amplio", A("echolocate", "radius", 3)),
        N("echo_seconds", "GLOWSTONE_DUST", "Long Pulse", "Pulso Longo", "Pulso Largo Duradero", A("echolocate", "seconds", 1)),
        N("echo_cooldown", "COMPASS", "Quick Pulse", "Pulso Rápido", "Pulso Rápido", A("echolocate", "cooldown", -2)),
        N("step", "LEATHER_BOOTS", "Light Feet", "Pés Leves", "Pies Ligeros", S("movement-speed", 3)),
        N("step_2", "RABBIT_FOOT", "Phantom Step", "Passo Fantasma", "Paso Fantasma", S("movement-speed", 3), requires=["step"]),
        N("awaken_scale", "SCULK_SHRIEKER", "Towering", "Imponente", "Imponente", A("awakening", "scale", 0.1)),
        N("awaken_armor", "IRON_BLOCK", "Armoured Awakening", "Despertar Blindado", "Despertar Blindado", A("awakening", "armor", 2)),
        N("echo_speed", "FEATHER", "Hunter's Rush", "Corrida da Caçadora", "Carrera de Cazadora", A("echolocate", "speed", 2)),
        N("blade_cooldown", "CLOCK", "Quick Blade", "Lâmina Rápida", "Hoja Rápida", A("echo_blade", "cooldown", -0.5)),
        N("shadow", "BLACK_DYE", "Shadow", "Sombra", "Sombra"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Sculk Warden", "summary": "<gray>Listener of the deep dark. The sculk knows her as one of its own.",
           "abilities": names({"echo_blade": "Echo Blade", "sonic_shriek": "Sonic Shriek", "sculk_grasp": "Sculk Grasp", "echolocate": "Echolocate", "awakening": "Awakening"}),
           "shout": {"awakening": "<dark_aqua><bold>The deep dark wakes!", "kill": "<dark_aqua>Silenced."},
           "descriptions": {"reverberation": "Sonic Shriek echoes along the same line 1s later for half damage.", "catalyst": "When something dies within 8 blocks you heal 3 and your cooldowns drop 2s.",
                            "shadow": "Sneaking in the dark makes you invisible."}},
    "pt": {"name": "Sculk Warden", "summary": "<gray>Ouvinte do deep dark. O sculk reconhece ela como parte dele.",
           "abilities": names({"echo_blade": "Lâmina do Eco", "sonic_shriek": "Grito Sônico", "sculk_grasp": "Garra de Sculk", "echolocate": "Ecolocalizar", "awakening": "Despertar"}),
           "shout": {"awakening": "<dark_aqua><bold>O deep dark acordou!", "kill": "<dark_aqua>Silenciado."},
           "descriptions": {"reverberation": "O Grito Sônico ecoa na mesma linha 1s depois, com metade do dano.", "catalyst": "Quando algo morre a até 8 blocos, você cura 3 e suas recargas caem 2s.",
                            "shadow": "Agachada no escuro você fica invisível."}},
    "es": {"name": "Sculk Warden", "summary": "<gray>Oyente del deep dark. El sculk la reconoce como suya.",
           "abilities": names({"echo_blade": "Hoja del Eco", "sonic_shriek": "Grito Sónico", "sculk_grasp": "Zarpa de Sculk", "echolocate": "Ecolocalizar", "awakening": "Despertar"}),
           "shout": {"awakening": "<dark_aqua><bold>¡El deep dark despierta!", "kill": "<dark_aqua>Silenciado."},
           "descriptions": {"reverberation": "El Grito Sónico resuena en la misma línea 1s después con la mitad de daño.", "catalyst": "Cuando algo muere a 8 bloques, te curas 3 y tus recargas bajan 2s.",
                            "shadow": "Agachada en la oscuridad te vuelves invisible."}},
}
PARAMS = {
    "en": {"heard-bonus": "Heard damage bonus", "heard-seconds": "Heard lasts (s)", "listen-range": "listening range", "catalyst-range": "Catalyst range", "catalyst-heal": "Catalyst heal",
           "catalyst-seconds": "Catalyst cooldown cut (s)", "degrees": "angle", "darkness": "Darkness (s)", "windup-ticks": "charge (ticks)", "width": "width", "push": "push",
           "awaken-cooldown": "cooldown while Awake (s)", "pull": "pull", "weakness": "Weakness (s)", "seconds": "outline (s)", "speed": "Speed (s)", "scale": "size", "armor": "armor"},
    "pt": {"heard-bonus": "bônus de dano em Ouvidos", "heard-seconds": "duração do Ouvido (s)", "listen-range": "alcance da escuta", "catalyst-range": "alcance do Catalisador", "catalyst-heal": "cura do Catalisador",
           "catalyst-seconds": "corte de recarga do Catalisador (s)", "degrees": "ângulo", "darkness": "Darkness (s)", "windup-ticks": "carga (ticks)", "width": "largura", "push": "empurrão",
           "awaken-cooldown": "recarga no Despertar (s)", "pull": "puxão", "weakness": "Weakness (s)", "seconds": "contorno (s)", "speed": "Speed (s)", "scale": "tamanho", "armor": "armadura"},
    "es": {"heard-bonus": "bonus de daño en Oídos", "heard-seconds": "duración del Oído (s)", "listen-range": "alcance de escucha", "catalyst-range": "alcance del Catalizador", "catalyst-heal": "curación del Catalizador",
           "catalyst-seconds": "recorte de recarga del Catalizador (s)", "degrees": "ángulo", "darkness": "Oscuridad (s)", "windup-ticks": "carga (ticks)", "width": "anchura", "push": "empuje",
           "awaken-cooldown": "recarga en Despertar (s)", "pull": "tirón", "weakness": "Debilidad (s)", "seconds": "contorno (s)", "speed": "Speed (s)", "scale": "tamaño", "armor": "armadura"},
}
