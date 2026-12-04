"""Regenerates every bundled model into lineage/src/main/resources/models. A Stand with skins/<name>.png uses that
player skin (skinned.py), otherwise humanoid.py. Run: python3 tools/models/build.py"""
import os
import sys

sys.path.insert(0, os.path.dirname(__file__))

import humanoid  # noqa: E402
import props  # noqa: E402
import skinned  # noqa: E402
import stands  # noqa: E402

OUT = os.path.join(os.path.dirname(__file__), "..", "..", "lineage", "src", "main", "resources", "models")


def main():
    os.makedirs(OUT, exist_ok=True)
    imported = os.path.join(os.path.dirname(__file__), "imported.txt")
    skip = set(sys.argv[1:]) | (set(open(imported).read().split()) if os.path.exists(imported) else set())
    skins = os.path.join(os.path.dirname(__file__), "skins")
    models = []
    for spec in stands.ALL:
        built = spec()
        png = os.path.join(skins, built.name.removeprefix("stand_") + ".png")
        models.append(skinned.build(built.name, png, built.size) if os.path.exists(png) else humanoid.build(built))
    models += [make() for make in props.ALL]
    for model in models:
        target = os.path.join(OUT, model.name + ".bbmodel")
        if model.name in skip:
            continue
        model.write(target)
    print(f"{len(models)} models -> {os.path.normpath(OUT)}")


if __name__ == "__main__":
    main()
