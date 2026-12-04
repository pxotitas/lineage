"""Stands built from a 64x64 (or legacy 64x32) player skin: the player model (base + outer layer) rigged like humanoid.py, same animations.
Facing north, so the character's right side is +X."""
from PIL import Image

import legacy
from bbmodel import Model
from humanoid import Spec, animate

PARTS = {
    "head": ((0, 0), (32, 0), (8, 8, 8)),
    "torso": ((16, 16), (16, 32), (8, 12, 4)),
    "arm_right": ((40, 16), (40, 32), None),
    "arm_left": ((32, 48), (48, 48), None),
    "leg_right": ((0, 16), (0, 32), (4, 12, 4)),
    "leg_left": ((16, 48), (0, 48), (4, 12, 4)),
}


def is_slim(skin: Image.Image) -> bool:
    return skin.getpixel((54, 24))[3] == 0 and skin.getpixel((55, 24))[3] == 0


def face_uvs(origin, size):
    ox, oy = origin
    w, h, d = size
    return {
        "north": [ox + d, oy + d, ox + d + w, oy + d + h],
        "east": [ox, oy + d, ox + d, oy + d + h],
        "west": [ox + d + w, oy + d, ox + 2 * d + w, oy + d + h],
        "south": [ox + 2 * d + w, oy + d, ox + 2 * d + 2 * w, oy + d + h],
        "up": [ox + d, oy, ox + d + w, oy + d],
        "down": [ox + d + w, oy + d, ox + d + 2 * w, oy],
    }


def has_pixels(skin, origin, size):
    ox, oy = origin
    w, h, d = size
    box = skin.crop((ox, oy, ox + 2 * (w + d), oy + d + h))
    return box.getextrema()[3][1] > 0


def build(name, skin_path, size=1.0, float_y=2):
    skin = legacy.upgrade(Image.open(skin_path).convert("RGBA"))
    if skin.size != (64, 64):
        raise ValueError(f"{skin_path}: skins must be 64x64 (got {skin.size})")
    slim = is_slim(skin)
    aw = 3 if slim else 4
    s = size
    model = Model(name, texture=skin)

    def add(bone, part, center_x, y0, z, dims):
        base, outer, _ = PARTS[part]
        w, h, d = dims
        frm = [(center_x - w / 2) * s, y0 * s, (z - d / 2) * s]
        to = [(center_x + w / 2) * s, (y0 + h) * s, (z + d / 2) * s]
        bone.cube(part, frm, to, None).uv = face_uvs(base, dims)
        if has_pixels(skin, outer, dims):
            grow = 0.5 if part == "head" else 0.25
            cube = bone.cube(part + "_outer", [v - grow * s for v in frm], [v + grow * s for v in to], None)
            cube.uv = face_uvs(outer, dims)

    root = model.bone("root", [0, 0, 0])
    body = model.bone("body", [0, 12 * s, 0], root)
    add(body, "torso", 0, 12, 0, (8, 12, 4))
    head = model.bone("head", [0, 24 * s, 0], body)
    add(head, "head", 0, 24, 0, (8, 8, 8))
    for side, sign in (("right", 1), ("left", -1)):
        x = sign * (4 + aw / 2)
        arm = model.bone(f"arm_{side}", [sign * 5 * s, 22 * s, 0], body)
        add(arm, f"arm_{side}", x, 12, 0, (aw, 12, 4))
        leg = model.bone(f"leg_{side}", [sign * 2 * s, 12 * s, 0], body)
        add(leg, f"leg_{side}", sign * 2, 0, 0, (4, 12, 4))
    animate(model, Spec(name, None, None, None, None))
    return model
