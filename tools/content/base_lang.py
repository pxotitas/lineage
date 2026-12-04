import json
import os
ROOT = os.path.join(os.path.dirname(os.path.abspath(__file__)), "../../lineage/src/main/resources/lang")
q = lambda s: json.dumps(s, ensure_ascii=False)

T = {
 "cast.cooldown": ("<red><ability> <gray>in <white><seconds>s", "<red><ability> <gray>em <white><seconds>s", "<red><ability> <gray>en <white><seconds>s"),
 "cast.no-target": ("<red>No target.", "<red>Sem alvo.", "<red>Sin objetivo."),
 "status.blocked.stun": ("<red>You're stunned.", "<red>Você está atordoado.", "<red>Estás aturdido."),
 "status.blocked.grab": ("<red>You're held.", "<red>Você está preso.", "<red>Estás agarrado."),
 "status.blocked.time_stop": ("<red>Time is stopped.", "<red>O tempo está parado.", "<red>El tiempo está detenido."),
 "status.blocked.silence": ("<red>You're silenced.", "<red>Você está silenciado.", "<red>Estás silenciado."),
 "binds.combat-on": ("<green>Combat mode on: keys 1-6 cast abilities.", "<green>Modo de combate ligado: teclas 1-6 usam habilidades.", "<green>Modo de combate activado: teclas 1-6 usan habilidades."),
 "binds.combat-off": ("<gray>Combat mode off.", "<gray>Modo de combate desligado.", "<gray>Modo de combate desactivado."),
 "binds.action.primary_1": ("<yellow>Ability 1 <gray>(<ability>)", "<yellow>Habilidade 1 <gray>(<ability>)", "<yellow>Habilidad 1 <gray>(<ability>)"),
 "binds.action.primary_2": ("<yellow>Ability 2 <gray>(<ability>)", "<yellow>Habilidade 2 <gray>(<ability>)", "<yellow>Habilidad 2 <gray>(<ability>)"),
 "binds.action.primary_3": ("<yellow>Ability 3 <gray>(<ability>)", "<yellow>Habilidade 3 <gray>(<ability>)", "<yellow>Habilidad 3 <gray>(<ability>)"),
 "binds.action.utility": ("<aqua>Utility <gray>(<ability>)", "<aqua>Utilitária <gray>(<ability>)", "<aqua>Utilidad <gray>(<ability>)"),
 "binds.action.ultimate": ("<gold>Ultimate <gray>(<ability>)", "<gold>Ultimate <gray>(<ability>)", "<gold>Definitiva <gray>(<ability>)"),
 "binds.action.form": ("<light_purple>Form <gray>(<ability>)", "<light_purple>Forma <gray>(<ability>)", "<light_purple>Forma <gray>(<ability>)"),
 "binds.action.combat_mode": ("<white>Combat mode", "<white>Modo de combate", "<white>Modo de combate"),
 "binds.trigger.swap_hands": ("F", "F", "F"),
 "binds.trigger.sneak_swap_hands": ("Shift + F", "Shift + F", "Shift + F"),
 "binds.trigger.drop": ("Q (combat mode)", "Q (modo de combate)", "Q (modo de combate)"),
 "binds.trigger.sneak_drop": ("Shift + Q (combat mode)", "Shift + Q (modo de combate)", "Shift + Q (modo de combate)"),
 **{f"binds.trigger.hotbar_{i}": (f"Key {i} (combat mode)", f"Tecla {i} (modo de combate)", f"Tecla {i} (modo de combate)") for i in range(1, 7)},
 "binds.trigger.none": ("None", "Nenhum", "Ninguno"),
 "tree.maxed": ("<gray>Already maxed.", "<gray>Já está no máximo.", "<gray>Ya está al máximo."),
 "tree.no-points": ("<red>Not enough points.", "<red>Pontos insuficientes.", "<red>Puntos insuficientes."),
 "tree.requires": ("<red>Needs the node before it.", "<red>Precisa do nó anterior.", "<red>Necesita el nodo anterior."),
 "tree.tier-locked": ("<red>Spend 3 points per tier below first.", "<red>Gaste 3 pontos por tier abaixo antes.", "<red>Gasta 3 puntos por nivel inferior antes."),
 "tree.group-taken": ("<red>You already chose a keystone.", "<red>Você já escolheu uma keystone.", "<red>Ya elegiste una piedra angular."),
 "tree.unknown": ("<red>Unknown node.", "<red>Nó desconhecido.", "<red>Nodo desconocido."),
 "mount.died": ("<red>Your horse fell. It needs time to come back.", "<red>Seu cavalo caiu. Ele precisa de um tempo pra voltar.", "<red>Tu caballo cayó. Necesita tiempo para volver."),
 "mount.locked": ("<red>Your horse comes back in <seconds>s.", "<red>Seu cavalo volta em <seconds>s.", "<red>Tu caballo vuelve en <seconds>s."),
 "corpse.parts.left_arm": ("<gold>Saint's Left Arm", "<gold>Braço Esquerdo do Santo", "<gold>Brazo Izquierdo del Santo"),
 "corpse.parts.eyes": ("<gold>Saint's Eyes", "<gold>Olhos do Santo", "<gold>Ojos del Santo"),
 "corpse.parts.heart": ("<gold>Saint's Heart", "<gold>Coração do Santo", "<gold>Corazón del Santo"),
 "corpse.parts.spine": ("<gold>Saint's Spine", "<gold>Coluna do Santo", "<gold>Columna del Santo"),
 "corpse.parts.ribcage": ("<gold>Saint's Ribcage", "<gold>Costelas do Santo", "<gold>Costillas del Santo"),
 "corpse.parts.right_arm": ("<gold>Saint's Right Arm", "<gold>Braço Direito do Santo", "<gold>Brazo Derecho del Santo"),
 "corpse.parts.legs": ("<gold>Saint's Legs", "<gold>Pernas do Santo", "<gold>Piernas del Santo"),
 "corpse.parts.ears": ("<gold>Saint's Ears", "<gold>Orelhas do Santo", "<gold>Orejas del Santo"),
 "corpse.parts.head": ("<gold>Saint's Head", "<gold>Cabeça do Santo", "<gold>Cabeza del Santo"),
 "corpse.lore": ("<gray>A part of the Saint's Corpse. Only one exists.", "<gray>Uma parte do Cadáver Santo. Só existe uma.", "<gray>Una parte del Cadáver Santo. Solo existe una."),
 "corpse.chosen": ("<gold>The Saint's Corpse has chosen you.", "<gold>O Cadáver Santo te escolheu.", "<gold>El Cadáver Santo te ha elegido."),
 "corpse.full": ("<gold><bold>The Saint's Corpse is whole.", "<gold><bold>O Cadáver Santo está completo.", "<gold><bold>El Cadáver Santo está completo."),
 "corpse.love-train": ("<gold><bold>D4C: Love Train is yours.", "<gold><bold>D4C: o Love Train é seu.", "<gold><bold>D4C: el Love Train es tuyo."),
 "combat.hud": ("<red>⚔ <white><seconds>s", "<red>⚔ <white><seconds>s", "<red>⚔ <white><seconds>s"),
 "progression.level-up": ("<gold>Level <white><level></white>! <gray>+1 tree point.", "<gold>Nível <white><level></white>! <gray>+1 ponto de árvore.", "<gold>¡Nivel <white><level></white>! <gray>+1 punto de árbol."),
 "menu.back": ("<gray>Back", "<gray>Voltar", "<gray>Volver"),
 "menu.main.title": ("Lineage", "Lineage", "Lineage"),
 "menu.main.no-class": ("<gray>No lineage yet.", "<gray>Nenhuma linhagem ainda.", "<gray>Aún sin linaje."),
 "menu.main.level": ("<gray>Level <white><level>", "<gray>Nível <white><level>", "<gray>Nivel <white><level>"),
 "menu.main.xp": ("<gray>XP <white><xp>/<needed>", "<gray>XP <white><xp>/<needed>", "<gray>XP <white><xp>/<needed>"),
 "menu.main.points": ("<gray>Tree points <white><points>", "<gray>Pontos de árvore <white><points>", "<gray>Puntos de árbol <white><points>"),
 "menu.main.class": ("<gold><class>", "<gold><class>", "<gold><class>"),
 "menu.main.choose": ("<yellow>Choose a lineage", "<yellow>Escolher linhagem", "<yellow>Elegir linaje"),
 "menu.main.tree": ("<green>Skill tree", "<green>Árvore de habilidades", "<green>Árbol de habilidades"),
 "menu.main.binds": ("<aqua>Binds", "<aqua>Atalhos", "<aqua>Atajos"),
 "menu.main.language": ("<white>Language", "<white>Idioma", "<white>Idioma"),
 "menu.classes.title": ("Lineages", "Linhagens", "Linajes"),
 "menu.classes.name": ("<gold><class>", "<gold><class>", "<gold><class>"),
 "menu.classes.saved": ("<gray>Saved progress: level <white><level>", "<gray>Progresso salvo: nível <white><level>", "<gray>Progreso guardado: nivel <white><level>"),
 "menu.classes.current": ("<green>Current lineage", "<green>Linhagem atual", "<green>Linaje actual"),
 "menu.classes.locked": ("<red>Locked", "<red>Bloqueada", "<red>Bloqueado"),
 "menu.classes.pick": ("<yellow>Click to choose", "<yellow>Clique pra escolher", "<yellow>Clic para elegir"),
 "menu.language.title": ("Language", "Idioma", "Idioma"),
 "menu.language.auto": ("<white>Automatic (game language)", "<white>Automático (idioma do jogo)", "<white>Automático (idioma del juego)"),
 "menu.language.name": ("<white>English", "<white>Português (Brasil)", "<white>Español"),
 "menu.binds.title": ("Binds", "Atalhos", "Atajos"),
 "menu.binds.trigger": ("<gray>Key: <white><trigger>", "<gray>Tecla: <white><trigger>", "<gray>Tecla: <white><trigger>"),
 "menu.binds.help": ("<dark_gray>Left/right click to change, shift click to reset", "<dark_gray>Clique esquerdo/direito muda, shift volta ao padrão", "<dark_gray>Clic izquierdo/derecho cambia, shift restablece"),
 "menu.tree.title": ("<class> · Tree", "<class> · Árvore", "<class> · Árbol"),
 "menu.tree.points": ("<green>Points left: <white><points>", "<green>Pontos livres: <white><points>", "<green>Puntos libres: <white><points>"),
 "menu.tree.node": ("<yellow><name>", "<yellow><name>", "<yellow><name>"),
 "menu.tree.keystone": ("<gold>★ <name>", "<gold>★ <name>", "<gold>★ <name>"),
 "menu.tree.rank": ("<gray>Rank <white><rank>/<max></white> · cost <white><cost>", "<gray>Nível <white><rank>/<max></white> · custo <white><cost>", "<gray>Rango <white><rank>/<max></white> · coste <white><cost>"),
 "menu.tree.param": ("<green><value> <gray><param> <dark_gray>(<ability>)", "<green><value> <gray><param> <dark_gray>(<ability>)", "<green><value> <gray><param> <dark_gray>(<ability>)"),
 "menu.tree.stat": ("<green><value> <gray><stat>", "<green><value> <gray><stat>", "<green><value> <gray><stat>"),
 "menu.tree.passive": ("passive", "passiva", "pasiva"),
 "menu.tree.owned": ("<green>Maxed", "<green>Completo", "<green>Completo"),
 "menu.tree.buy": ("<yellow>Click to buy", "<yellow>Clique pra comprar", "<yellow>Clic para comprar"),
 "command.selected": ("<green>You are now <gold><class></gold>.", "<green>Agora você é <gold><class></gold>.", "<green>Ahora eres <gold><class></gold>."),
 "command.unknown-class": ("<red>Unknown lineage <class>.", "<red>Linhagem desconhecida: <class>.", "<red>Linaje desconocido: <class>."),
 "command.locked": ("<red><class> is locked.", "<red><class> está bloqueada.", "<red><class> está bloqueado."),
 "command.no-class": ("<red>Choose a lineage first.", "<red>Escolha uma linhagem antes.", "<red>Elige un linaje antes."),
 "command.language": ("<green>Language updated.", "<green>Idioma atualizado.", "<green>Idioma actualizado."),
 "command.reset": ("<green>Skill tree reset.", "<green>Árvore resetada.", "<green>Árbol reiniciado."),
 "command.usage": ("<gray>/lineage [select|tree|binds|lang|reset]", "<gray>/lineage [select|tree|binds|lang|reset]", "<gray>/lineage [select|tree|binds|lang|reset]"),
}
STATS = {"max-health": ("max health", "vida máxima", "vida máxima"), "movement-speed": ("% speed", "% velocidade", "% velocidad"),
 "attack-speed": ("attack speed", "velocidade de ataque", "velocidad de ataque"), "attack-damage": ("attack damage", "dano de ataque", "daño de ataque"),
 "armor": ("armour", "armadura", "armadura"), "knockback-resistance": ("knockback resistance", "resistência a repulsão", "resistencia al empuje"),
 "tenacity": ("tenacity", "tenacidade", "tenacidad"), "hunt": ("hunt XP", "XP de caça", "XP de caza"), "cooldown-reduction": ("% cooldown reduction", "% redução de recarga", "% reducción de recarga")}
