"""One Spec per Stand. Palettes follow each Stand's look, drawn in the vanilla style."""
from humanoid import Spec
from paint import (Skin, eyes, mouth, stripes, grid, band, column, stamp, dots, stitches,
                   HEART, STAR, SKULL, DOLLAR, MOON, LADYBUG)


def plain(base, *decals, **kw):
    return Skin(base, decals=decals, **kw)


def the_world():
    gold, teal, dark = "#e2b93b", "#2f6b5e", "#1d2b2a"
    head = plain(gold, band(teal, 0.0, 0.35, "north east south west up"), eyes("#ffffff", 0.5, "#6ae0b8"), mouth(dark, 0.8, 3))
    body = plain(gold, band(dark, 0.75, 0.85), column(teal, 0.4, 0.6))
    knees = plain(teal, stamp(HEART, gold, "north"))
    return Spec("stand_the_world", head, body, plain(gold, band(teal, 0.0, 0.2)), plain(gold, band(dark, 0.0, 0.12)),
                hands=plain(teal), bulky=True, extras=[
                    ("head", "crest", (-1, 32, -5), (1, 34, 4), plain(teal)),
                    ("head", "tube_r", (-5, 25, -2), (-4, 30, 2), plain(dark)),
                    ("head", "tube_l", (4, 25, -2), (5, 30, 2), plain(dark)),
                    ("leg_right", "knee", (-4.5, 6, -2.5), (0.5, 10, -1.5), knees),
                    ("leg_left", "knee", (-0.5, 6, -2.5), (4.5, 10, -1.5), knees),
                ])


def star_platinum():
    skin, hair, gold, red, white = "#6e62c8", "#1e1838", "#e3b341", "#c0303a", "#e9e4f0"
    head = plain(skin, band(hair, 0.0, 0.3, "north east south west up"), eyes("#ffffff", 0.5, "#38c0e8"), mouth("#3a2f78", 0.8, 3))
    body = plain(skin, band(red, 0.0, 0.2), band(white, 0.85, 1.0))
    return Spec("stand_star_platinum", head, body, plain(skin, band(gold, 0.0, 0.25)), plain(skin, band(white, 0.0, 0.3)),
                hands=plain(skin, band(gold, 0.0, 0.3)), bulky=True, extras=[
                    ("head", "hair", (-5, 22, 1), (5, 33, 6), plain(hair, stripes("#2e2756", 2, vertical=True))),
                    ("body", "scarf", (-5, 22, -3), (5, 24, 3), plain(red)),
                    ("body", "cloth", (-3, 6, -2.6), (3, 12, -2.1), plain(white, outline=0.9)),
                ])


def king_crimson():
    red, web, dark = "#b3243e", "#efe3e6", "#4a0f1c"
    head = plain(red, grid(web, 3, "east west up south"), eyes("#ffffff", 0.55, "#2a0a12"), mouth(dark, 0.82, 2))
    face = plain("#e7a2b2", eyes("#2a0a12", 0.4), mouth("#6a1a2a", 0.75, 1))
    body = plain(red, grid(web, 3))
    return Spec("stand_king_crimson", head, body, plain(red, grid(web, 3)), plain(red, grid(web, 4)), bulky=True, extras=[
        ("head", "epitaph", (-1.5, 29, -4.6), (1.5, 31.5, -4), face),
        ("head", "ridge", (-0.5, 32, -4), (0.5, 33, 4), plain(dark)),
    ])


def killer_queen():
    pink, dark, steel, skull = "#e4a3cf", "#5a3260", "#b8b4c4", "#f2eee6"
    head = plain(pink, band(dark, 0.0, 0.12, "north east south west"), eyes("#ffffff", 0.5, "#7a2a8a"), mouth(dark, 0.8, 2))
    body = plain(pink, stamp(SKULL, skull, "north", cy=0.88), column(dark, 0.45, 0.55, "north"))
    return Spec("stand_killer_queen", head, body, plain(pink, band(dark, 0.0, 0.12)), plain(pink, band(steel, 0.85, 1.0)),
                hands=plain(pink, stamp(SKULL, skull, "east west", cy=0.5)), slim=True, extras=[
                    ("head", "ear_r", (-4, 32, -1), (-2, 35, 1), plain(pink)),
                    ("head", "ear_l", (2, 32, -1), (4, 35, 1), plain(pink)),
                    ("body", "belt", (-4.5, 12, -2.5), (4.5, 13.5, 2.5), plain(steel)),
                ])


