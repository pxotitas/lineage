"""Stand bodies: a floating humanoid (or a centaur) with the shared animations idle, summon, punch, barrage, time_stop.
Coordinates are pixels (16 = one block), feet at y=0, facing north (-Z) like BetterModel expects."""
from bbmodel import Model


class Spec:
    def __init__(self, name, head, body, arms, legs, hands=None, size=1.0, bulky=False, slim=False, centaur=False,
                 extras=(), horse=None):
        self.name, self.head, self.body, self.arms, self.legs = name, head, body, arms, legs
        self.hands = hands or arms
        self.size, self.bulky, self.slim, self.centaur = size, bulky, slim, centaur
        self.extras, self.horse = list(extras), horse


def box(cx, y0, cz, w, h, d):
    return [cx - w / 2, y0, cz - d / 2], [cx + w / 2, y0 + h, cz + d / 2]


def build(spec: Spec) -> Model:
    s = spec.size
    model = Model(spec.name)
    hip = 12 * s
    shoulder = 22 * s
    arm_w = (3 if spec.slim else 5 if spec.bulky else 4) * s
    body_w = (10 if spec.bulky else 8) * s

    root = model.bone("root", [0, 0, 0])
    body = model.bone("body", [0, hip, 0], root)
    body.cube("torso", *box(0, hip, 0, body_w, 12 * s, 4 * s), spec.body)
    head = model.bone("head", [0, 24 * s, 0], body)
    head.cube("skull", *box(0, 24 * s, 0, 8 * s, 8 * s, 8 * s), spec.head)

    arms = {}
    for side, sign in (("right", 1), ("left", -1)):
        x = sign * (body_w / 2 + arm_w / 2)
        arm = model.bone(f"arm_{side}", [x, shoulder, 0], body)
        arm.cube("upper", *box(x, hip + 4 * s, 0, arm_w, 8 * s, arm_w), spec.arms)
        arm.cube("hand", *box(x, hip, 0, arm_w, 4 * s, arm_w), spec.hands)
        if spec.bulky:
            arm.cube("pad", *box(x, shoulder - 1 * s, 0, arm_w + 2 * s, 3 * s, arm_w + 2 * s), spec.body)
        arms[side] = arm

    if spec.centaur:
        horse = model.bone("horse", [0, hip, 4 * s], root)
        hs = spec.horse or spec.legs
        horse.cube("barrel", [-5 * s, hip - 7 * s, -2 * s], [5 * s, hip + 1 * s, 16 * s], hs)
        for i, (lx, lz) in enumerate(((-3.5, 0), (3.5, 0), (-3.5, 13), (3.5, 13))):
            leg = model.bone(f"hoof_{i}", [lx * s, hip - 7 * s, lz * s], horse)
            leg.cube("leg", *box(lx * s, 0, lz * s, 3 * s, hip - 7 * s, 3 * s), spec.legs)
        horse.cube("tail", [-1 * s, hip - 8 * s, 16 * s], [1 * s, hip, 18 * s], spec.hands)
    else:
        for side, sign in (("right", 1), ("left", -1)):
            x = sign * 2 * s
            leg = model.bone(f"leg_{side}", [x, hip, 0], body)
            leg.cube("thigh", *box(x, 4 * s, 0, 4 * s, 8 * s, 4 * s), spec.legs)
            leg.cube("shin", *box(x, 1 * s, 0, 3.5 * s, 3 * s, 3.5 * s), spec.legs)

    bones = {b.name: b for b in model.bones()}
    for bone_name, name, frm, to, skin, *rest in spec.extras:
        kw = rest[0] if rest else {}
        bones[bone_name].cube(name, [v * s for v in frm], [v * s for v in to], skin, **kw)

    animate(model, spec)
    return model


