#!/usr/bin/env python3
"""Generate polished, deterministic 32x32 pixel-art textures and missing models."""
from pathlib import Path
import json
import random
import struct
import zlib

ROOT = Path(__file__).resolve().parents[1] / "src/main/resources/assets/createaddon"
SIZE = 32

BLOCKS = [
    "line_anchor", "line_terminal", "cable", "support", "roller", "drive",
    "control_panel", "emergency_stop", "station_platform", "cabin_mount",
    "cabin_frame", "cabin_panel", "cabin_glass", "cabin_light",
    "cargo_mount", "cargo_container", "cabin_launch_panel",
]
ITEMS = ["line_connector", "cable_spool", "cabin_builder", "cableway_cabin", "station_marker"]

# dark / body / highlight / accent. Separate palettes keep the industrial parts readable.
PALETTES = {
    "line_anchor": ((32,39,45),(103,115,124),(205,151,82),(232,190,118)),
    "line_terminal": ((28,35,42),(79,91,101),(166,177,184),(224,166,91)),
    "cable": ((19,23,27),(65,72,78),(161,169,174),(216,180,118)),
    "support": ((27,34,40),(83,96,106),(171,181,187),(214,157,87)),
    "roller": ((35,31,26),(113,76,42),(207,145,67),(239,193,111)),
    "drive": ((27,33,40),(75,87,98),(189,130,62),(244,190,100)),
    "control_panel": ((22,30,38),(53,69,82),(122,159,178),(76,205,170)),
    "emergency_stop": ((34,34,31),(196,151,38),(248,207,67),(181,48,42)),
    "station_platform": ((37,42,46),(94,103,109),(169,175,177),(210,151,79)),
    "cabin_mount": ((28,35,42),(79,92,102),(178,189,196),(214,159,88)),
    "cabin_frame": ((39,31,23),(121,82,45),(211,157,91),(242,204,139)),
    "cabin_panel": ((20,44,66),(35,91,133),(81,157,199),(154,207,230)),
    "cabin_glass": ((15,49,68),(28,105,137),(86,179,204),(191,234,242)),
    "cabin_light": ((40,43,41),(123,129,117),(223,220,184),(255,246,196)),
    "cargo_mount": ((28,36,43),(83,97,107),(171,182,188),(214,155,83)),
    "cargo_container": ((48,24,24),(127,39,36),(194,62,54),(241,126,94)),
    "cabin_launch_panel": ((26,34,41),(68,82,93),(174,184,190),(74,203,167)),
    "line_connector": ((24,35,46),(66,105,132),(155,194,214),(223,174,103)),
    "cable_spool": ((28,34,39),(85,94,101),(177,184,188),(217,161,91)),
    "cabin_builder": ((36,28,47),(91,61,120),(171,129,199),(231,198,238)),
    "cableway_cabin": ((23,42,54),(57,104,126),(160,206,218),(222,174,98)),
    "station_marker": ((43,36,23),(151,108,36),(231,183,69),(255,229,135)),
}

def png_rgba(pixels, width=SIZE, height=SIZE):
    raw = b"".join(
        b"\\x00" + bytes(channel for pixel in pixels[y*width:(y+1)*width] for channel in pixel)
        for y in range(height)
    )
    def chunk(tag, data):
        return struct.pack(">I", len(data)) + tag + data + struct.pack(">I", zlib.crc32(tag + data) & 0xffffffff)
    return (b"\\x89PNG\\r\\n\\x1a\\n"
            + chunk(b"IHDR", struct.pack(">IIBBBBB", width, height, 8, 6, 0, 0, 0))
            + chunk(b"IDAT", zlib.compress(raw, 9))
            + chunk(b"IEND", b""))