PARAMS = {"cooldown": ("cooldown (s)", "recarga (s)", "recarga (s)"), "damage": ("damage", "dano", "daño"), "range": ("range", "alcance", "alcance"),
 "reach": ("reach", "alcance", "alcance"), "duration": ("duration (s)", "duração (s)", "duración (s)"), "knockback": ("knockback", "repulsão", "empuje"),
 "radius": ("radius", "raio", "radio"), "speed": ("speed", "velocidade", "velocidad"), "interval-ticks": ("hit interval (ticks)", "intervalo dos golpes (ticks)", "intervalo de golpes (ticks)"),
 "finisher-knockback": ("final push", "empurrão final", "empuje final"), "strength": ("strength", "força", "fuerza"), "burn": ("burn (s)", "queimadura (s)", "quemadura (s)"),
 "stun": ("stun (s)", "atordoamento (s)", "aturdimiento (s)"), "root": ("root (s)", "enraizar (s)", "enraizar (s)"), "slow": ("slow", "lentidão", "lentitud"),
 "silence": ("silence (s)", "silêncio (s)", "silencio (s)"), "count": ("count", "quantidade", "cantidad"), "level": ("level", "nível", "nivel")}
TRAINING = [("Training", "Treino", "Entrenamiento"), ("<gray>A jab and a roll. Learn the binds here.", "<gray>Um jab e um rolamento. Aprenda os atalhos aqui.", "<gray>Un jab y una voltereta. Aprende los atajos aquí."),
 ("Jab", "Jab", "Jab"), ("Roll", "Rolamento", "Voltereta"), ("Basics", "Básico", "Básico")]