def crazy_diamond():
    pink, blue, silver, heart = "#d986b6", "#4f72c8", "#c9cfd8", "#ff5fa0"
    head = plain(silver, band(blue, 0.0, 0.25, "north east south west up"), eyes("#ffffff", 0.5, "#2f9be0"), mouth(blue, 0.8, 2))
    body = plain(pink, stamp(HEART, heart, "north", cy=0.35), stamp(HEART, heart, "south", cy=0.35), band(blue, 0.8, 1.0))
    return Spec("stand_crazy_diamond", head, body, plain(pink, band(silver, 0.0, 0.3)), plain(blue, stamp(HEART, heart, "north", cy=0.3)),
                hands=plain(silver), bulky=True, extras=[
                    ("head", "tube_r", (-5, 24, -1), (-4, 31, 1), plain(blue)),
                    ("head", "tube_l", (4, 24, -1), (5, 31, 1), plain(blue)),
                    ("head", "crest", (-1, 32, -4), (1, 33, 2), plain(heart)),
                ])


def d4c():
    blue, navy, white, pink = "#9fc8ea", "#2b3c70", "#eef3fa", "#e86aa0"
    head = plain(blue, band(navy, 0.0, 0.2, "north east south west up"), eyes(pink, 0.5), mouth(navy, 0.8, 3))
    body = plain(blue, stripes(navy, 4, "north south", vertical=True), band(white, 0.0, 0.2))
    return Spec("stand_d4c", head, body, plain(blue, band(navy, 0.0, 0.2)), plain(blue, stripes(navy, 4, vertical=True)), extras=[
        ("head", "ear_r", (-4, 32, -1), (-2, 40, 1), plain(blue, band(navy, 0.0, 0.15))),
        ("head", "ear_l", (2, 32, -1), (4, 40, 1), plain(blue, band(navy, 0.0, 0.15))),
        ("body", "chest", (-3, 18, -2.5), (3, 22, -2), plain(white, stamp(HEART, pink, "north"))),
    ])


def echoes():
    green, dark, pink = "#5ba862", "#26452c", "#e48ab8"
    head = plain(green, band(dark, 0.0, 0.3, "north east south west up"), eyes("#ffffff", 0.55, "#1a1a1a"), mouth(dark, 0.82, 3))
    body = plain(green, stamp(["111", "001", "111", "001", "111"], dark, "north", cy=0.45), band(pink, 0.85, 1.0))
    return Spec("stand_echoes", head, body, plain(green, band(dark, 0.0, 0.3)), plain(dark), size=0.7, extras=[
        ("head", "crest_r", (-4, 32, -2), (-2, 34, 2), plain(dark)),
        ("head", "crest_l", (2, 32, -2), (4, 34, 2), plain(dark)),
    ])


def magicians_red():
    red, orange, gold, dark = "#c2432a", "#ef8a2c", "#f2c94c", "#4a1810"
    head = plain(red, stripes(orange, 3, "east west up"), eyes(gold, 0.4), mouth(dark, 0.9, 0))
    body = plain(red, band(gold, 0.0, 0.15), band(dark, 0.8, 1.0))
    return Spec("stand_magicians_red", head, body, plain(red, band(orange, 0.6, 1.0)), plain(dark, band(red, 0.0, 0.4)),
                hands=plain(orange, glow=True), bulky=True, extras=[
                    ("head", "beak", (-1.5, 26, -8), (1.5, 28.5, -4), plain(gold, band("#b07820", 0.7, 1.0))),
                    ("head", "plume", (-1, 32, -2), (1, 36, 4), plain(orange, glow=True)),
                ])


def purple_haze():
    purple, lines, yellow, green = "#9867b6", "#f0e6f6", "#e6d24a", "#69c25a"
    head = plain(purple, grid(lines, 2, "east west up south"), eyes("#ff3a5a", 0.45), mouth("#3a1a4a", 0.8, 3))
    body = plain(purple, grid(lines, 3))
    capsule = plain(yellow, band(green, 0.5, 1.0), outline=0.85)
    return Spec("stand_purple_haze", head, body, plain(purple, grid(lines, 3)), plain(purple, grid(lines, 4)), bulky=True, extras=[
        ("arm_right", "capsule_a", (-8.5, 15, -3.5), (-6.5, 18, -1.5), capsule),
        ("arm_right", "capsule_b", (-8.5, 15, 1.5), (-6.5, 18, 3.5), capsule),
        ("arm_left", "capsule_a", (6.5, 15, -3.5), (8.5, 18, -1.5), capsule),
        ("arm_left", "capsule_b", (6.5, 15, 1.5), (8.5, 18, 3.5), capsule),
        ("head", "hood", (-4.5, 30, -4.5), (4.5, 33, 4.5), plain(purple, grid(lines, 2))),
    ])


