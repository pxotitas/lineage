ID = "bog_witch"
HEADER = "# Bog Witch. Each spell leaves its own curse (Rot, Weak, Toad) for curse-seconds. Two curses make the target Cursed: hex-bonus more damage from her and each hit heals hex-heal. Potions she drinks last potion-bonus longer. Cooldowns are seconds."
ABILITIES = """
passive: { hex-bonus: 0.15, hex-heal: 1.0, curse-seconds: 6.0, rot-damage: 1.0, potion-bonus: 0.5 }
mud_wand: { cooldown: 5.0, range: 14.0, speed: 1.4, damage: 5.0, slow: 1.0 }
volatile_brew: { cooldown: 12.0, radius: 3.0, damage: 5.0, reduction: 0.2 }
toad_hex: { cooldown: 18.0, range: 16.0, toad: 2.0, slow: 0.7 }
elixir: { cooldown: 20.0, heal: 6.0, radius: 4.0, speed: 3.0 }
swamp_cauldron: { cooldown: 100.0, range: 16.0, radius: 7.0, duration: 10.0, damage: 5.0, hex-heal: 2.0 }
"""
STATS = "[{ stat: max-health, add: -2 }]"
BRANCHES = [
    ("mud", "MUD", {"en": "Mud", "pt": "Lodo", "es": "Lodo"}),
    ("brews", "BREWING_STAND", {"en": "Brews", "pt": "Poções", "es": "Pociones"}),
    ("curse", "FERMENTED_SPIDER_EYE", {"en": "Curse", "pt": "Maldição", "es": "Maldición"}),
]
NODES = {
    "mud": [
        N("wand_damage", "STICK", "Heavy Mud", "Lodo Pesado", "Lodo Pesado", A("mud_wand", "damage", 0.5), max=3),
        N("wand_range", "SPYGLASS", "Long Throw", "Arremesso Longo", "Lanzamiento Largo", A("mud_wand", "range", 2)),
        N("wand_cooldown", "CLOCK", "Quick Wand", "Varinha Rápida", "Varita Rápida", A("mud_wand", "cooldown", -0.5)),
        N("rot_damage", "SPORE_BLOSSOM", "Rotting Mud", "Lodo Podre", "Lodo Podrido", A("passive", "rot-damage", 0.1), max=3),
        N("curse_seconds", "CLOCK", "Lasting Curse", "Maldição Duradoura", "Maldición Duradera", A("passive", "curse-seconds", 1)),
        N("wand_slow", "SLIME_BALL", "Sticky Mud", "Lodo Pegajoso", "Lodo Pegajoso", A("mud_wand", "slow", 0.5)),
        N("wand_damage_2", "BLAZE_ROD", "Bog Bolt", "Raio do Brejo", "Rayo del Pantano", A("mud_wand", "damage", 0.5), requires=["wand_damage"]),
        N("hex_bonus", "ENDER_EYE", "Evil Eye", "Mau-Olhado", "Mal de Ojo", A("passive", "hex-bonus", 0.03), max=2),
        N("hex_heal", "GLISTERING_MELON_SLICE", "Hungry Hex", "Praga Faminta", "Plaga Hambrienta", A("passive", "hex-heal", 0.2)),
        N("attack", "WOODEN_SWORD", "Witch's Rap", "Pancada de Bruxa", "Golpe de Bruja", S("attack-damage", 0.5)),
        N("speed", "LEATHER_BOOTS", "Swamp Walker", "Andarilha do Brejo", "Caminante del Pantano", S("movement-speed", 3)),
        N("cooldowns", "AMETHYST_SHARD", "Steady Hand", "Mão Firme", "Mano Firme", S("cooldown-reduction", 3)),
        N("deep_rot", "SPORE_BLOSSOM", "Deep Rot", "Podridão Funda", "Podredumbre Honda"),
    ],
    "brews": [
        N("brew_damage", "SPLASH_POTION", "Volatile Mix", "Mistura Volátil", "Mezcla Volátil", A("volatile_brew", "damage", 0.5), max=3),
        N("brew_radius", "BREWING_STAND", "Wide Splash", "Respingo Largo", "Salpicadura Amplia", A("volatile_brew", "radius", 0.3)),
        N("brew_cooldown", "CLOCK", "Quick Brew", "Poção Rápida", "Poción Rápida", A("volatile_brew", "cooldown", -1)),
        N("brew_reduction", "FERMENTED_SPIDER_EYE", "Sapping Brew", "Poção Sugadora", "Poción Succionadora", A("volatile_brew", "reduction", 0.03), max=3),
        N("elixir_heal", "GLISTERING_MELON_SLICE", "Rich Elixir", "Elixir Rico", "Elixir Rico", A("elixir", "heal", 1), max=2),
        N("elixir_radius", "HONEY_BOTTLE", "Shared Swig", "Gole Dividido", "Trago Compartido", A("elixir", "radius", 1)),
        N("elixir_cooldown", "COMPASS", "Quick Swig", "Gole Rápido", "Trago Rápido", A("elixir", "cooldown", -2)),
        N("potion_bonus", "POTION", "Long Draughts", "Goles Longos", "Tragos Largos", A("passive", "potion-bonus", 0.1), max=2),
        N("health", "APPLE", "Witch's Meal", "Refeição de Bruxa", "Comida de Bruja", S("max-health", 1), max=2),
        N("armor", "LEATHER_CHESTPLATE", "Patched Cloak", "Capa Remendada", "Capa Remendada", S("armor", 1)),
        N("elixir_speed", "SUGAR", "Quick Draught", "Gole Ligeiro", "Trago Ligero", A("elixir", "speed", 1)),
        N("health_2", "GOLDEN_APPLE", "Hearty Brew", "Caldo Forte", "Caldo Fuerte", S("max-health", 1), requires=["health"]),
        N("thick_broth", "CAULDRON", "Thick Broth", "Caldo Grosso", "Caldo Espeso"),
    ],
    "curse": [
        N("toad_seconds", "LILY_PAD", "Long Croak", "Coaxar Longo", "Croar Largo", A("toad_hex", "toad", 0.2), max=3),
        N("toad_range", "SPYGLASS", "Far Hex", "Praga Distante", "Plaga Lejana", A("toad_hex", "range", 2)),
        N("toad_cooldown", "CLOCK", "Quick Hex", "Feitiço Rápido", "Hechizo Rápido", A("toad_hex", "cooldown", -1)),
        N("toad_slow", "SLIME_BLOCK", "Heavy Toad", "Sapo Pesado", "Sapo Pesado", A("toad_hex", "slow", 0.05)),
        N("cauldron_radius", "CAULDRON", "Wide Cauldron", "Caldeirão Largo", "Caldero Amplio", A("swamp_cauldron", "radius", 0.5)),
        N("cauldron_duration", "CLOCK", "Long Boil", "Fervura Longa", "Hervor Largo", A("swamp_cauldron", "duration", 1)),
        N("cauldron_damage", "MAGMA_CREAM", "Bursting Bubbles", "Bolhas Explosivas", "Burbujas Explosivas", A("swamp_cauldron", "damage", 0.5)),
        N("cauldron_cooldown", "BEACON", "Hot Cauldron", "Caldeirão Quente", "Caldero Caliente", A("swamp_cauldron", "cooldown", -10)),
        N("cauldron_heal", "GLISTERING_MELON_SLICE", "Feeding Pot", "Panela Faminta", "Olla Hambrienta", A("swamp_cauldron", "hex-heal", 0.5)),
        N("hex_bonus_2", "ENDER_EYE", "Dark Eye", "Olho Sombrio", "Ojo Oscuro", A("passive", "hex-bonus", 0.03), requires=["hex_bonus"]),
        N("health_3", "APPLE", "Cursed Vitality", "Vitalidade Maldita", "Vitalidad Maldita", S("max-health", 1)),
        N("cooldowns_2", "AMETHYST_SHARD", "Old Magic", "Magia Antiga", "Magia Antigua", S("cooldown-reduction", 3)),
        N("contagious_toad", "FROG_SPAWN_EGG", "Contagious Toad", "Sapo Contagioso", "Sapo Contagioso"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Bog Witch", "summary": "<gray>Stacks curses until the prey falls apart.",
           "abilities": names({"mud_wand": "Mud Wand", "volatile_brew": "Volatile Brew", "toad_hex": "Toad Hex", "elixir": "Elixir", "swamp_cauldron": "Swamp Cauldron"}),
           "shout": {"swamp_cauldron": "<dark_green><bold>Bubble, bubble!", "kill": "<dark_green>Cursed."},
           "descriptions": {"deep_rot": "Rot lasts twice as long and each tick heals you 0.5.", "contagious_toad": "When Toad ends, it hops to the nearest enemy within 6 blocks for 1s.",
                            "thick_broth": "In the Cauldron, bubbles heal you 2 and allies inside get Regeneration II."}},
    "pt": {"name": "Bog Witch", "summary": "<gray>Empilha maldições até a presa desmoronar.",
           "abilities": names({"mud_wand": "Varinha de Lodo", "volatile_brew": "Poção Volátil", "toad_hex": "Feitiço do Sapo", "elixir": "Elixir", "swamp_cauldron": "Caldeirão do Pântano"}),
           "shout": {"swamp_cauldron": "<dark_green><bold>Borbulha, borbulha!", "kill": "<dark_green>Amaldiçoado."},
           "descriptions": {"deep_rot": "O Podre dura o dobro e cada tique te cura 0.5.", "contagious_toad": "Quando o Sapo acaba, ele pula pro inimigo mais perto num raio de 6 por 1s.",
                            "thick_broth": "No Caldeirão, as bolhas te curam 2 e os aliados dentro ganham Regeneration II."}},
    "es": {"name": "Bog Witch", "summary": "<gray>Apila maldiciones hasta que la presa se desmorona.",
           "abilities": names({"mud_wand": "Varita de Lodo", "volatile_brew": "Poción Volátil", "toad_hex": "Hechizo del Sapo", "elixir": "Elixir", "swamp_cauldron": "Caldero del Pantano"}),
           "shout": {"swamp_cauldron": "<dark_green><bold>¡Burbujea, burbujea!", "kill": "<dark_green>Maldito."},
           "descriptions": {"deep_rot": "La Podredumbre dura el doble y cada tic te cura 0.5.", "contagious_toad": "Cuando termina el Sapo, salta al enemigo más cercano en 6 bloques por 1s.",
                            "thick_broth": "En el Caldero, las burbujas te curan 2 y los aliados dentro reciben Regeneración II."}},
}
PARAMS = {
    "en": {"hex-bonus": "Cursed damage bonus", "hex-heal": "heal per hit on Cursed", "curse-seconds": "curse duration (s)", "rot-damage": "Rot damage per second", "potion-bonus": "potion duration bonus",
           "speed": "projectile speed", "slow": "slow", "reduction": "damage reduced", "toad": "Toad (s)", "heal": "heal"},
    "pt": {"hex-bonus": "bônus de dano em Amaldiçoado", "hex-heal": "cura por golpe em Amaldiçoado", "curse-seconds": "duração da maldição (s)", "rot-damage": "dano do Podre por segundo", "potion-bonus": "bônus de duração das poções",
           "speed": "velocidade do projétil", "slow": "lentidão", "reduction": "dano reduzido", "toad": "Sapo (s)", "heal": "cura"},
    "es": {"hex-bonus": "bonus de daño en Maldito", "hex-heal": "curación por golpe en Maldito", "curse-seconds": "duración de la maldición (s)", "rot-damage": "daño de la Podredumbre por segundo", "potion-bonus": "bonus de duración de pociones",
           "speed": "velocidad del proyectil", "slow": "lentitud", "reduction": "daño reducido", "toad": "Sapo (s)", "heal": "curación"},
}
