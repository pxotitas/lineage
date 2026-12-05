"""Regenerates lang/*.yml and classes/<id>.yml from base_lang.py and every spec in specs/. Run: python3 tools/content/build.py"""
import glob, importlib.util, json, os, runpy

HERE = os.path.dirname(os.path.abspath(__file__))
RES = os.path.join(HERE, "../../lineage/src/main/resources")
SLOTS = [(1, 2), (1, 4), (1, 6), (2, 1), (2, 3), (2, 5), (2, 7), (3, 2), (3, 4), (3, 6), (4, 3), (4, 5), (5, 4)]
MAX = [3, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, None]
LOC = {"en": "en-US", "pt": "pt-BR", "es": "es-ES"}


def A(ability, param, add): return f"{{ ability: {ability}, param: {param}, add: {add} }}"
def P(ability, param, pct): return f"{{ ability: {ability}, param: {param}, percent: {pct} }}"
def S(stat, add): return f"{{ stat: {stat}, add: {add} }}"


def N(id, icon, en, pt, es, *mods, max=None, cost=None, requires=None):
    return dict(id=id, icon=icon, names=(en, pt, es), mods=list(mods), max=max, cost=cost, requires=requires)


def q(s): return json.dumps(s, ensure_ascii=False)


def node_line(n, branch, index):
    tier, column = SLOTS[index]
    parts = [f"branch: {branch}", f"tier: {tier}", f"column: {column}"]
    if index == 12:
        parts += ["group: keystone", f"cost: {n['cost'] or 3}"]
    elif n["cost"]:
        parts.append(f"cost: {n['cost']}")
    else:
        parts.append(f"max: {n['max'] or MAX[index]}")
    if n["requires"]:
        parts.append(f"requires: [{', '.join(n['requires'])}]")
    en, pt, es = n["names"]
    parts.append(f"icon: {n['icon']}")
    parts.append(f"name: {{ en-US: {q(en)}, pt-BR: {q(pt)}, es-ES: {q(es)} }}")
    if n["mods"]:
        parts.append(f"modifiers: [{', '.join(n['mods'])}]")
    return f"    {n['id']}: {{ {', '.join(parts)} }}"


YAML_BOOLEANS = {"y", "n", "yes", "no", "on", "off", "true", "false"}


def dump(value, indent):
    out = []
    for key, v in value.items():
        if str(key).lower() in YAML_BOOLEANS:
            raise SystemExit(f"lang key '{key}' reads as a boolean in YAML 1.1, rename it")
        if isinstance(v, dict):
            out.append(" " * indent + f"{key}:")
            out += dump(v, indent + 2)
        else:
            out.append(" " * indent + f"{key}: {q(v)}")
    return out


def load(path):
    spec = importlib.util.spec_from_file_location("spec", path)
    m = importlib.util.module_from_spec(spec)
    m.__dict__.update(A=A, P=P, S=S, N=N)
    spec.loader.exec_module(m)
    return m


def class_yaml(m):
    lines = [m.HEADER.strip(), "abilities:"] + ["  " + l.strip() for l in m.ABILITIES.strip().splitlines()]
    lines += ["", f"stats: {m.STATS}", "", "tree:"]
    lines.append(f"  branches: [{', '.join(b[0] for b in m.BRANCHES)}]")
    lines.append(f"  branch-icons: {{ {', '.join(f'{b[0]}: {b[1]}' for b in m.BRANCHES)} }}")
    lines.append("  nodes:")
    ids = [n["id"] for b in m.BRANCHES for n in m.NODES[b[0]]]
    dupes = {i for i in ids if ids.count(i) > 1}
    assert not dupes, f"{m.ID}: duplicate node ids {dupes}"
    for branch, _, _ in m.BRANCHES:
        nodes = m.NODES[branch]
        assert len(nodes) == 13, f"{m.ID}.{branch} has {len(nodes)} nodes"
        lines += [node_line(n, branch, i) for i, n in enumerate(nodes)]
    with open(f"{RES}/classes/{m.ID}.yml", "w") as f:
        f.write("\n".join(lines) + "\n")


def class_lang(m, short):
    lang = dict(m.LANG[short])
    tree = {"branches": {b[0]: b[2][short] for b in m.BRANCHES}}
    if "descriptions" in lang:
        tree["nodes"] = {k: {"description": v} for k, v in lang.pop("descriptions").items()}
    lang["tree"] = tree
    return [f"  {m.ID}:"] + dump(lang, 4)


def main():
    runpy.run_path(os.path.join(HERE, "base_lang.py"))
    specs = [load(p) for p in sorted(glob.glob(os.path.join(HERE, "specs/*.py")))]
    for m in specs:
        class_yaml(m)
    for short, locale in LOC.items():
        path = f"{RES}/lang/{locale}.yml"
        lines = open(path).read().rstrip("\n").split("\n")
        at = lines.index("classes:") + 1
        while at < len(lines) and lines[at].startswith("  "):
            at += 1
        block = []
        for m in specs:
            block += class_lang(m, short)
        lines[at:at] = block
        pstart = lines.index("params:") + 1
        existing = {l.split(":")[0].strip() for l in lines[pstart:] if l.startswith("  ")}
        extra = {}
        for m in specs:
            for key, label in getattr(m, "PARAMS", {}).get(short, {}).items():
                if key not in existing and key not in extra:
                    extra[key] = label
        lines += [f"  {k}: {q(v)}" for k, v in extra.items()]
        open(path, "w").write("\n".join(lines) + "\n")
    print("built", len(specs), "classes")


main()