for i, locale in enumerate(["en-US", "pt-BR", "es-ES"]):
    tree = {}
    for key, values in T.items():
        node = tree
        parts = key.split(".")
        for p in parts[:-1]:
            node = node.setdefault(p, {})
        node[parts[-1]] = values[i]
    def dump(d, indent=0):
        out = []
        for k, v in d.items():
            if isinstance(v, dict):
                out.append(" " * indent + f"{k}:"); out += dump(v, indent + 2)
            else:
                out.append(" " * indent + f"{k}: {q(v)}")
        return out
    lines = dump(tree)
    lines += ["stats:"] + [f"  {k}: {q(v[i])}" for k, v in STATS.items()]
    lines += ["classes:", "  training:", f"    name: {q(TRAINING[0][i])}", f"    summary: {q(TRAINING[1][i])}", "    abilities:",
              f"      jab:", f"        name: {q(TRAINING[2][i])}", f"      roll:", f"        name: {q(TRAINING[3][i])}",
              "    tree:", "      branches:", f"        basics: {q(TRAINING[4][i])}"]
    lines += ["params:"] + [f"  {k}: {q(v[i])}" for k, v in PARAMS.items()]
    open(f"{ROOT}/{locale}.yml", "w").write("\n".join(lines) + "\n")
print("ok")
