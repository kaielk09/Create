#!/usr/bin/env python3
"""Generate unique 16x16 pixel-art textures for Create Cableways (stdlib only)."""
from pathlib import Path
import json, random, struct, zlib

ROOT = Path(__file__).resolve().parents[1] / "src/main/resources/assets/createaddon"
PALETTES = {
 "line_anchor":((91,64,39),(156,104,55),(218,163,91)),
 "line_terminal":((36,43,51),(72,83,95),(133,144,153)),
 "cable":((35,38,43),(83,89,95),(158,164,168)),
 "support":((44,51,58),(90,101,110),(164,173,179)),
 "roller":((92,58,27),(154,102,45),(212,160,91)),
 "drive":((52,55,61),(176,117,51),(226,168,91)),
 "control_panel":((36,44,52),(78,98,116),(77,166,212)),
 "emergency_stop":((211,161,39),(238,194,53),(166,42,38)),
 "station_platform":((62,67,72),(111,119,125),(183,188,190)),
 "cabin_mount":((44,50,56),(112,124,134),(184,195,202)),
 "cabin_frame":((103,69,37),(171,120,62),(230,183,116)),
 "cabin_panel":((26,77,129),(45,125,181),(96,180,224)),
 "cabin_glass":((22,83,125),(54,148,192),(170,226,242)),
 "cabin_light":((71,74,69),(181,185,173),(248,244,210)),
 "cargo_mount":((39,46,53),(88,101,111),(156,169,179)),
 "cargo_container":((123,34,32),(178,49,44),(229,91,78)),
 "line_connector":((36,48,61),(89,136,172),(196,216,231)),
 "cable_spool":((44,49,54),(124,131,137),(202,208,214)),
 "cabin_builder":((51,42,65),(120,83,156),(220,190,235)),
 "station_marker":((178,128,34),(235,195,54),(255,230,127)),
}
def png_rgba(pixels, w=16, h=16):
    raw = b"".join(b"\x00" + bytes(v for px in pixels[y*w:(y+1)*w] for v in px) for y in range(h))
    def chunk(tag, data): return struct.pack(">I",len(data))+tag+data+struct.pack(">I",zlib.crc32(tag+data)&0xffffffff)
    return b"\x89PNG\r\n\x1a\n"+chunk(b"IHDR",struct.pack(">IIBBBBB",w,h,8,6,0,0,0))+chunk(b"IDAT",zlib.compress(raw,9))+chunk(b"IEND",b"")
def texture(name, palette):
    random.seed(name); dark, mid, light = palette
    pixels=[dark]*256
    for i in range(38):
        x=random.randrange(16); y=random.randrange(16); pixels[y*16+x]=random.choice((mid,mid,light))
    def put(x,y,c):
        if 0<=x<16 and 0<=y<16: pixels[y*16+x]=c
    def rect(x1,y1,x2,y2,c):
        for y in range(y1,y2+1):
            for x in range(x1,x2+1): put(x,y,c)
    # Unique motif per block/item; pixel patterns are intentionally crisp Minecraft-scale.
    if name in ("cable","cable_spool"):
        for y in range(0,16,3):
            rect(0,y,15,y,mid)
        for x in range(16): put(x,x,light); put(x,15-x,mid)
    elif name in ("emergency_stop","station_marker"):
        for y in range(16):
            for x in range(16):
                if (x+y)%6<2: put(x,y,light)
        rect(5,5,10,10,mid); rect(7,6,8,9,light)
    elif name in ("cabin_glass","cabin_light"):
        rect(2,2,13,13,mid); rect(3,3,4,12,light); rect(5,4,12,4,light)
    elif name in ("control_panel","drive","cabin_builder"):
        rect(1,1,14,14,mid); rect(3,3,6,6,light); rect(9,3,12,6,dark); rect(4,9,11,10,light); rect(7,12,8,13,light)
    elif name in ("cabin_panel","cargo_container"):
        rect(1,1,14,14,mid)
        for x in (2,7,12): rect(x,2,x+1,13,light)
        rect(2,2,13,3,dark); rect(2,12,13,13,dark)
    else:
        rect(1,1,14,14,mid)
        for x,y in ((2,2),(13,2),(2,13),(13,13)): put(x,y,light)
        rect(6,2,9,13,dark); rect(7,2,7,13,light)
    return png_rgba(pixels)

# Give every block its own texture file and update its model's texture bindings.
for name in list(PALETTES)[:16]:
    (ROOT/"textures/block").mkdir(parents=True,exist_ok=True)
    (ROOT/"textures/block"/f"{name}.png").write_bytes(texture(name,PALETTES[name]))
    model=ROOT/"models/block"/f"{name}.json"
    if model.exists():
        data=json.loads(model.read_text())
        data["textures"]={k:f"createaddon:block/{name}" for k in data.get("textures",{})}
        model.write_text(json.dumps(data,indent=2)+"\n")
# Each utility item gets its own icon texture and model.
for name in list(PALETTES)[16:]:
    (ROOT/"textures/item").mkdir(parents=True,exist_ok=True)
    (ROOT/"textures/item"/f"{name}.png").write_bytes(texture(name,PALETTES[name]))
    model=ROOT/"models/item"/f"{name}.json"
    if model.exists():
        model.write_text(json.dumps({"parent":"minecraft:item/generated","textures":{"layer0":f"createaddon:item/{name}"}},indent=2)+"\n")
print(f"Generated {len(PALETTES)} custom 16x16 textures.")
