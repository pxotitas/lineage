ID = "deepdelver"
HEADER = "# Deepdelver. Child of Stone: Night Vision and Haste I underground, underground-bonus damage there, Weakness I in direct sun. Pick hits add pick-damage and Cracks (max-cracks, crack-seconds); Tremor spends them. Cooldowns are seconds."
ABILITIES = """
passive: { pick-damage: 2.0, underground-bonus: 0.15, crack-hit: 1, crack-seconds: 6.0, max-cracks: 3 }
pick_strike: { cooldown: 5.0, windup-ticks: 5, range: 3.0, degrees: 60.0, damage: 6.0, cracks: 2 }
tremor: { cooldown: 16.0, windup-ticks: 8, radius: 4.0, damage: 5.0, lift: 0.6, stun: 0.5, crack-damage: 2.0, full-stun: 1.2, shard-radius: 3.0, shard-damage: 3.0, fault-length: 8.0, fault-damage: 4.0 }
cave_in: { cooldown: 20.0, range: 14.0, radius: 3.0, windup-ticks: 12, damage: 9.0, slow: 2.0, cracks: 1 }
seismic_sense: { cooldown: 18.0, radius: 24.0, seconds: 5.0, speed: 4.0, echo-bonus: 0.1 }
mountain_heart: { cooldown: 100.0, duration: 10.0, radius: 6.0, quake-scale: 1.0 }
"""
STATS = "[{ stat: armor, add: 2 }, { stat: movement-speed, add: -3 }]"
BRANCHES = [
    ("pick", "IRON_PICKAXE", {"en": "Pick", "pt": "Picareta", "es": "Pico"}),
    ("quake", "POINTED_DRIPSTONE", {"en": "Quake", "pt": "Terremoto", "es": "Terremoto"}),
    ("depth", "DEEPSLATE", {"en": "Depth", "pt": "Fundura", "es": "Profundidad"}),
]
NODES = {
    "pick": [
        N("pick_damage", "IRON_PICKAXE", "Heavy Pick", "Picareta Pesada", "Pico Pesado", A("pick_strike", "damage", 0.5), max=3),
        N("pick_range", "SPYGLASS", "Long Swing", "Golpe Longo", "Golpe Largo", A("pick_strike", "range", 0.3)),
        N("pick_angle", "COMPASS", "Wide Swing", "Golpe Largo de Lado", "Golpe Ancho", A("pick_strike", "degrees", 10)),
        N("pick_edge", "GOLDEN_PICKAXE", "Sharp Tip", "Ponta Afiada", "Punta Afilada", A("passive", "pick-damage", 0.5)),
        N("crack_seconds", "CLOCK", "Deep Cracks", "Rachaduras Fundas", "Grietas Hondas", A("passive", "crack-seconds", 1)),
        N("pick_cooldown", "RECOVERY_COMPASS", "Quick Pick", "Picareta Rápida", "Pico Rápido", A("pick_strike", "cooldown", -0.5)),
        N("pick_cracks", "COBBLESTONE", "Splitting Blow", "Golpe Rachante", "Golpe Rajante", A("pick_strike", "cracks", 1)),
        N("pick_damage_2", "DIAMOND_PICKAXE", "Crushing Pick", "Picareta Esmagadora", "Pico Aplastante", A("pick_strike", "damage", 0.5), requires=["pick_damage"]),
        N("underground_bonus", "DEEPSLATE", "Cave Dweller", "Moradora da Caverna", "Morador de Cueva", A("passive", "underground-bonus", 0.03)),
        N("pick_windup", "FLINT", "Quick Swing", "Golpe Rápido", "Golpe Rápido", A("pick_strike", "windup-ticks", -1)),
        N("pick_edge_2", "NETHERITE_PICKAXE", "Netherite Tip", "Ponta de Netherite", "Punta de Netherita", A("passive", "pick-damage", 0.5), requires=["pick_edge"]),
        N("cooldowns", "AMETHYST_SHARD", "Steady Hands", "Mãos Firmes", "Manos Firmes", S("cooldown-reduction", 3)),
        N("shatter", "CRACKED_DEEPSLATE_BRICKS", "Shatter", "Estilhaçar", "Estallar"),
    ],
    "quake": [
        N("tremor_damage", "DRIPSTONE_BLOCK", "Rumbling", "Estrondo", "Estruendo", A("tremor", "damage", 0.5), max=3),
        N("tremor_radius", "TNT", "Wide Quake", "Terremoto Largo", "Terremoto Amplio", A("tremor", "radius", 0.5)),
        N("tremor_stun", "ANVIL", "Staggering", "Cambaleante", "Tambaleante", A("tremor", "stun", 0.1)),
        N("crack_damage", "CRACKED_STONE_BRICKS", "Fault Damage", "Dano de Falha", "Daño de Falla", A("tremor", "crack-damage", 0.5)),
        N("full_stun", "IRON_BLOCK", "Rattled", "Abalada", "Sacudida", A("tremor", "full-stun", 0.2)),
        N("tremor_cooldown", "CLOCK", "Quick Tremor", "Tremor Rápido", "Temblor Rápido", A("tremor", "cooldown", -1)),
        N("cave_damage", "POINTED_DRIPSTONE", "Heavy Rocks", "Pedras Pesadas", "Rocas Pesadas", A("cave_in", "damage", 0.5)),
        N("cave_radius", "STONE", "Wide Cave-In", "Desabamento Largo", "Derrumbe Amplio", A("cave_in", "radius", 0.5)),
        N("cave_slow", "COBWEB", "Buried", "Soterrada", "Enterrada", A("cave_in", "slow", 0.5)),
        N("cave_cooldown", "COMPASS", "Quick Cave-In", "Desabamento Rápido", "Derrumbe Rápido", A("cave_in", "cooldown", -1)),
        N("tremor_damage_2", "MOSSY_COBBLESTONE", "Aftershock", "Réplica", "Réplica", A("tremor", "damage", 0.5), requires=["tremor_damage"]),
        N("cave_range", "ECHO_SHARD", "Far Cave-In", "Desabamento Distante", "Derrumbe Lejano", A("cave_in", "range", 2)),
        N("fault_line", "CRACKED_STONE_BRICKS", "Fault Line", "Falha Geológica", "Falla Geológica"),
    ],
    "depth": [
        N("health", "APPLE", "Stout", "Parruda", "Robusta", S("max-health", 1), max=3),
        N("armor", "IRON_CHESTPLATE", "Stone Skin", "Pele de Pedra", "Piel de Piedra", S("armor", 1)),
        N("sense_radius", "SCULK_SENSOR", "Wide Sense", "Sentido Largo", "Sentido Amplio", A("seismic_sense", "radius", 3)),
        N("sense_seconds", "GLOWSTONE_DUST", "Lasting Glow", "Brilho Duradouro", "Brillo Duradero", A("seismic_sense", "seconds", 1)),
        N("sense_cooldown", "CLOCK", "Quick Sense", "Sentido Rápido", "Sentido Rápido", A("seismic_sense", "cooldown", -1)),
        N("heart_duration", "RAW_IRON", "Long Mountain", "Montanha Longa", "Montaña Larga", A("mountain_heart", "duration", 2)),
        N("heart_cooldown", "BEACON", "Old Mountain", "Montanha Antiga", "Montaña Antigua", A("mountain_heart", "cooldown", -10)),
        N("health_2", "GOLDEN_APPLE", "Mountain Blood", "Sangue da Montanha", "Sangre de Montaña", S("max-health", 1), requires=["health"]),
        N("armor_2", "NETHERITE_CHESTPLATE", "Bedrock Skin", "Pele de Bedrock", "Piel de Lecho", S("armor", 1), requires=["armor"]),
        N("heart_scale", "TNT", "Final Quake", "Terremoto Final", "Terremoto Final", A("mountain_heart", "quake-scale", 0.2)),
        N("speed", "LEATHER_BOOTS", "Tunnel Rat", "Rata de Túnel", "Rata de Túnel", S("movement-speed", 3)),
        N("heart_radius", "STONE", "Wide Mountain", "Montanha Larga", "Montaña Ancha", A("mountain_heart", "radius", 1)),
        N("deep_echo", "SCULK_SHRIEKER", "Deep Echo", "Eco Profundo", "Eco Profundo"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Deepdelver", "summary": "<gray>Miner born under the stone. Every pick blow cracks her enemies a little more.",
           "abilities": names({"pick_strike": "Pick Strike", "tremor": "Tremor", "cave_in": "Cave-In", "seismic_sense": "Seismic Sense", "mountain_heart": "Heart of the Mountain"}),
           "shout": {"mountain_heart": "<gray><bold>The mountain wakes!", "kill": "<gray>Buried."},
           "descriptions": {"shatter": "A Tremor that spends 3 Cracks sends shards into enemies within 3 blocks of the target.", "fault_line": "Tremor also splits the ground in an 8 block line ahead.",
                            "deep_echo": "Enemies revealed by Seismic Sense get a Crack and take 10% more damage from you while they glow."}},
    "pt": {"name": "Deepdelver", "summary": "<gray>Mineira nascida debaixo da pedra. Cada golpe de picareta racha mais os inimigos.",
           "abilities": names({"pick_strike": "Picaretada", "tremor": "Tremor", "cave_in": "Desabamento", "seismic_sense": "Sentido Sísmico", "mountain_heart": "Coração da Montanha"}),
           "shout": {"mountain_heart": "<gray><bold>A montanha acordou!", "kill": "<gray>Soterrado."},
           "descriptions": {"shatter": "O Tremor que gasta 3 Rachaduras solta estilhaços em quem estiver a até 3 blocos do alvo.", "fault_line": "O Tremor também abre uma fenda em linha de 8 blocos à frente.",
                            "deep_echo": "Inimigos revelados pelo Sentido Sísmico ganham 1 Rachadura e levam +10% de dano seu enquanto brilham."}},
    "es": {"name": "Deepdelver", "summary": "<gray>Minera nacida bajo la piedra. Cada golpe de pico agrieta más a sus enemigos.",
           "abilities": names({"pick_strike": "Picotazo", "tremor": "Temblor", "cave_in": "Derrumbe", "seismic_sense": "Sentido Sísmico", "mountain_heart": "Corazón de la Montaña"}),
           "shout": {"mountain_heart": "<gray><bold>¡La montaña despierta!", "kill": "<gray>Enterrado."},
           "descriptions": {"shatter": "El Temblor que gasta 3 Grietas lanza astillas a quien esté a 3 bloques del objetivo.", "fault_line": "El Temblor también abre el suelo en una línea de 8 bloques.",
                            "deep_echo": "Los enemigos revelados por el Sentido Sísmico reciben 1 Grieta y sufren +10% de daño tuyo mientras brillan."}},
}
PARAMS = {
    "en": {"pick-damage": "pick damage", "underground-bonus": "underground damage bonus", "crack-hit": "Cracks per pick hit", "crack-seconds": "Cracks last (s)", "max-cracks": "max Cracks",
           "windup-ticks": "windup (ticks)", "degrees": "angle", "cracks": "Cracks", "lift": "lift", "stun": "stun (s)", "crack-damage": "damage per Crack", "full-stun": "stun at full Cracks (s)",
           "shard-radius": "shard radius", "shard-damage": "shard damage", "fault-length": "fault length", "fault-damage": "fault damage", "slow": "slow (s)", "seconds": "glow (s)",
           "speed": "Speed (s)", "echo-bonus": "echo damage bonus", "quake-scale": "final quake power"},
    "pt": {"pick-damage": "dano da picareta", "underground-bonus": "bônus de dano subterrâneo", "crack-hit": "Rachaduras por golpe", "crack-seconds": "duração das Rachaduras (s)", "max-cracks": "Rachaduras máximas",
           "windup-ticks": "preparo (ticks)", "degrees": "ângulo", "cracks": "Rachaduras", "lift": "impulso", "stun": "atordoado (s)", "crack-damage": "dano por Rachadura", "full-stun": "atordoado com Rachaduras cheias (s)",
           "shard-radius": "raio dos estilhaços", "shard-damage": "dano dos estilhaços", "fault-length": "comprimento da fenda", "fault-damage": "dano da fenda", "slow": "lentidão (s)", "seconds": "brilho (s)",
           "speed": "Speed (s)", "echo-bonus": "bônus de dano do eco", "quake-scale": "força do terremoto final"},
    "es": {"pick-damage": "daño del pico", "underground-bonus": "bonus de daño subterráneo", "crack-hit": "Grietas por golpe", "crack-seconds": "duración de las Grietas (s)", "max-cracks": "Grietas máximas",
           "windup-ticks": "preparación (ticks)", "degrees": "ángulo", "cracks": "Grietas", "lift": "impulso", "stun": "aturdido (s)", "crack-damage": "daño por Grieta", "full-stun": "aturdido con Grietas llenas (s)",
           "shard-radius": "radio de las astillas", "shard-damage": "daño de las astillas", "fault-length": "longitud de la falla", "fault-damage": "daño de la falla", "slow": "lentitud (s)", "seconds": "brillo (s)",
           "speed": "Speed (s)", "echo-bonus": "bonus de daño del eco", "quake-scale": "fuerza del terremoto final"},
}
