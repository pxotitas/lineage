"""Front and side previews of .bbmodel files in their rest pose (PNG sheet). Run: python3 tools/models/preview.py out.png [names]"""
import base64
import io
import json
import os
import sys

from PIL import Image

MODELS = os.path.join(os.path.dirname(__file__), "..", "..", "lineage", "src", "main", "resources", "models")
SCALE = 6


def load(name):
    with open(os.path.join(MODELS, name + ".bbmodel")) as f:
        data = json.load(f)
    tex = Image.open(io.BytesIO(base64.b64decode(data["textures"][0]["source"].split(",", 1)[1]))).convert("RGBA")
    return data, tex


def view(data, tex, face, axis_u, axis_v, depth, flip_u=False):
    els = data["elements"]
    xs = [p[axis_u] for e in els for p in (e["from"], e["to"])]
    ys = [p[1] for e in els for p in (e["from"], e["to"])]
    w, h = int(max(xs) - min(xs)) + 2, int(max(ys) - min(ys)) + 2
    img = Image.new("RGBA", (w * SCALE, h * SCALE), (40, 42, 48, 255))
    order = sorted(els, key=lambda e: -min(e["from"][depth], e["to"][depth]))
    for e in order:
        u1, v1, u2, v2 = e["faces"][face]["uv"]
        crop = tex.crop((u1, v1, u2, v2))
        a0, a1 = sorted((e["from"][axis_u], e["to"][axis_u]))
        b0, b1 = sorted((e["from"][1], e["to"][1]))
        pw, ph = max(1, round((a1 - a0) * SCALE)), max(1, round((b1 - b0) * SCALE))
        crop = crop.resize((pw, ph), Image.NEAREST)
        x = round((a0 - min(xs) + 1) * SCALE) if not flip_u else round((max(xs) - a1 + 1) * SCALE)
        y = round((max(ys) - b1 + 1) * SCALE)
        img.alpha_composite(crop, (x, y))
    return img


def main():
    out = sys.argv[1]
    names = sys.argv[2:] or sorted(f[:-8] for f in os.listdir(MODELS) if f.endswith(".bbmodel"))
    tiles = []
    for name in names:
        data, tex = load(name)
        front = view(data, tex, "north", 0, 1, 2, flip_u=True)
        side = view(data, tex, "west", 2, 1, 0)
        tile = Image.new("RGBA", (front.width + side.width + 8, max(front.height, side.height)), (30, 30, 34, 255))
        tile.paste(front, (0, 0))
        tile.paste(side, (front.width + 8, 0))
        tiles.append(tile)
    cols = 4
    cw = max(t.width for t in tiles) + 10
    ch = max(t.height for t in tiles) + 10
    sheet = Image.new("RGBA", (cw * cols, ch * ((len(tiles) + cols - 1) // cols)), (20, 20, 24, 255))
    for i, t in enumerate(tiles):
        sheet.paste(t, ((i % cols) * cw, (i // cols) * ch))
    sheet.save(out)


if __name__ == "__main__":
    main()
