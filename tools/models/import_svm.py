"""Imports a Stand from the SVM JoJo pack (MIT) into our conventions.
    python3 tools/models/import_svm.py <file.bbmodel> <stand_name> [bone=ours ...] [anim:theirs=ours ...]
Bones are renamed to root/body/head/arm_right/arm_left/leg_right/leg_left, animations to idle/summon/punch/barrage/time_stop.
Missing animations are filled with ours (from humanoid.py) when the bone names match. The name goes into imported.txt so
build.py stops overwriting it."""
import json
import os
import sys

import humanoid
import stands
from bbmodel import uid

HERE = os.path.dirname(__file__)
MODELS = os.path.join(HERE, "..", "..", "lineage", "src", "main", "resources", "models")
IMPORTED = os.path.join(HERE, "imported.txt")
REQUIRED = ("idle", "summon", "punch", "barrage", "time_stop")


def walk(nodes, fn):
    for node in nodes:
        if isinstance(node, dict):
            fn(node)
            walk(node.get("children", []), fn)


def check(data):
    problems = []
    for element in data.get("elements", []):
        rotation = element.get("rotation", [0, 0, 0])
        turned = [r for r in rotation if r]
        if len(turned) > 1 or any(r % 22.5 for r in turned):
            problems.append(f"cube {element['name']}: rotation {rotation} (one axis, steps of 22.5)")
    for texture in data.get("textures", []):
        if not texture.get("source", "").startswith("data:image/png"):
            problems.append(f"texture {texture.get('name')}: not embedded")
    return problems


def main():
    if len(sys.argv) < 3:
        print(__doc__)
        sys.exit(1)
    path, name, rules = sys.argv[1], sys.argv[2], sys.argv[3:]
    bones = dict(r.split("=", 1) for r in rules if not r.startswith("anim:"))
    anims = dict(r[5:].split("=", 1) for r in rules if r.startswith("anim:"))
    with open(path) as f:
        data = json.load(f)

    groups = data.get("groups")
    walk(groups or data["outliner"], lambda g: g.__setitem__("name", bones.get(g["name"], g["name"])))
    for animation in data.get("animations", []):
        animation["name"] = anims.get(animation["name"], animation["name"])
        for animator in animation.get("animators", {}).values():
            animator["name"] = bones.get(animator.get("name"), animator.get("name"))
    data["name"] = name

    have = {a["name"] for a in data.get("animations", [])}
    ids = {}
    walk(groups or data["outliner"], lambda g: ids.__setitem__(g["name"], g["uuid"]))
    spec = next((s() for s in stands.ALL if s().name == name), None)
    if spec:
        ours = humanoid.build(spec)
        for anim_name, length, tracks, loop in ours.animations:
            if anim_name in have:
                continue
            animators = {}
            for bone, channels in tracks.items():
                if bone not in ids:
                    continue
                frames = [{"channel": ch, "data_points": [{"x": x, "y": y, "z": z}], "uuid": uid(name, anim_name, bone, ch, t),
                           "time": t, "color": -1, "interpolation": "linear"} for ch, pts in channels.items() for t, (x, y, z) in pts]
                animators[ids[bone]] = {"name": bone, "type": "bone", "keyframes": frames}
            data.setdefault("animations", []).append({"uuid": uid(name, "anim", anim_name), "name": anim_name,
                                                      "loop": "loop" if loop else "once", "override": False, "length": length,
                                                      "snapping": 20, "animators": animators})
            have.add(anim_name)

    problems = check(data)
    missing = [a for a in REQUIRED if a not in have]
    if missing:
        problems.append("missing animations: " + ", ".join(missing))
    for problem in problems:
        print("warning:", problem)

    with open(os.path.join(MODELS, name + ".bbmodel"), "w") as out:
        json.dump(data, out, separators=(",", ":"))
    listed = set(open(IMPORTED).read().split()) if os.path.exists(IMPORTED) else set()
    listed.add(name)
    with open(IMPORTED, "w") as out:
        out.write("\n".join(sorted(listed)) + "\n")
    print(f"imported {name}")


if __name__ == "__main__":
    main()
