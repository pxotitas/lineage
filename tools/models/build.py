"""Regenerates every bundled model into lineage/src/main/resources/models. Run: python3 tools/models/build.py"""
import os
import sys

sys.path.insert(0, os.path.dirname(__file__))

import humanoid  # noqa: E402
import props  # noqa: E402
import stands  # noqa: E402

OUT = os.path.join(os.path.dirname(__file__), "..", "..", "lineage", "src", "main", "resources", "models")


def main():
    os.makedirs(OUT, exist_ok=True)
    imported = os.path.join(os.path.dirname(__file__), "imported.txt")
    skip = set(sys.argv[1:]) | (set(open(imported).read().split()) if os.path.exists(imported) else set())
    models = [humanoid.build(spec()) for spec in stands.ALL] + [make() for make in props.ALL]
    for model in models:
        target = os.path.join(OUT, model.name + ".bbmodel")
        if model.name in skip:
            continue
        model.write(target)
    print(f"{len(models)} models -> {os.path.normpath(OUT)}")


if __name__ == "__main__":
    main()