def soft_and_wet():
    white, violet, sky = "#ebe8f2", "#6b5bb0", "#9fd4ee"
    head = plain(white, band(violet, 0.0, 0.3, "north east south west up"), eyes(sky, 0.5, "#2b2b5a"), mouth(violet, 0.8, 2))
    body = plain(white, stamp(STAR, violet, "north", cy=0.4), band(violet, 0.85, 1.0))
    return Spec("stand_soft_and_wet", head, body, plain(white, stamp(STAR, violet, "east west", cy=0.3)), plain(violet, band(white, 0.0, 0.2)), extras=[
        ("head", "ear_r", (-5, 28, -1), (-4, 32, 1), plain(violet)),
        ("head", "ear_l", (4, 28, -1), (5, 32, 1), plain(violet)),
        ("body", "bubble", (5, 26, -6), (7, 28, -4), plain(sky, outline=0.9, glow=True)),
    ])


def soft_and_wet_go_beyond():
    spec = soft_and_wet()
    spec.name = "stand_soft_and_wet_go_beyond"
    return spec


def the_hand():
    blue, navy, steel = "#5c84b2", "#20314d", "#d2dbe6"
    head = plain(blue, stripes(navy, 3, "east west up"), eyes("#ffffff", 0.5, navy), mouth(navy, 0.8, 3))
    body = plain(blue, stamp(DOLLAR, steel, "north", cy=0.4), column(navy, 0.45, 0.55, "south"))
    palm = plain(steel, band(navy, 0.0, 0.15), stripes(navy, 3, "down"))
    return Spec("stand_the_hand", head, body, plain(blue, stripes(navy, 3)), plain(navy, band(blue, 0.0, 0.3)), extras=[
        ("arm_right", "palm", (-8.5, 10, -2.5), (-3.5, 15, 2.5), palm),
        ("head", "zip", (-0.5, 24, -4.4), (0.5, 32, -4), plain(steel)),
    ])


def stone_free():
    blue, thread, green, dark = "#3f6fb7", "#e9f0fb", "#5ec27a", "#142540"
    head = plain(blue, stitches(thread, "east west up south"), eyes(green, 0.45), mouth(dark, 0.8, 2))
    body = plain(blue, stitches(thread))
    return Spec("stand_stone_free", head, body, plain(blue, stitches(thread)), plain(blue, stitches(thread)), slim=True, extras=[
        ("head", "visor", (-4.3, 27.5, -4.4), (4.3, 29.5, -4), plain(dark, glow=True)),
        ("arm_right", "spool", (-6.5, 10, -1), (-4.5, 12, 1), plain(thread)),
    ])


def gold_experience():
    gold, green, red, dark = "#e2b33c", "#4f9a58", "#d6303a", "#3a2a10"
    bug = stamp(LADYBUG, red, "north", cy=0.4)
    head = plain(gold, band(green, 0.0, 0.2, "north east south west up"), eyes("#ffffff", 0.5, green), mouth(dark, 0.8, 2))
    return Spec("stand_gold_experience", head, plain(gold, bug, band(green, 0.85, 1.0)), plain(gold, band(green, 0.0, 0.2)),
                plain(gold, band(green, 0.0, 0.15)), extras=[
                    ("head", "curl_r", (-5, 28, -2), (-4, 32, 2), plain(green)),
                    ("head", "curl_l", (4, 28, -2), (5, 32, 2), plain(green)),
                    ("head", "bug", (-1, 30, -4.6), (1, 31.5, -4), plain(red)),
                ])


def gold_experience_requiem():
    white, gold, red, dark = "#f1ead6", "#d8a632", "#d6303a", "#4a3a1a"
    head = plain(white, band(gold, 0.0, 0.25, "north east south west up"), eyes(gold, 0.55, dark), mouth(dark, 0.82, 2))
    body = plain(white, stamp(LADYBUG, red, "north", cy=0.35), column(gold, 0.45, 0.55))
    return Spec("stand_gold_experience_requiem", head, body, plain(white, band(gold, 0.0, 0.3)), plain(white, band(gold, 0.8, 1.0)), extras=[
        ("head", "crest", (-1, 32, -5), (1, 37, 3), plain(gold, glow=True)),
        ("head", "arrow", (-0.5, 29, -5), (0.5, 33, -4), plain(red)),
        ("body", "wing_r", (-7, 16, 2), (-4, 24, 3), plain(gold)),
        ("body", "wing_l", (4, 16, 2), (7, 24, 3), plain(gold)),
    ])


