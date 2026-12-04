"""Upgrades a legacy 64x32 skin to 64x64 the way the vanilla client does: the left limbs are mirrored copies of the
right ones."""
from PIL import Image, ImageOps

LIMB_COPIES = [
    (4, 16, 16, 32, 4, 4),
    (8, 16, 16, 32, 4, 4),
    (0, 20, 24, 32, 4, 12),
    (4, 20, 16, 32, 4, 12),
    (8, 20, 8, 32, 4, 12),
    (12, 20, 16, 32, 4, 12),
    (44, 16, -8, 32, 4, 4),
    (48, 16, -8, 32, 4, 4),
    (40, 20, 0, 32, 4, 12),
    (44, 20, -8, 32, 4, 12),
    (48, 20, -16, 32, 4, 12),
    (52, 20, -8, 32, 4, 12),
]


def upgrade(skin: Image.Image) -> Image.Image:
    if skin.size != (64, 32):
        return skin
    out = Image.new("RGBA", (64, 64))
    out.paste(skin, (0, 0))
    for x, y, dx, dy, w, h in LIMB_COPIES:
        rect = ImageOps.mirror(skin.crop((x, y, x + w, y + h)))
        out.paste(rect, (x + dx, y + dy))
    return out
