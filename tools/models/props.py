"""Small models for projectiles and summons. Each spins or bobs in its idle loop."""
from bbmodel import Model
from paint import Skin, band, stripes, stamp, eyes, SKULL


def spin(model, bone, axis=1, length=1.0):
    frames = [(round(length * i / 4, 3), tuple(90 * i if a == axis else 0 for a in range(3))) for i in range(5)]
    model.animate("idle", length, {bone: {"rotation": frames}}, loop=True)


def knife():
    model = Model("knife")
    core = model.bone("knife", [0, 4, 0])
    core.cube("blade", [-0.5, 3, -1], [0.5, 12, 1], Skin("#d8dee6", outline=0.85, decals=[stripes("#ffffff", 9, "east west")]))
    core.cube("guard", [-1, 2, -2], [1, 3, 2], Skin("#3a3a40"))
    core.cube("grip", [-0.5, -1, -0.75], [0.5, 2, 0.75], Skin("#5a3a22", decals=[stripes("#3a2412", 2)]))
    model.animate("idle", 0.5, {"knife": {"rotation": [(0, (0, 0, 0)), (0.25, (0, 8, 0)), (0.5, (0, 0, 0))]}}, loop=True)
    return model


def steel_ball(golden=False):
    model = Model("steel_ball_golden" if golden else "steel_ball")
    base, line = ("#e8c54a", "#a8822a") if golden else ("#4f8a5a", "#1f3a26")
    skin = Skin(base, outline=0.9, decals=[band(line, 0.45, 0.55), stripes(line, 6, "up down", vertical=True)], glow=golden)
    ball = model.bone("ball", [0, 3, 0])
    ball.cube("x", [-3, 1, -2], [3, 5, 2], skin)
    ball.cube("y", [-2, 0, -2], [2, 6, 2], skin)
    ball.cube("z", [-2, 1, -3], [2, 5, 3], skin)
    spin(model, "ball", 0, 0.4)
    return model


def tusk_nail(golden=False):
    model = Model("tusk_nail_golden" if golden else "tusk_nail")
    base, swirl = ("#f0cc52", "#fff4b0") if golden else ("#5aa6e8", "#d8f0ff")
    spiral = ["1111", "1001", "1011", "0001"]
    skin = Skin(base, outline=0.85, decals=[stamp(spiral, swirl, "north south")], glow=golden)
    nail = model.bone("nail", [0, 2, 0])
    nail.cube("plate", [-2, 0, -0.5], [2, 4, 0.5], skin)
    spin(model, "nail", 2, 0.3)
    return model


def sheer_heart_attack():
    model = Model("sheer_heart_attack")
    shell, tread, skull = "#6c7480", "#2a2d33", "#efe9dc"
    body = model.bone("tank", [0, 0, 0])
    body.cube("dome", [-3, 2, -3], [3, 7, 3], Skin(shell, decals=[stamp(SKULL, skull, "north", cy=0.45), eyes("#ff5030", 0.45)]))
    body.cube("tread_r", [-4, 0, -3.5], [-2.5, 2.5, 3.5], Skin(tread, decals=[stripes("#4a4e56", 2, "east west up", vertical=True)]))
    body.cube("tread_l", [2.5, 0, -3.5], [4, 2.5, 3.5], Skin(tread, decals=[stripes("#4a4e56", 2, "east west up", vertical=True)]))
    model.animate("idle", 0.4, {"tank": {"position": [(0, (0, 0, 0)), (0.2, (0, 0.4, 0)), (0.4, (0, 0, 0))],
                                         "rotation": [(0, (0, 0, -3)), (0.2, (0, 0, 3)), (0.4, (0, 0, -3))]}}, loop=True)
    return model


ALL = [knife, steel_ball, lambda: steel_ball(True), tusk_nail, lambda: tusk_nail(True), sheer_heart_attack]