def c_moon():
    green, white, dark, yellow = "#4fae6a", "#eef6ee", "#1c3324", "#f0d454"
    head = plain(green, band(white, 0.0, 0.35, "north east south west up"), eyes(yellow, 0.55, dark), mouth(dark, 0.82, 2))
    body = plain(green, stamp(MOON, yellow, "north", cy=0.4), stripes(dark, 4, "east west"))
    return Spec("stand_c_moon", head, body, plain(green, band(white, 0.0, 0.25)), plain(dark, band(green, 0.0, 0.5)), extras=[
        ("head", "ring", (-5, 30, -1), (5, 31, 1), plain(white)),
        ("body", "arrow_back", (-1, 14, 2), (1, 22, 3), plain(yellow)),
    ])


def made_in_heaven():
    white, green, dark, gold = "#eef2ee", "#3d8a66", "#16221c", "#e6c04a"
    head = plain(white, band(green, 0.0, 0.3, "north east south west up"), eyes(gold, 0.5, dark), mouth(dark, 0.82, 3))
    body = plain(white, column(green, 0.35, 0.65), band(dark, 0.85, 1.0))
    horse = plain(white, stripes(green, 5, "east west"), stamp(["0110", "1001", "1011", "0110"], dark, "east west", cy=0.4))
    return Spec("stand_made_in_heaven", head, body, plain(white, band(green, 0.0, 0.2)), plain(dark, band(white, 0.0, 0.6)),
                hands=plain(green), centaur=True, horse=horse, extras=[
                    ("head", "mane", (-1, 30, -2), (1, 35, 6), plain(green, stripes(dark, 2, vertical=True))),
                ])


def weather_report():
    white, cloud, steel, dark = "#edf1f6", "#7d9fc8", "#b9c4d2", "#2c3a50"
    head = plain(white, dots(cloud, 0.2, 3, "east west up south"), eyes(dark, 0.5), mouth(steel, 0.8, 3))
    body = plain(white, dots(cloud, 0.18, 4), band(steel, 0.8, 1.0))
    return Spec("stand_weather_report", head, body, plain(white, dots(cloud, 0.2, 5)), plain(steel, dots(white, 0.15, 6)), bulky=True, extras=[
        ("head", "dome", (-5, 30, -5), (5, 34, 5), plain(white, dots(cloud, 0.25, 7))),
        ("body", "cloud", (-6, 24, 1), (6, 27, 5), plain(white, dots(cloud, 0.3, 8), outline=0.92)),
    ])


def mandom():
    cream, brass, navy, red = "#e9dcc0", "#c9a23c", "#2a2f4a", "#c0453b"
    head = plain(cream, band(brass, 0.0, 0.3, "north east south west up"), eyes("#ffffff", 0.5, navy), mouth(navy, 0.8, 2))
    clock = ["01110", "10001", "10111", "10001", "01110"]
    body = plain(cream, stamp(clock, navy, "north", cy=0.4), band(brass, 0.8, 1.0))
    return Spec("stand_mandom", head, body, plain(cream, band(brass, 0.0, 0.25)), plain(navy, band(brass, 0.0, 0.15)),
                hands=plain(brass), size=0.55, slim=True, extras=[
                    ("head", "crown", (-1, 32, -3), (1, 35, 3), plain(brass)),
                    ("head", "dial", (-2.5, 25, -4.4), (2.5, 30, -4), plain(cream, stamp(["010", "111", "010"], red, "north"))),
                    ("arm_left", "watch", (3.5, 10.5, -2.5), (6.5, 13.5, 2.5), plain(brass, stamp(["11", "11"], navy, "up"))),
                ])


ALL = [the_world, star_platinum, king_crimson, killer_queen, crazy_diamond, d4c, echoes, magicians_red, purple_haze,
       soft_and_wet, soft_and_wet_go_beyond, the_hand, stone_free, gold_experience, gold_experience_requiem, c_moon, made_in_heaven, weather_report, mandom]
