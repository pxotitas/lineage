"""Vanilla-style pixel painting: a short palette, 2-3 shade steps, dithering and decals per face."""
import random
import zlib


def stable(*parts):
    return zlib.crc32(repr(parts).encode())


def rgb(hexcode):
    hexcode = hexcode.lstrip("#")
    return tuple(int(hexcode[i:i + 2], 16) for i in (0, 2, 4))


def shade(color, factor):
    return tuple(max(0, min(255, round(c * factor))) for c in color)


LIGHT = {"up": 1.12, "north": 1.0, "south": 0.94, "east": 0.9, "west": 0.9, "down": 0.72}


class Skin:
    """base color, an outline step, deterministic noise, and decals: callables (face, x, y, w, h) -> hex or None."""

    def __init__(self, base, outline=0.78, noise=0.05, decals=(), seed=0, glow=False):
        self.base, self.outline, self.noise = rgb(base), outline, noise
        self.decals, self.seed, self.glow = list(decals), seed, glow

    def with_decals(self, *decals):
        return Skin("#%02x%02x%02x" % self.base, self.outline, self.noise, self.decals + list(decals), self.seed, self.glow)

    def pixel(self, face, x, y, w, h):
        color = self.base
        for decal in self.decals:
            hit = decal(face, x, y, w, h)
            if hit:
                color = rgb(hit)
        factor = 1.0 if self.glow else LIGHT[face]
        if self.outline and (x in (0, w - 1) or y in (0, h - 1)) and w > 2 and h > 2:
            factor *= self.outline
        rng = random.Random(stable(self.seed, face, x, y, w, h))
        factor *= 1 + rng.uniform(-self.noise, self.noise)
        return (*shade(color, factor), 255)


def on(faces, fn):
    faces = set(faces.split()) if isinstance(faces, str) else set(faces)
    return lambda face, x, y, w, h: fn(x, y, w, h) if face in faces else None


def eyes(color="#ffffff", row=0.45, pupil=None):
    def fn(x, y, w, h):
        ey = int(h * row)
        left, right = w // 2 - 2, w // 2 + 1
        if y == ey and x in (left, right):
            return pupil or color
        if y == ey and x in (left - 1, right + 1):
            return color
        return None
    return on("north", fn)


def mouth(color, row=0.75, width=2):
    def fn(x, y, w, h):
        return color if y == int(h * row) and abs(x - (w - 1) / 2) <= width / 2 else None
    return on("north", fn)


def stripes(color, every=4, faces="north east south west", vertical=False, offset=0):
    def fn(x, y, w, h):
        return color if ((x if vertical else y) + offset) % every == 0 else None
    return on(faces, fn)


def grid(color, every=3, faces="north east south west up"):
    return on(faces, lambda x, y, w, h: color if x % every == 0 or y % every == 0 else None)


def band(color, start, end, faces="north east south west"):
    return on(faces, lambda x, y, w, h: color if int(h * start) <= y < max(int(h * start) + 1, int(h * end)) else None)


def column(color, start, end, faces="north south"):
    return on(faces, lambda x, y, w, h: color if int(w * start) <= x < max(int(w * start) + 1, int(w * end)) else None)


HEART = ["01010", "11111", "11111", "01110", "00100"]
STAR = ["00100", "01110", "11111", "01110", "01010"]
SKULL = ["01110", "11111", "10101", "11111", "01010"]
DOLLAR = ["01110", "11000", "01110", "00011", "01110"]
MOON = ["01110", "11000", "10000", "11000", "01110"]
LADYBUG = ["0110", "1111", "1111", "0110"]
ZIP = ["1", "0", "1", "0"]


def stamp(shape, color, faces="north", cx=0.5, cy=0.5, second=None):
    rows = len(shape)
    cols = len(shape[0])

    def fn(x, y, w, h):
        ox = round(w * cx - cols / 2)
        oy = round(h * cy - rows / 2)
        lx, ly = x - ox, y - oy
        if 0 <= lx < cols and 0 <= ly < rows:
            cell = shape[ly][lx]
            if cell == "1":
                return color
            if cell == "2":
                return second
        return None
    return on(faces, fn)


def dots(color, chance=0.08, seed=1, faces="north east south west up"):
    def fn(x, y, w, h):
        return color if random.Random(stable(seed, x, y, w, h)).random() < chance else None
    return on(faces, fn)


def stitches(color, faces="north east south west"):
    return on(faces, lambda x, y, w, h: color if (x + y) % 5 == 0 and (x + 2 * y) % 3 != 0 else None)