def paint(name, palette):
    random.seed("create-cableways:" + name)
    shadow, body, bright, accent = palette
    pixels = [shadow] * (SIZE * SIZE)

    def put(x, y, color):
        if 0 <= x < SIZE and 0 <= y < SIZE:
            pixels[y * SIZE + x] = color

    def rect(x1, y1, x2, y2, color):
        for y in range(y1, y2 + 1):
            for x in range(x1, x2 + 1):
                put(x, y, color)

    def border(x1, y1, x2, y2, outer, inner):
        rect(x1, y1, x2, y1, outer)
        rect(x1, y2, x2, y2, shadow)
        rect(x1, y1, x1, y2, outer)
        rect(x2, y1, x2, y2, shadow)
        if x2-x1 > 3 and y2-y1 > 3:
            rect(x1+1, y1+1, x2-1, y1+1, inner)

    # Fine brushed-metal grain, restrained so the main silhouette remains readable.
    for y in range(SIZE):
        for x in range(SIZE):
            if random.random() < 0.075:
                put(x, y, random.choice((shadow, body, body, bright)))

    border(1, 1, 30, 30, bright, body)
    rect(3, 3, 28, 28, body)

    # Repeating narrow machining grooves.
    for x in range(5, 28, 5):
        for y in range(5, 28):
            if (x + y) % 4:
                put(x, y, shadow)
            else:
                put(x+1, y, bright)

    # Four rivets, each with a lit upper edge and a dark lower edge.
    for x, y in ((4,4),(27,4),(4,27),(27,27)):
        put(x, y, bright); put(x+1, y, accent)
        put(x, y+1, shadow); put(x+1, y+1, body)

    if name in ("cable", "cable_spool"):
        rect(2, 13, 29, 18, shadow)
        for y in range(14, 18):
            for x in range(2, 30):
                put(x, y, bright if (x+y) % 5 == 0 else body)
        for x in range(3, 30, 4):
            put(x, 12, accent); put(x, 19, shadow)
        if name == "cable_spool":
            rect(7, 5, 24, 10, accent); rect(7, 21, 24, 26, accent)
            rect(12, 4, 19, 27, bright); rect(14, 6, 17, 25, shadow)
    elif name in ("emergency_stop", "station_marker"):
        rect(5, 5, 26, 26, accent)
        border(6, 6, 25, 25, bright, body)
        if name == "emergency_stop":
            rect(11, 9, 20, 22, (196, 39, 35))
            rect(13, 7, 18, 8, bright)
            rect(13, 23, 18, 24, shadow)
        else:
            rect(9, 8, 22, 10, bright)
            rect(11, 11, 20, 23, body)
            rect(13, 13, 18, 21, accent)
    elif name in ("control_panel", "cabin_launch_panel", "cabin_builder"):
        rect(5, 5, 26, 26, shadow)
        border(6, 6, 25, 25, bright, body)
        rect(9, 9, 22, 15, (24, 45, 54))
        rect(10, 10, 21, 11, bright)
        rect(11, 13, 15, 14, accent)
        for x, color in ((10,(71,198,135)),(16,(221,174,87)),(22,(208,76,63))):
            rect(x-1, 18, x+1, 21, color)
        rect(10, 23, 21, 24, bright)
    elif name in ("cabin_glass", "cabin_light", "cableway_cabin"):
        rect(5, 5, 26, 26, shadow)
        border(6, 6, 25, 25, bright, body)
        rect(9, 9, 22, 22, bright if name == "cabin_light" else body)
        for offset in range(0, 11, 3):
            for i in range(7):
                put(10 + offset + i, 10 + i, accent)
        if name == "cabin_light":
            rect(12, 12, 19, 19, (255,247,205))
        elif name == "cableway_cabin":
            rect(8, 23, 23, 25, accent)
    elif name in ("cabin_panel", "cargo_container"):
        rect(5, 5, 26, 26, body)
        border(5, 5, 26, 26, bright, shadow)
        for x in (8, 15, 22):
            rect(x, 8, x+1, 23, accent)
        rect(8, 8, 23, 9, bright); rect(8, 22, 23, 23, shadow)
        for x, y in ((9,11),(22,11),(9,20),(22,20)):
            put(x, y, bright)
    elif name in ("line_anchor", "line_terminal", "roller", "cabin_mount", "cargo_mount"):
        rect(8, 5, 23, 26, body)
        border(8, 5, 23, 26, bright, shadow)
        rect(13, 3, 18, 28, accent)
        rect(5, 13, 26, 18, bright)
        rect(11, 11, 20, 20, shadow)
        rect(13, 13, 18, 18, accent)
    elif name == "drive":
        rect(5, 5, 26, 26, shadow)
        border(5, 5, 26, 26, bright, body)
        rect(9, 9, 22, 22, accent)
        rect(12, 12, 19, 19, shadow)
        rect(14, 8, 17, 23, bright)
        rect(8, 14, 23, 17, bright)
    elif name == "support":
        rect(13, 4, 18, 27, bright)
        rect(5, 8, 26, 11, accent)
        rect(8, 21, 23, 24, shadow)
        for y in range(12, 21, 3):
            rect(10, y, 21, y+1, body)
    elif name == "station_platform":
        for y in range(7, 27, 4):
            rect(4, y, 27, y+1, bright)
            rect(4, y+2, 27, y+2, shadow)
        for x in range(7, 27, 6):
            rect(x, 5, x+1, 27, accent)
    elif name == "cabin_frame":
        rect(7, 7, 10, 25, bright); rect(21, 7, 24, 25, bright)
        rect(7, 7, 24, 10, accent); rect(7, 22, 24, 25, accent)
        rect(12, 12, 19, 20, shadow)
    else:
        rect(5, 5, 26, 26, body)
        border(5, 5, 26, 26, bright, shadow)
        rect(14, 7, 17, 24, accent)
        rect(7, 14, 24, 17, bright)

    return png_rgba(pixels)

def write_json(path, data):
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(data, indent=2) + "\\n", encoding="utf-8")

def main():
    (ROOT / "textures/block").mkdir(parents=True, exist_ok=True)
    (ROOT / "textures/item").mkdir(parents=True, exist_ok=True)

    for name in BLOCKS:
        (ROOT / "textures/block" / f"{name}.png").write_bytes(paint(name, PALETTES[name]))
        model = ROOT / "models/block" / f"{name}.json"
        if model.exists():
            data = json.loads(model.read_text(encoding="utf-8"))
            textures = data.setdefault("textures", {})
            # Keep each model's UV/geometry, but bind every texture slot to its own art.
            for key in list(textures):
                textures[key] = f"createaddon:block/{name}"
            if not textures:
                textures["all"] = f"createaddon:block/{name}"
            write_json(model, data)
        else:
            write_json(model, {"parent":"minecraft:block/cube_all",
                               "textures":{"all":f"createaddon:block/{name}"}})
        blockstate = ROOT / "blockstates" / f"{name}.json"
        if not blockstate.exists():
            write_json(blockstate, {"variants":{"":{"model":f"createaddon:block/{name}"}}})
        item_model = ROOT / "models/item" / f"{name}.json"
        if not item_model.exists():
            write_json(item_model, {"parent":f"createaddon:block/{name}"})

    for name in ITEMS:
        (ROOT / "textures/item" / f"{name}.png").write_bytes(paint(name, PALETTES[name]))
        item_model = ROOT / "models/item" / f"{name}.json"
        write_json(item_model, {"parent":"minecraft:item/generated",
                                "textures":{"layer0":f"createaddon:item/{name}"}})

    print(f"Generated {len(BLOCKS)} block textures and {len(ITEMS)} item textures at {SIZE}x{SIZE}.")

if __name__ == "__main__":
    main()
