ID = "pale_watcher"
HEADER = "# Pale Guardian. Loose when nobody within watch-range looks at her (Speed I, bonus damage), Firm when watched (less damage taken). Strength I at night, Weakness I in daylight outdoors. Cooldowns are seconds."
ABILITIES = """
passive: { loose-bonus: 0.15, firm-reduction: 0.2, watch-range: 24.0 }
pale_cut: { cooldown: 5.0, distance: 3.0, dash: 1.1, damage: 6.0, refund: 2.0 }
watching_eye: { cooldown: 12.0, range: 20.0, seconds: 8.0, mark-bonus: 0.25, mark-flat: 2.0, hold-seconds: 1.5 }
root_snare: { cooldown: 16.0, range: 16.0, windup-ticks: 8, root: 2.0, damage: 3.0 }
creaking_form: { cooldown: 24.0, seconds: 4.0, exit-ticks: 40 }
creaking_heart: { cooldown: 100.0, duration: 10.0, radius: 8.0, creakings: 2 }
"""
STATS = "[{ stat: max-health, add: 0 }]"
BRANCHES = [
    ("hunt", "BOW", {"en": "Hunt", "pt": "Caça", "es": "Caza"}),
    ("bark", "PALE_OAK_LOG", {"en": "Bark", "pt": "Casca", "es": "Corteza"}),
    ("vigil", "ENDER_EYE", {"en": "Vigil", "pt": "Vigília", "es": "Vigilia"}),
]
NODES = {
    "hunt": [
        N("cut_damage", "IRON_SWORD", "Sharp Wood", "Madeira Afiada", "Madera Afilada", A("pale_cut", "damage", 0.5), max=3),
        N("cut_distance", "FEATHER", "Long Dash", "Investida Longa", "Embestida Larga", A("pale_cut", "distance", 0.5)),
        N("cut_cooldown", "CLOCK", "Quick Cut", "Corte Rápido", "Corte Rápido", A("pale_cut", "cooldown", -0.5)),
        N("cut_refund", "SHEARS", "Hungry Edge", "Fio Faminto", "Filo Hambriento", A("pale_cut", "refund", 0.5)),
        N("eye_seconds", "CLOCK", "Long Watch", "Olhar Longo", "Mirada Larga", A("watching_eye", "seconds", 1)),
        N("eye_range", "SPYGLASS", "Far Eye", "Olho Distante", "Ojo Lejano", A("watching_eye", "range", 2)),
        N("eye_cooldown", "COMPASS", "Quick Eye", "Olho Rápido", "Ojo Rápido", A("watching_eye", "cooldown", -1)),
        N("cut_damage_2", "DIAMOND_SWORD", "Pale Edge", "Fio Pálido", "Filo Pálido", A("pale_cut", "damage", 0.5), requires=["cut_damage"]),
        N("mark_flat", "TARGET", "Marked Prey", "Presa Marcada", "Presa Marcada", A("watching_eye", "mark-flat", 0.5)),
        N("loose_bonus", "RABBIT_FOOT", "Loose Limbs", "Membros Soltos", "Miembros Sueltos", A("passive", "loose-bonus", 0.03), max=2),
        N("speed", "LEATHER_BOOTS", "Silent Step", "Passo Silencioso", "Paso Silencioso", S("movement-speed", 3)),
        N("cooldowns", "AMETHYST_SHARD", "Steady Watch", "Vigia Firme", "Vigía Firme", S("cooldown-reduction", 3)),
        N("piercing_gaze", "ENDER_EYE", "Piercing Gaze", "Olhar Penetrante", "Mirada Penetrante"),
    ],
    "bark": [
        N("health", "APPLE", "Hard Bark", "Casca Dura", "Corteza Dura", S("max-health", 1), max=3),
        N("armor", "IRON_CHESTPLATE", "Resin Skin", "Pele de Resina", "Piel de Resina", S("armor", 1)),
        N("firm_reduction", "SHIELD", "Firm Stance", "Postura Firme", "Postura Firme", A("passive", "firm-reduction", 0.03), max=2),
        N("root_damage", "VINE", "Biting Roots", "Raízes Mordentes", "Raíces Mordientes", A("root_snare", "damage", 0.5)),
        N("root_seconds", "CLOCK", "Deep Roots", "Raízes Fundas", "Raíces Profundas", A("root_snare", "root", 0.3)),
        N("root_cooldown", "COMPASS", "Quick Roots", "Raízes Rápidas", "Raíces Rápidas", A("root_snare", "cooldown", -1)),
        N("root_range", "SPYGLASS", "Far Roots", "Raízes Distantes", "Raíces Lejanas", A("root_snare", "range", 2)),
        N("health_2", "GOLDEN_APPLE", "Heartwood", "Cerne", "Duramen", S("max-health", 1), requires=["health"]),
        N("armor_2", "NETHERITE_CHESTPLATE", "Petrified", "Petrificada", "Petrificada", S("armor", 1), requires=["armor"]),
        N("form_seconds", "PALE_OAK_SAPLING", "Long Stillness", "Quietude Longa", "Quietud Larga", A("creaking_form", "seconds", 0.5)),
        N("form_cooldown", "CLOCK", "Short Stillness", "Quietude Curta", "Quietud Corta", A("creaking_form", "cooldown", -2)),
        N("speed_2", "RABBIT_FOOT", "Creeping", "Rastejante", "Reptante", S("movement-speed", 3)),
        N("hold", "LEAD", "Hold", "Prender", "Atar"),
    ],
    "vigil": [
        N("watch_range", "SPYGLASS", "Wide Sight", "Visão Ampla", "Vista Amplia", A("passive", "watch-range", 4)),
        N("eye_bonus", "ENDER_EYE", "Hateful Eye", "Olho Odioso", "Ojo Odioso", A("watching_eye", "mark-bonus", 0.03), max=3),
        N("heart_duration", "CLOCK", "Long Heartbeat", "Batida Longa", "Latido Largo", A("creaking_heart", "duration", 1)),
        N("heart_radius", "SCULK_SENSOR", "Wide Heart", "Coração Largo", "Corazón Amplio", A("creaking_heart", "radius", 0.5)),
        N("heart_cooldown", "BEACON", "Light Sleeper", "Sono Leve", "Sueño Ligero", A("creaking_heart", "cooldown", -10)),
        N("heart_creakings", "PALE_OAK_LOG", "Third Creaking", "Terceiro Creaking", "Tercer Creaking", A("creaking_heart", "creakings", 1)),
        N("loose_2", "FEATHER", "Unseen Edge", "Fio Invisível", "Filo Invisible", A("passive", "loose-bonus", 0.03), requires=["loose_bonus"]),
        N("eye_seconds_2", "CLOCK", "Patient Watch", "Vigília Paciente", "Vigilia Paciente", A("watching_eye", "seconds", 1), requires=["eye_seconds"]),
        N("speed_3", "LEATHER_BOOTS", "Night Stride", "Passada Noturna", "Zancada Nocturna", S("movement-speed", 3)),
        N("damage", "IRON_SWORD", "Night Hunter", "Caçadora Noturna", "Cazadora Nocturna", S("attack-damage", 0.5)),
        N("health_3", "APPLE", "Watcher's Bark", "Casca da Vigia", "Corteza de Vigía", S("max-health", 1)),
        N("cooldowns_2", "AMETHYST_SHARD", "Endless Watch", "Vigia Eterna", "Vigía Eterna", S("cooldown-reduction", 3)),
        N("unblinking", "SCULK_SHRIEKER", "Unblinking", "Sem Piscar", "Sin Parpadear"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Pale Guardian", "summary": "<gray>Moves when no one looks. Holds when someone does.",
           "abilities": names({"pale_cut": "Pale Cut", "watching_eye": "Watching Eye", "root_snare": "Root Snare", "creaking_form": "Creaking Form", "creaking_heart": "Creaking Heart"}),
           "shout": {"creaking_heart": "<white><bold>The heart beats.", "kill": "<gray>Still."},
           "descriptions": {"piercing_gaze": "The Marked target takes 25% more damage from you.", "hold": "Marking a target also roots it for 1.5s.",
                            "unblinking": "When the Marked target dies, the mark passes to the nearest enemy."}},
    "pt": {"name": "Pale Guardian", "summary": "<gray>Se move quando ninguém olha. Firme quando alguém olha.",
           "abilities": names({"pale_cut": "Corte Pálido", "watching_eye": "Olho Vigilante", "root_snare": "Laço de Raízes", "creaking_form": "Forma de Creaking", "creaking_heart": "Coração Rangente"}),
           "shout": {"creaking_heart": "<white><bold>O coração bate.", "kill": "<gray>Quieto."},
           "descriptions": {"piercing_gaze": "O alvo Marcado leva 25% a mais de dano seu.", "hold": "Marcar um alvo também o prende por 1.5s.",
                            "unblinking": "Quando o alvo Marcado morre, a marca passa pro inimigo mais próximo."}},
    "es": {"name": "Pale Guardian", "summary": "<gray>Se mueve cuando nadie mira. Firme cuando alguien mira.",
           "abilities": names({"pale_cut": "Corte Pálido", "watching_eye": "Ojo Vigilante", "root_snare": "Lazo de Raíces", "creaking_form": "Forma de Creaking", "creaking_heart": "Corazón Crujiente"}),
           "shout": {"creaking_heart": "<white><bold>El corazón late.", "kill": "<gray>Quieto."},
           "descriptions": {"piercing_gaze": "El objetivo Marcado recibe 25% más de daño tuyo.", "hold": "Marcar un objetivo también lo inmoviliza 1.5s.",
                            "unblinking": "Cuando muere el objetivo Marcado, la marca pasa al enemigo más cercano."}},
}
PARAMS = {
    "en": {"loose-bonus": "Loose damage bonus", "firm-reduction": "Firm damage reduction", "watch-range": "watch range", "distance": "dash distance", "dash": "dash speed", "refund": "cooldown refund (s)",
           "mark-bonus": "Mark damage bonus", "mark-flat": "Mark flat damage", "hold-seconds": "Hold root (s)", "windup-ticks": "delay (ticks)", "root": "Root (s)", "exit-ticks": "exit Speed (ticks)", "creakings": "creakings"},
    "pt": {"loose-bonus": "bônus de dano Solta", "firm-reduction": "redução de dano Firme", "watch-range": "alcance da vigia", "distance": "distância da investida", "dash": "velocidade da investida", "refund": "devolução de recarga (s)",
           "mark-bonus": "bônus de dano da Marca", "mark-flat": "dano fixo da Marca", "hold-seconds": "prisão do Prender (s)", "windup-ticks": "atraso (ticks)", "root": "Root (s)", "exit-ticks": "Speed na saída (ticks)", "creakings": "creakings"},
    "es": {"loose-bonus": "bonus de daño Suelta", "firm-reduction": "reducción de daño Firme", "watch-range": "alcance de vigía", "distance": "distancia de embestida", "dash": "velocidad de embestida", "refund": "devolución de recarga (s)",
           "mark-bonus": "bonus de daño de la Marca", "mark-flat": "daño fijo de la Marca", "hold-seconds": "inmovilización de Atar (s)", "windup-ticks": "retraso (ticks)", "root": "Inmovilizar (s)", "exit-ticks": "Speed al salir (ticks)", "creakings": "creakings"},
}