def animate(model: Model, spec: Spec):
    float_y = 2 if not spec.centaur else 1
    legs = {} if spec.centaur else {
        "leg_right": {"rotation": [(0, (8, 0, 4)), (1, (12, 0, 4)), (2, (8, 0, 4))]},
        "leg_left": {"rotation": [(0, (14, 0, -4)), (1, (10, 0, -4)), (2, (14, 0, -4))]},
    }
    model.animate("idle", 2, {
        "root": {"position": [(0, (0, float_y, 0)), (1, (0, float_y + 1, 0)), (2, (0, float_y, 0))]},
        "arm_right": {"rotation": [(0, (-4, 0, 6)), (1, (-8, 0, 8)), (2, (-4, 0, 6))]},
        "arm_left": {"rotation": [(0, (-4, 0, -6)), (1, (-8, 0, -8)), (2, (-4, 0, -6))]},
        "head": {"rotation": [(0, (0, 0, 0)), (1, (3, 0, 0)), (2, (0, 0, 0))]},
        **legs,
    }, loop=True)
    model.animate("summon", 0.6, {
        "root": {"scale": [(0, (0.1, 0.1, 0.1)), (0.35, (1.1, 1.1, 1.1)), (0.6, (1, 1, 1))],
                 "position": [(0, (0, -12, 0)), (0.35, (0, float_y + 2, 0)), (0.6, (0, float_y, 0))]},
        "arm_right": {"rotation": [(0, (0, 0, 0)), (0.35, (0, 0, 40)), (0.6, (0, 0, 6))]},
        "arm_left": {"rotation": [(0, (0, 0, 0)), (0.35, (0, 0, -40)), (0.6, (0, 0, -6))]},
    })
    model.animate("punch", 0.4, {
        "body": {"rotation": [(0, (0, 0, 0)), (0.1, (0, 20, 0)), (0.2, (0, -15, 0)), (0.4, (0, 0, 0))]},
        "arm_right": {"rotation": [(0, (0, 0, 0)), (0.1, (30, 0, 10)), (0.2, (-95, 0, 0)), (0.4, (0, 0, 0))]},
        "arm_left": {"rotation": [(0, (0, 0, 0)), (0.2, (-30, 0, -10)), (0.4, (0, 0, 0))]},
        "root": {"position": [(0, (0, float_y, 0)), (0.2, (0, float_y, -3)), (0.4, (0, float_y, 0))]},
    })
    arm_r, arm_l, step = [], [], 0.05
    for i in range(7):
        t = round(i * step, 2)
        forward = i % 2 == 0
        arm_r.append((t, (-95 if forward else -20, -8 if forward else 0, 0)))
        arm_l.append((t, (-20 if forward else -95, 0, 0)))
    model.animate("barrage", 0.3, {
        "arm_right": {"rotation": arm_r},
        "arm_left": {"rotation": arm_l},
        "body": {"rotation": [(0, (6, 6, 0)), (0.15, (6, -6, 0)), (0.3, (6, 6, 0))]},
        "head": {"rotation": [(0, (-6, 0, 0)), (0.3, (-6, 0, 0))]},
    }, loop=True)
    model.animate("time_stop", 1.5, {
        "arm_right": {"rotation": [(0, (0, 0, 0)), (0.3, (-20, 0, 70)), (1.2, (-20, 0, 75)), (1.5, (0, 0, 6))]},
        "arm_left": {"rotation": [(0, (0, 0, 0)), (0.3, (-20, 0, -70)), (1.2, (-20, 0, -75)), (1.5, (0, 0, -6))]},
        "head": {"rotation": [(0, (0, 0, 0)), (0.3, (-25, 0, 0)), (1.2, (-25, 0, 0)), (1.5, (0, 0, 0))]},
        "body": {"rotation": [(0, (0, 0, 0)), (0.3, (-10, 0, 0)), (1.2, (-10, 0, 0)), (1.5, (0, 0, 0))]},
        "root": {"position": [(0, (0, float_y, 0)), (0.3, (0, float_y + 3, 0)), (1.5, (0, float_y, 0))]},
    })
