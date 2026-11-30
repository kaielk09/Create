#!/usr/bin/env python3
"""Strict audit for registered Cableways blocks, items, models and textures."""
from pathlib import Path
import json
import re
import struct
import sys

ROOT = Path(__file__).resolve().parents[1]
ASSETS = ROOT / "src/main/resources/assets/createaddon"
JAVA = ROOT / "src/main/java/pl/kamil/createaddon/registry"
errors = []

def read_json(path):
    try:
        return json.loads(path.read_text(encoding="utf-8"))
    except Exception as exc:
        errors.append(f"Invalid JSON {path.relative_to(ROOT)}: {exc}")
        return None

blocks_source = (JAVA / "ModBlocks.java").read_text(encoding="utf-8")
items_source = (JAVA / "ModItems.java").read_text(encoding="utf-8")

block_fields = dict(re.findall(
    r"DeferredBlock<[^>]+>\\s+([A-Z0-9_]+)\\s*=\\s*BLOCKS\\.register\\(\\s*\"([^\"]+)\"",
    blocks_source
))
if not block_fields:
    errors.append("Could not discover registered blocks in ModBlocks.java")

block_item_fields = re.findall(
    r"registerSimpleBlockItem\\(ModBlocks\\.([A-Z0-9_]+)\\)",
    items_source
)
block_items = [block_fields[field] for field in block_item_fields if field in block_fields]
for field in block_item_fields:
    if field not in block_fields:
        errors.append(f"Block item references unknown ModBlocks field: {field}")

standalone_items = re.findall(
    r"ITEMS\\.register\\(\\s*\"([^\"]+)\"",
    items_source
)
all_items = sorted(set(block_items + standalone_items))

for folder in ("blockstates", "models/block", "models/item"):
    for path in (ASSETS / folder).glob("*.json"):
        read_json(path)

for name in block_fields.values():
    state_path = ASSETS / "blockstates" / f"{name}.json"
    model_path = ASSETS / "models/block" / f"{name}.json"
    texture_path = ASSETS / "textures/block" / f"{name}.png"
    if not state_path.exists():
        errors.append(f"Missing blockstate for registered block {name}")
    if not model_path.exists():
        errors.append(f"Missing block model for registered block {name}")
    if not texture_path.exists():
        errors.append(f"Missing block texture for registered block {name}")

for name in all_items:
    model_path = ASSETS / "models/item" / f"{name}.json"
    if not model_path.exists():
        errors.append(f"Missing item model for registered item {name}")

for model_path in (ASSETS / "models").rglob("*.json"):
    data = read_json(model_path)
    if not isinstance(data, dict):
        continue
    parent = data.get("parent")
    if isinstance(parent, str) and parent.startswith("createaddon:"):
        parent_path = ASSETS / "models" / (parent.split(":", 1)[1] + ".json")
        if not parent_path.exists():
            errors.append(f"Missing model parent {parent} referenced by {model_path.relative_to(ROOT)}")
    for value in data.get("textures", {}).values():
        if not isinstance(value, str) or ":" not in value:
            continue
        namespace, texture = value.split(":", 1)
        if namespace == "createaddon":
            texture_path = ASSETS / "textures" / (texture + ".png")
            if not texture_path.exists():
                errors.append(f"Missing texture {value} referenced by {model_path.relative_to(ROOT)}")

for texture_path in (ASSETS / "textures").rglob("*.png"):
    try:
        data = texture_path.read_bytes()
        if data[:8] != b"\\x89PNG\\r\\n\\x1a\\n":
            errors.append(f"Invalid PNG signature: {texture_path.relative_to(ROOT)}")
            continue
        width, height = struct.unpack(">II", data[16:24])
        if width < 1 or height < 1:
            errors.append(f"Invalid PNG dimensions: {texture_path.relative_to(ROOT)}")
    except Exception as exc:
        errors.append(f"Cannot read texture {texture_path.relative_to(ROOT)}: {exc}")

if errors:
    print("\\n".join(f"ERROR: {error}" for error in errors))
    sys.exit(1)

print(f"Resource audit passed: {len(block_fields)} blocks, {len(all_items)} item models.")
