"""Writes Blockbench .bbmodel files (free format) that BetterModel reads: bones, cubes, one painted atlas, animations."""
import base64
import io
import json
import uuid

from PIL import Image

FACES = ("north", "east", "south", "west", "up", "down")


def uid(*parts):
    return str(uuid.uuid5(uuid.NAMESPACE_URL, "lineage/" + "/".join(map(str, parts))))


def face_size(face, w, h, d):
    if face in ("north", "south"):
        return w, h
    if face in ("east", "west"):
        return d, h
    return w, d


class Cube:
    def __init__(self, name, frm, to, skin, rotation=(0, 0, 0), pivot=None, inflate=0):
        self.name, self.frm, self.to, self.skin = name, list(frm), list(to), skin
        self.rotation, self.inflate = list(rotation), inflate
        self.pivot = list(pivot) if pivot else [(a + b) / 2 for a, b in zip(frm, to)]
        self.uv = {}

    def dims(self):
        return [max(1, round(abs(b - a))) for a, b in zip(self.frm, self.to)]


class Bone:
    def __init__(self, name, pivot, parent=None, rotation=(0, 0, 0)):
        self.name, self.pivot, self.rotation = name, list(pivot), list(rotation)
        self.cubes, self.children = [], []
        if parent:
            parent.children.append(self)

    def cube(self, name, frm, to, skin, **kw):
        cube = Cube(f"{self.name}_{name}", frm, to, skin, **kw)
        self.cubes.append(cube)
        return cube


class Model:
    def __init__(self, name, texture=None):
        self.name, self.texture = name, texture
        self.roots, self.animations = [], []

    def bone(self, name, pivot, parent=None, rotation=(0, 0, 0)):
        bone = Bone(name, pivot, parent, rotation)
        if parent is None:
            self.roots.append(bone)
        return bone

    def bones(self):
        out, stack = [], list(self.roots)
        while stack:
            bone = stack.pop(0)
            out.append(bone)
            stack[:0] = bone.children
        return out

    def animate(self, name, length, tracks, loop=False):
        """tracks: {bone: {channel: [(time, (x, y, z)), ...]}}"""
        self.animations.append((name, length, tracks, loop))

    def _atlas(self):
        if self.texture is not None:
            return self.texture, self.texture.width
        rects = []
        for bone in self.bones():
            for cube in bone.cubes:
                w, h, d = cube.dims()
                for face in FACES:
                    fw, fh = face_size(face, w, h, d)
                    rects.append((fh, fw, cube, face))
        rects.sort(key=lambda r: (-r[0], -r[1]))
        width = 64
        while True:
            placed, x, y, row = [], 0, 0, 0
            for fh, fw, cube, face in rects:
                if x + fw > width:
                    x, y, row = 0, y + row, 0
                placed.append((x, y, fw, fh, cube, face))
                x, row = x + fw, max(row, fh)
            height = y + row
            if height <= width:
                break
            width *= 2
        size = width
        image = Image.new("RGBA", (size, size), (0, 0, 0, 0))
        for x, y, fw, fh, cube, face in placed:
            cube.uv[face] = [x, y, x + fw, y + fh]
            for py in range(fh):
                for px in range(fw):
                    image.putpixel((x + px, y + py), cube.skin.pixel(face, px, py, fw, fh))
        return image, size

    def write(self, path):
        image, size = self._atlas()
        buffer = io.BytesIO()
        image.save(buffer, "PNG")
        source = "data:image/png;base64," + base64.b64encode(buffer.getvalue()).decode()
        elements, bone_ids = [], {}

        def group(bone):
            bone_ids[bone.name] = uid(self.name, "bone", bone.name)
            children = []
            for cube in bone.cubes:
                cid = uid(self.name, "cube", cube.name)
                elements.append({
                    "name": cube.name, "box_uv": False, "rescale": False, "locked": False, "render_order": "default",
                    "allow_mirror_modeling": True, "from": cube.frm, "to": cube.to, "autouv": 0, "color": 0,
                    "inflate": cube.inflate, "rotation": cube.rotation, "origin": cube.pivot,
                    "faces": {f: {"uv": cube.uv[f], "texture": 0} for f in FACES}, "type": "cube", "uuid": cid,
                })
                children.append(cid)
            children += [group(child) for child in bone.children]
            return {"name": bone.name, "origin": bone.pivot, "rotation": bone.rotation, "color": 0,
                    "uuid": bone_ids[bone.name], "export": True, "mirror_uv": False, "isOpen": True,
                    "locked": False, "visibility": True, "autouv": 0, "children": children}

        outliner = [group(root) for root in self.roots]
        animations = []
        for name, length, tracks, loop in self.animations:
            animators = {}
            for bone, channels in tracks.items():
                keyframes = []
                for channel, points in channels.items():
                    for time, (x, y, z) in points:
                        keyframes.append({"channel": channel, "data_points": [{"x": x, "y": y, "z": z}],
                                          "uuid": uid(self.name, name, bone, channel, time), "time": time,
                                          "color": -1, "interpolation": "linear"})
                animators[bone_ids[bone]] = {"name": bone, "type": "bone", "keyframes": keyframes}
            animations.append({"uuid": uid(self.name, "anim", name), "name": name,
                               "loop": "loop" if loop else "once", "override": False, "length": length,
                               "snapping": 20, "selected": False, "anim_time_update": "", "blend_weight": "",
                               "start_delay": "", "loop_delay": "", "animators": animators})
        data = {
            "meta": {"format_version": "4.10", "model_format": "free", "box_uv": False},
            "name": self.name, "model_identifier": "", "visible_box": [1, 1, 0], "variable_placeholders": "",
            "variable_placeholder_buttons": [], "timeline_setups": [], "unhandled_root_fields": {},
            "resolution": {"width": size, "height": size},
            "elements": elements, "outliner": outliner,
            "textures": [{"path": "", "name": f"{self.name}.png", "folder": "", "namespace": "", "id": "0",
                          "width": size, "height": size, "uv_width": size, "uv_height": size, "particle": False,
                          "use_as_default": False, "layers_enabled": False, "sync_to_project": "",
                          "render_mode": "default", "render_sides": "auto", "frame_time": 1, "frame_order_type": "loop",
                          "frame_order": "", "frame_interpolate": False, "visible": True, "internal": True,
                          "saved": False, "uuid": uid(self.name, "texture"), "source": source}],
            "animations": animations,
        }
        with open(path, "w") as out:
            json.dump(data, out, separators=(",", ":"))
