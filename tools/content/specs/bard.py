ID = "bard"
HEADER = "# Bard. Notes and songs build Rhythm (max 4, gone after rhythm-seconds): each point makes songs rhythm-bonus bigger and longer. Luck II, iron golems are kin. Cooldowns are seconds."
ABILITIES = """
passive: { rhythm-bonus: 0.08, rhythm-seconds: 8.0 }
sharp_note: { cooldown: 5.0, range: 16.0, speed: 1.5, damage: 5.0, solo-bonus: 0.5 }
war_hymn: { cooldown: 22.0, radius: 8.0, duration: 6.0 }
dissonance: { cooldown: 14.0, radius: 8.0, duration: 4.0, silence: 1.5 }
lullaby: { cooldown: 20.0, radius: 8.0, duration: 3.0, regen: 4.0, slow: 0.5 }
symphony: { cooldown: 100.0, radius: 10.0, duration: 10.0, damage: 2.0, slow: 0.3 }
"""
STATS = "[{ stat: max-health, add: -2 }]"
BRANCHES = [
    ("melody", "NOTE_BLOCK", {"en": "Melody", "pt": "Melodia", "es": "Melodía"}),
    ("harmony", "GOAT_HORN", {"en": "Harmony", "pt": "Harmonia", "es": "Armonía"}),
    ("discord", "JUKEBOX", {"en": "Discord", "pt": "Dissonância", "es": "Disonancia"}),
]
NODES = {
    "melody": [
        N("note_damage", "NOTE_BLOCK", "Sharp Notes", "Notas Afiadas", "Notas Afiladas", A("sharp_note", "damage", 0.5), max=3),
        N("note_range", "SPYGLASS", "Carrying Voice", "Voz Projetada", "Voz Proyectada", A("sharp_note", "range", 2)),
        N("note_cooldown", "CLOCK", "Quick Fingers", "Dedos Rápidos", "Dedos Rápidos", A("sharp_note", "cooldown", -0.5), max=2),
        N("rhythm_bonus", "JUKEBOX", "Steady Beat", "Batida Firme", "Ritmo Firme", A("passive", "rhythm-bonus", 0.01), max=3),
        N("rhythm_seconds", "CLOCK", "Long Beat", "Batida Longa", "Ritmo Largo", A("passive", "rhythm-seconds", 1), max=2),
        N("note_speed", "FEATHER", "Fast Notes", "Notas Rápidas", "Notas Rápidas", A("sharp_note", "speed", 0.1)),
        N("note_damage_2", "AMETHYST_SHARD", "Piercing Pitch", "Tom Penetrante", "Tono Penetrante", A("sharp_note", "damage", 0.5), requires=["note_damage"]),
        N("attack", "STICK", "Baton", "Batuta", "Batuta", S("attack-damage", 0.5)),
        N("speed", "LEATHER_BOOTS", "Dancing Feet", "Pés de Dança", "Pies de Baile", S("movement-speed", 3)),
        N("health", "APPLE", "Hearty Voice", "Voz Forte", "Voz Fuerte", S("max-health", 1)),
        N("armor", "LEATHER_CHESTPLATE", "Stage Costume", "Traje de Palco", "Traje de Escenario", S("armor", 1)),
        N("cooldowns", "AMETHYST_SHARD", "Perfect Pitch", "Ouvido Absoluto", "Oído Absoluto", S("cooldown-reduction", 3)),
        N("solo", "GOAT_HORN", "Solo", "Solo", "Solo"),
    ],
    "harmony": [
        N("hymn_radius", "GOAT_HORN", "Loud Hymn", "Hino Alto", "Himno Fuerte", A("war_hymn", "radius", 0.5), max=3),
        N("hymn_duration", "CLOCK", "Long Hymn", "Hino Longo", "Himno Largo", A("war_hymn", "duration", 1), max=2),
        N("hymn_cooldown", "COMPASS", "Quick Hymn", "Hino Rápido", "Himno Rápido", A("war_hymn", "cooldown", -1), max=2),
        N("lullaby_regen", "GLISTERING_MELON_SLICE", "Soothing Song", "Canção Calmante", "Canción Calmante", A("lullaby", "regen", 1), max=2),
        N("lullaby_radius", "HONEY_BOTTLE", "Wide Cradle", "Berço Largo", "Cuna Amplia", A("lullaby", "radius", 0.5)),
        N("lullaby_duration", "CLOCK", "Deep Sleep", "Sono Profundo", "Sueño Profundo", A("lullaby", "duration", 0.5)),
        N("lullaby_cooldown", "BEACON", "Quick Cradle", "Berço Rápido", "Cuna Rápida", A("lullaby", "cooldown", -1)),
        N("lullaby_slow", "SOUL_SAND", "Heavy Eyelids", "Pálpebras Pesadas", "Párpados Pesados", A("lullaby", "slow", 0.05)),
        N("health_2", "GOLDEN_APPLE", "Warm Voice", "Voz Calorosa", "Voz Cálida", S("max-health", 1)),
        N("armor_2", "IRON_CHESTPLATE", "Padded Coat", "Casaco Acolchoado", "Abrigo Acolchado", S("armor", 1)),
        N("speed_2", "RABBIT_FOOT", "Troubadour", "Trovador", "Trovador", S("movement-speed", 3)),
        N("cooldowns_2", "AMETHYST_SHARD", "Long Tour", "Turnê Longa", "Gira Larga", S("cooldown-reduction", 3)),
        N("band", "NOTE_BLOCK", "The Band", "A Banda", "La Banda"),
    ],
    "discord": [
        N("diss_radius", "JUKEBOX", "Wide Clash", "Choque Largo", "Choque Amplio", A("dissonance", "radius", 0.5), max=3),
        N("diss_duration", "CLOCK", "Lingering Chord", "Acorde Persistente", "Acorde Persistente", A("dissonance", "duration", 1), max=2),
        N("diss_silence", "ECHO_SHARD", "Sour Note", "Nota Azeda", "Nota Agria", A("dissonance", "silence", 0.2), max=2),
        N("diss_cooldown", "COMPASS", "Quick Clash", "Choque Rápido", "Choque Rápido", A("dissonance", "cooldown", -1)),
        N("symphony_radius", "NOTE_BLOCK", "Big Stage", "Palco Grande", "Escenario Grande", A("symphony", "radius", 0.5)),
        N("symphony_duration", "CLOCK", "Long Set", "Show Longo", "Show Largo", A("symphony", "duration", 1)),
        N("symphony_damage", "BLAZE_POWDER", "Loud Finale", "Final Barulhento", "Final Ruidoso", A("symphony", "damage", 0.5)),
        N("symphony_cooldown", "BEACON", "Encore Ready", "Bis Pronto", "Bis Listo", A("symphony", "cooldown", -10)),
        N("symphony_slow", "SOUL_SAND", "Heavy Beat", "Batida Pesada", "Ritmo Pesado", A("symphony", "slow", 0.05)),
        N("note_damage_3", "NOTE_BLOCK", "Tritone", "Trítono", "Tritono", A("sharp_note", "damage", 0.5)),
        N("health_3", "APPLE", "Stage Presence", "Presença de Palco", "Presencia de Escenario", S("max-health", 1)),
        N("cooldowns_3", "AMETHYST_SHARD", "Never Out of Tune", "Sempre Afinado", "Siempre Afinado", S("cooldown-reduction", 3)),
        N("encore", "MUSIC_DISC_CAT", "Encore", "Bis", "Bis"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Bard", "summary": "<gray>Keeps the beat and bends the fight to the song.",
           "abilities": names({"sharp_note": "Sharp Note", "war_hymn": "War Hymn", "dissonance": "Dissonance", "lullaby": "Lullaby", "symphony": "Symphony"}),
           "shout": {"symphony": "<light_purple><bold>Take it from the top!", "kill": "<light_purple>Fin."},
           "descriptions": {"solo": "With no ally within 10 blocks, Sharp Note deals 50% more and Rhythm goes up to 6.", "band": "War Hymn also gives allies Resistance I and Regeneration I.",
                            "encore": "After you play a song, it repeats 3s later at half strength."}},
    "pt": {"name": "Bard", "summary": "<gray>Segura o ritmo e dobra a luta pra música.",
           "abilities": names({"sharp_note": "Nota Afiada", "war_hymn": "Hino de Guerra", "dissonance": "Dissonância", "lullaby": "Cantiga de Ninar", "symphony": "Sinfonia"}),
           "shout": {"symphony": "<light_purple><bold>Do começo!", "kill": "<light_purple>Fim."},
           "descriptions": {"solo": "Sem aliado a 10 blocos, a Nota Afiada causa 50% a mais e o Ritmo vai até 6.", "band": "O Hino de Guerra também dá Resistance I e Regeneration I aos aliados.",
                            "encore": "Depois de tocar uma música, ela repete 3s depois com metade da força."}},
    "es": {"name": "Bard", "summary": "<gray>Mantiene el ritmo y dobla la pelea a la música.",
           "abilities": names({"sharp_note": "Nota Afilada", "war_hymn": "Himno de Guerra", "dissonance": "Disonancia", "lullaby": "Canción de Cuna", "symphony": "Sinfonía"}),
           "shout": {"symphony": "<light_purple><bold>¡Desde el principio!", "kill": "<light_purple>Fin."},
           "descriptions": {"solo": "Sin aliados a 10 bloques, la Nota Afilada causa 50% más y el Ritmo llega a 6.", "band": "El Himno de Guerra también da Resistencia I y Regeneración I a los aliados.",
                            "encore": "Después de tocar una canción, se repite 3s después con la mitad de fuerza."}},
}
PARAMS = {
    "en": {"rhythm-bonus": "song bonus per Rhythm", "rhythm-seconds": "Rhythm lasts (s)", "speed": "note speed", "solo-bonus": "Solo damage bonus", "silence": "Silence (s)", "regen": "Regeneration (s)", "slow": "slow"},
    "pt": {"rhythm-bonus": "bônus das músicas por Ritmo", "rhythm-seconds": "duração do Ritmo (s)", "speed": "velocidade da nota", "solo-bonus": "bônus de dano do Solo", "silence": "Silence (s)", "regen": "Regeneration (s)", "slow": "lentidão"},
    "es": {"rhythm-bonus": "bonus de canciones por Ritmo", "rhythm-seconds": "duración del Ritmo (s)", "speed": "velocidad de la nota", "solo-bonus": "bonus de daño del Solo", "silence": "Silencio (s)", "regen": "Regeneración (s)", "slow": "lentitud"},
}
