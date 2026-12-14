ID = "herobrine"
HEADER = "# Herobrine (secret, unlocked by Lineage Bosses). Whoever his gaze or the Eternal Night touches is Haunted: only he sees them and they take haunt-bonus more from him. Speed I where the light is dark-light or less, sun-damage more damage in direct sun. Cooldowns are seconds."
ABILITIES = """
passive: { haunt-bonus: 0.15, dark-light: 7.0, sun-damage: 0.2 }
white_gaze: { cooldown: 5.0, range: 12.0, width: 0.4, damage: 6.0, haunt: 8.0 }
apparition: { cooldown: 14.0, range: 18.0, behind: 1.6, ambush-seconds: 3.0, ambush-bonus: 0.4, debt-heal: 3.0 }
punishment: { cooldown: 20.0, range: 20.0, targets: 3, windup-ticks: 16, damage: 8.0 }
vanish: { cooldown: 18.0, seconds: 4.0, shadow-seconds: 8.0, shadow-cooldown: 24.0 }
eternal_night: { cooldown: 100.0, radius: 24.0, duration: 12.0 }
"""
STATS = "[{ stat: movement-speed, add: 0 }]"
BRANCHES = [
    ("haunting", "ENDER_EYE", {"en": "Haunting", "pt": "Assombração", "es": "Acecho"}),
    ("shadow", "WITHER_SKELETON_SKULL", {"en": "Shadow", "pt": "Sombra", "es": "Sombra"}),
    ("storm", "LIGHTNING_ROD", {"en": "Storm", "pt": "Tempestade", "es": "Tormenta"}),
]
NODES = {
    "haunting": [
        N("gaze_damage", "ENDER_EYE", "White Eyes", "Olhos Brancos", "Ojos Blancos", A("white_gaze", "damage", 0.5), max=3),
        N("gaze_range", "SPYGLASS", "Far Stare", "Olhar Distante", "Mirada Lejana", A("white_gaze", "range", 1)),
        N("gaze_cooldown", "CLOCK", "Quick Stare", "Olhar Rápido", "Mirada Rápida", A("white_gaze", "cooldown", -0.5), max=2),
        N("haunt_bonus", "SOUL_LANTERN", "Dread", "Pavor", "Pavor", A("passive", "haunt-bonus", 0.02), max=3),
        N("haunt_seconds", "CLOCK", "Long Dread", "Pavor Longo", "Pavor Largo", A("white_gaze", "haunt", 1), max=2),
        N("night_duration", "CLOCK", "Long Night", "Noite Longa", "Noche Larga", A("eternal_night", "duration", 1)),
        N("night_radius", "SPYGLASS", "Wide Night", "Noite Larga", "Noche Amplia", A("eternal_night", "radius", 2)),
        N("night_cooldown", "BEACON", "Short Day", "Dia Curto", "Día Corto", A("eternal_night", "cooldown", -10)),
        N("gaze_width", "TARGET", "Wide Eyes", "Olhos Largos", "Ojos Anchos", A("white_gaze", "width", 0.1)),
        N("gaze_damage_2", "ENDER_PEARL", "Burning Gaze", "Olhar Ardente", "Mirada Ardiente", A("white_gaze", "damage", 0.5), requires=["gaze_damage"]),
        N("attack", "NETHERITE_SWORD", "Unseen Blade", "Lâmina Invisível", "Hoja Invisible", S("attack-damage", 0.5)),
        N("cooldowns", "AMETHYST_SHARD", "Patient Dread", "Pavor Paciente", "Pavor Paciente", S("cooldown-reduction", 3)),
        N("fear_debt", "SOUL_TORCH", "Fear's Debt", "Dívida de Medo", "Deuda de Miedo"),
    ],
    "shadow": [
        N("appar_range", "SPYGLASS", "Far Step", "Passo Distante", "Paso Lejano", A("apparition", "range", 2)),
        N("appar_cooldown", "CLOCK", "Quick Step", "Passo Rápido", "Paso Rápido", A("apparition", "cooldown", -1), max=3),
        N("ambush_bonus", "IRON_SWORD", "Backstab", "Facada nas Costas", "Puñalada Trapera", A("apparition", "ambush-bonus", 0.05), max=3),
        N("ambush_seconds", "CLOCK", "Patient Blade", "Lâmina Paciente", "Hoja Paciente", A("apparition", "ambush-seconds", 0.5)),
        N("vanish_seconds", "FEATHER", "Long Fade", "Sumiço Longo", "Desvanecer Largo", A("vanish", "seconds", 0.5), max=2),
        N("vanish_cooldown", "COMPASS", "Quick Fade", "Sumiço Rápido", "Desvanecer Rápido", A("vanish", "cooldown", -1)),
        N("speed", "LEATHER_BOOTS", "Night Stalker", "Caçador da Noite", "Cazador Nocturno", S("movement-speed", 3), max=2),
        N("speed_2", "RABBIT_FOOT", "Silent Step", "Passo Silencioso", "Paso Silencioso", S("movement-speed", 3), requires=["speed"]),
        N("sun_resist", "LEATHER_HELMET", "Dark Hood", "Capuz Escuro", "Capucha Oscura", A("passive", "sun-damage", -0.04), max=3),
        N("health", "APPLE", "Cold Blood", "Sangue Frio", "Sangre Fría", S("max-health", 1), max=2),
        N("armor", "IRON_CHESTPLATE", "Shadow Cloak", "Manto de Sombra", "Manto de Sombra", S("armor", 1)),
        N("cooldowns_2", "AMETHYST_SHARD", "Nothing Seen", "Nada Visto", "Nada Visto", S("cooldown-reduction", 3)),
        N("no_shadow", "WITHER_SKELETON_SKULL", "No Shadow", "Sem Sombra", "Sin Sombra"),
    ],
    "storm": [
        N("punish_damage", "LIGHTNING_ROD", "Charged Sky", "Céu Carregado", "Cielo Cargado", A("punishment", "damage", 0.5), max=3),
        N("punish_targets", "ENDER_EYE", "Many Bolts", "Muitos Raios", "Muchos Rayos", A("punishment", "targets", 1)),
        N("punish_range", "SPYGLASS", "Far Sky", "Céu Distante", "Cielo Lejano", A("punishment", "range", 2)),
        N("punish_cooldown", "CLOCK", "Quick Storm", "Tempestade Rápida", "Tormenta Rápida", A("punishment", "cooldown", -1), max=2),
        N("punish_windup", "FEATHER", "Fast Sky", "Céu Rápido", "Cielo Rápido", A("punishment", "windup-ticks", -2)),
        N("punish_damage_2", "COPPER_INGOT", "Thunder Wrath", "Ira do Trovão", "Ira del Trueno", A("punishment", "damage", 0.5), requires=["punish_damage"]),
        N("night_cooldown_2", "BEACON", "Endless Dark", "Escuro Sem Fim", "Oscuridad Sin Fin", A("eternal_night", "cooldown", -5)),
        N("health_2", "APPLE", "Storm Born", "Nascido na Tempestade", "Nacido en la Tormenta", S("max-health", 1), max=2),
        N("armor_2", "IRON_CHESTPLATE", "Static Hide", "Pele Estática", "Piel Estática", S("armor", 1)),
        N("haunt_bonus_2", "SOUL_LANTERN", "Haunting Thunder", "Trovão Assombrado", "Trueno Embrujado", A("passive", "haunt-bonus", 0.02), requires=["haunt_bonus"]),
        N("vanish_cooldown_2", "COMPASS", "Quiet Storm", "Tempestade Quieta", "Tormenta Quieta", A("vanish", "cooldown", -1), requires=["vanish_cooldown"]),
        N("cooldowns_3", "AMETHYST_SHARD", "Sky Breaker", "Quebra-Céu", "Rompe Cielos", S("cooldown-reduction", 3)),
        N("double_bolt", "LIGHTNING_ROD", "Double Bolt", "Raio Duplo", "Rayo Doble"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Herobrine", "summary": "<gray>A white-eyed presence. You never see him arrive.",
           "abilities": names({"white_gaze": "White Gaze", "apparition": "Apparition", "punishment": "Punishment", "vanish": "Vanish", "eternal_night": "Eternal Night"}),
           "shout": {"eternal_night": "<white><bold>Night is forever.", "kill": "<gray>Gone."},
           "descriptions": {"fear_debt": "When a Haunted target dies, Apparition is ready again and you heal 3.", "double_bolt": "Punishment strikes each target twice.",
                            "no_shadow": "Vanish lasts up to 8s or until you attack, and its cooldown becomes 24s."}},
    "pt": {"name": "Herobrine", "summary": "<gray>Uma presença de olhos brancos. Ninguém o vê chegar.",
           "abilities": names({"white_gaze": "Olhar Branco", "apparition": "Aparição", "punishment": "Castigo", "vanish": "Desaparecer", "eternal_night": "Noite Eterna"}),
           "shout": {"eternal_night": "<white><bold>A noite é eterna.", "kill": "<gray>Sumiu."},
           "descriptions": {"fear_debt": "Quando um alvo Assombrado morre, a Aparição fica pronta e você cura 3.", "double_bolt": "O Castigo atinge cada alvo duas vezes.",
                            "no_shadow": "O Desaparecer dura até 8s ou até você atacar, e a recarga vira 24s."}},
    "es": {"name": "Herobrine", "summary": "<gray>Una presencia de ojos blancos. Nadie lo ve llegar.",
           "abilities": names({"white_gaze": "Mirada Blanca", "apparition": "Aparición", "punishment": "Castigo", "vanish": "Desaparecer", "eternal_night": "Noche Eterna"}),
           "shout": {"eternal_night": "<white><bold>La noche es eterna.", "kill": "<gray>Desaparecido."},
           "descriptions": {"fear_debt": "Cuando muere un objetivo Embrujado, la Aparición queda lista y te curas 3.", "double_bolt": "El Castigo golpea a cada objetivo dos veces.",
                            "no_shadow": "Desaparecer dura hasta 8s o hasta que ataques, y la recarga pasa a 24s."}},
}
PARAMS = {
    "en": {"haunt-bonus": "Haunted damage bonus", "dark-light": "dark light level", "sun-damage": "extra damage in sun", "width": "width", "haunt": "Haunt (s)", "behind": "distance behind target", "ambush-seconds": "ambush window (s)",
           "ambush-bonus": "ambush damage bonus", "debt-heal": "Fear's Debt heal", "targets": "targets", "windup-ticks": "charge (ticks)", "seconds": "invisible (s)", "shadow-seconds": "No Shadow invisible (s)", "shadow-cooldown": "No Shadow cooldown (s)", "duration": "duration (s)"},
    "pt": {"haunt-bonus": "bônus de dano em Assombrado", "dark-light": "nível de luz escuro", "sun-damage": "dano extra no sol", "width": "largura", "haunt": "Assombrar (s)", "behind": "distância atrás do alvo", "ambush-seconds": "janela da emboscada (s)",
           "ambush-bonus": "bônus de dano da emboscada", "debt-heal": "cura da Dívida de Medo", "targets": "alvos", "windup-ticks": "carga (ticks)", "seconds": "invisível (s)", "shadow-seconds": "invisível do Sem Sombra (s)", "shadow-cooldown": "recarga do Sem Sombra (s)", "duration": "duração (s)"},
    "es": {"haunt-bonus": "bonus de daño en Embrujado", "dark-light": "nivel de luz oscuro", "sun-damage": "daño extra al sol", "width": "anchura", "haunt": "Acecho (s)", "behind": "distancia detrás del objetivo", "ambush-seconds": "ventana de emboscada (s)",
           "ambush-bonus": "bonus de daño de emboscada", "debt-heal": "curación de Deuda de Miedo", "targets": "objetivos", "windup-ticks": "carga (ticks)", "seconds": "invisible (s)", "shadow-seconds": "invisible de Sin Sombra (s)", "shadow-cooldown": "recarga de Sin Sombra (s)", "duration": "duración (s)"},
}
