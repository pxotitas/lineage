ID = "gunslinger"
HEADER = "# Gunslinger. Endless Ammo: the crossbow never spends bolts, bolts deal bolt-bonus more, gold ore has gold-chance of extra gold. One heart less. Cooldowns are seconds."
ABILITIES = """
passive: { bolt-bonus: 0.25, gold-chance: 0.5 }
sawed_off: { cooldown: 7.0, pellets: 8, spread: 35, range: 6.0, damage: 1.2, close-bonus: 0.5, recoil: 3.0, knockback: 0.6, second-delay-ticks: 6 }
dynamite: { cooldown: 12.0, speed: 0.9, fuse: 1.5, radius: 3.0, damage: 8.0, knockback: 1.0 }
lasso: { cooldown: 14.0, range: 12, damage: 2.0, pull: 1.0, root: 0.5 }
roll: { cooldown: 8.0, distance: 4.0, reload: 0.3 }
high_noon: { cooldown: 90.0, range: 30, arc: 90, aim: 2.0, self-slow: 0.5, damage: 12.0 }
"""
STATS = "[{ stat: max-health, add: -2 }]"
BRANCHES = [
    ("trigger", "CROSSBOW", {"en": "Trigger", "pt": "Gatilho", "es": "Gatillo"}),
    ("powder", "TNT", {"en": "Powder", "pt": "Pólvora", "es": "Pólvora"}),
    ("outlaw", "LEAD", {"en": "Outlaw", "pt": "Fora da Lei", "es": "Forajido"}),
]
NODES = {
    "trigger": [
        N("pellet_damage", "IRON_NUGGET", "Buckshot", "Chumbo Grosso", "Perdigón Grueso", A("sawed_off", "damage", 0.1), max=3),
        N("pellets", "GUNPOWDER", "Packed Shell", "Cartucho Cheio", "Cartucho Lleno", A("sawed_off", "pellets", 1)),
        N("close_bonus", "IRON_SWORD", "Point Blank", "À Queima-Roupa", "A Quemarropa", A("sawed_off", "close-bonus", 0.15)),
        N("bolt_bonus", "ARROW", "Hard Bolts", "Virotes Duros", "Virotes Duros", A("passive", "bolt-bonus", 0.05)),
        N("range", "SPYGLASS", "Longer Barrel", "Cano Mais Longo", "Cañón Más Largo", A("sawed_off", "range", 1)),
        N("tight_spread", "TARGET", "Choke", "Estrangulador", "Estrangulador", A("sawed_off", "spread", -5)),
        N("sawed_cooldown", "CLOCK", "Quick Reload", "Recarga Rápida", "Recarga Rápida", A("sawed_off", "cooldown", -0.5)),
        N("pellet_damage_2", "GOLD_NUGGET", "Slugs", "Balotes", "Balas Sólidas", A("sawed_off", "damage", 0.1), requires=["pellet_damage"]),
        N("sawed_knockback", "PISTON", "Stopping Power", "Poder de Parada", "Poder de Parada", A("sawed_off", "knockback", 0.2)),
        N("attack_speed", "GOLDEN_AXE", "Fast Fingers", "Dedos Rápidos", "Dedos Rápidos", S("attack-speed", 0.1)),
        N("noon_damage", "BELL", "Showdown", "Acerto de Contas", "Ajuste de Cuentas", A("high_noon", "damage", 2)),
        N("noon_aim", "ENDER_EYE", "Quick Eye", "Olho Rápido", "Ojo Rápido", A("high_noon", "aim", -0.3)),
        N("double_barrel", "NETHERITE_SCRAP", "Double Barrel", "Dois Canos", "Doble Cañón"),
    ],
    "powder": [
        N("dynamite_damage", "TNT", "Bigger Bang", "Estrondo Maior", "Estruendo Mayor", A("dynamite", "damage", 1), max=3),
        N("dynamite_radius", "FIRE_CHARGE", "Wide Blast", "Explosão Larga", "Explosión Amplia", A("dynamite", "radius", 0.5)),
        N("dynamite_fuse", "STRING", "Short Fuse", "Pavio Curto", "Mecha Corta", A("dynamite", "fuse", -0.2)),
        N("dynamite_speed", "FEATHER", "Strong Arm", "Braço Forte", "Brazo Fuerte", A("dynamite", "speed", 0.2)),
        N("dynamite_knockback", "PISTON", "Shockwave", "Onda de Choque", "Onda Expansiva", A("dynamite", "knockback", 0.3)),
        N("dynamite_cooldown", "CLOCK", "Spare Sticks", "Bananas Extras", "Cartuchos Extra", A("dynamite", "cooldown", -1)),
        N("health", "APPLE", "Thick Skin", "Couro Grosso", "Piel Gruesa", S("max-health", 1)),
        N("dynamite_damage_2", "TNT_MINECART", "Nitro", "Nitro", "Nitro", A("dynamite", "damage", 1), requires=["dynamite_damage"]),
        N("armor", "LEATHER_CHESTPLATE", "Duster Coat", "Sobretudo", "Guardapolvo", S("armor", 1)),
        N("cooldowns", "AMETHYST_SHARD", "Ready for More", "Pronta pra Mais", "Lista para Más", S("cooldown-reduction", 3)),
        N("dynamite_radius_2", "CREEPER_HEAD", "Mining Charge", "Carga de Mineração", "Carga Minera", A("dynamite", "radius", 0.5), requires=["dynamite_radius"]),
        N("gold_chance", "RAW_GOLD", "Prospector", "Garimpeira", "Buscadora de Oro", A("passive", "gold-chance", 0.15)),
        N("sticky", "SLIME_BALL", "Sticky Dynamite", "Dinamite Grudenta", "Dinamita Pegajosa"),
    ],
    "outlaw": [
        N("lasso_range", "LEAD", "Long Rope", "Corda Longa", "Cuerda Larga", A("lasso", "range", 2), max=3),
        N("lasso_root", "COBWEB", "Hogtie", "Amarrado", "Amarrado", A("lasso", "root", 0.2)),
        N("lasso_cooldown", "CLOCK", "Quick Toss", "Arremesso Rápido", "Lanzamiento Rápido", A("lasso", "cooldown", -1)),
        N("roll_distance", "RABBIT_FOOT", "Long Roll", "Rolamento Longo", "Rodada Larga", A("roll", "distance", 1)),
        N("roll_reload", "GUNPOWDER", "Reload on the Move", "Recarregar Rolando", "Recargar Rodando", A("roll", "reload", 0.1)),
        N("roll_cooldown", "COMPASS", "Light Boots", "Botas Leves", "Botas Ligeras", A("roll", "cooldown", -1)),
        N("health_2", "GOLDEN_APPLE", "Tough Hide", "Couro Curtido", "Cuero Curtido", S("max-health", 1)),
        N("lasso_range_2", "FISHING_ROD", "Lariat", "Laçada", "Lazada", A("lasso", "range", 2), requires=["lasso_range"]),
        N("speed", "LEATHER_BOOTS", "Spurs", "Esporas", "Espuelas", S("movement-speed", 3)),
        N("tenacity", "OBSIDIAN", "Hard to Catch", "Difícil de Pegar", "Difícil de Atrapar", S("tenacity", 0.1)),
        N("knockback", "ANVIL", "Planted", "Plantada", "Plantada", S("knockback-resistance", 0.1)),
        N("noon_cooldown", "RECOVERY_COMPASS", "Every Day at Noon", "Todo Dia ao Meio-Dia", "Cada Día a Mediodía", A("high_noon", "cooldown", -8)),
        N("bounty", "GOLD_INGOT", "Bounty", "Recompensa", "Recompensa"),
    ],
}
def names(t): return {k: {"name": v} for k, v in t.items()}
LANG = {
    "en": {"name": "Gunslinger", "summary": "<gray>A badlands outlaw. Shotgun blasts, dynamite and a lasso.",
           "abilities": names({"sawed_off": "Sawed-Off", "dynamite": "Dynamite", "lasso": "Lasso", "roll": "Roll", "high_noon": "High Noon"}),
           "shout": {"high_noon": "<gold><bold>It's high noon.", "kill": "<gold>Dead or alive."},
           "descriptions": {"double_barrel": "The Sawed-Off fires a second blast right after, without the kick.", "sticky": "Dynamite sticks to the first enemy it touches.",
                            "bounty": "Killing a player takes half of High Noon's remaining cooldown away."}},
    "pt": {"name": "Gunslinger", "summary": "<gray>Uma fora da lei das terras áridas. Escopeta, dinamite e laço.",
           "abilities": names({"sawed_off": "Cano Serrado", "dynamite": "Dinamite", "lasso": "Laço", "roll": "Rolamento", "high_noon": "High Noon"}),
           "shout": {"high_noon": "<gold><bold>É meio-dia.", "kill": "<gold>Viva ou morta."},
           "descriptions": {"double_barrel": "O Cano Serrado dispara de novo logo depois, sem coice.", "sticky": "A dinamite gruda no primeiro inimigo que encosta.",
                            "bounty": "Matar um jogador corta pela metade o que falta da recarga do High Noon."}},
    "es": {"name": "Gunslinger", "summary": "<gray>Una forajida de las tierras áridas. Escopeta, dinamita y lazo.",
           "abilities": names({"sawed_off": "Recortada", "dynamite": "Dinamita", "lasso": "Lazo", "roll": "Rodada", "high_noon": "High Noon"}),
           "shout": {"high_noon": "<gold><bold>Es mediodía.", "kill": "<gold>Viva o muerta."},
           "descriptions": {"double_barrel": "La Recortada dispara otra vez justo después, sin retroceso.", "sticky": "La dinamita se pega al primer enemigo que toca.",
                            "bounty": "Matar a un jugador quita la mitad de la recarga restante de High Noon."}},
}
PARAMS = {
    "en": {"bolt-bonus": "bolt bonus", "gold-chance": "extra gold chance", "pellets": "pellets", "spread": "spread (degrees)", "close-bonus": "point blank bonus",
           "recoil": "kick (blocks)", "second-delay-ticks": "second blast delay (ticks)", "fuse": "fuse (s)", "distance": "distance (blocks)", "reload": "reload",
           "arc": "arc (degrees)", "aim": "aim (s)", "self-slow": "slow while aiming"},
    "pt": {"bolt-bonus": "bônus dos virotes", "gold-chance": "chance de ouro extra", "pellets": "chumbos", "spread": "abertura (graus)", "close-bonus": "bônus à queima-roupa",
           "recoil": "coice (blocos)", "second-delay-ticks": "atraso do segundo tiro (ticks)", "fuse": "pavio (s)", "distance": "distância (blocos)", "reload": "recarga",
           "arc": "arco (graus)", "aim": "mira (s)", "self-slow": "lentidão mirando"},
    "es": {"bolt-bonus": "bonus de virotes", "gold-chance": "probabilidad de oro extra", "pellets": "perdigones", "spread": "apertura (grados)", "close-bonus": "bonus a quemarropa",
           "recoil": "retroceso (bloques)", "second-delay-ticks": "retraso del segundo disparo (ticks)", "fuse": "mecha (s)", "distance": "distancia (bloques)", "reload": "recarga",
           "arc": "arco (grados)", "aim": "puntería (s)", "self-slow": "lentitud al apuntar"},
}
