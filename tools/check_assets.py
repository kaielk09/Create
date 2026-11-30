#!/usr/bin/env python3
"""Lightweight resource-pack audit for blockstates, models, and texture references."""
from pathlib import Path
import json, re, sys
root=Path(__file__).resolve().parents[1]/"src/main/resources/assets/createaddon"
errors=[]
for folder in ("blockstates","models/block","models/item"):
 for p in (root/folder).glob("*.json"):
  try: json.loads(p.read_text())
  except Exception as e: errors.append(f"Invalid JSON {p.relative_to(root)}: {e}")
for p in (root/"models").rglob("*.json"):
 try: data=json.loads(p.read_text())
 except Exception: continue
 for key,val in data.get("textures",{}).items():
  if not isinstance(val,str) or ":" not in val: continue
  namespace,path=val.split(":",1)
  if namespace=="createaddon":
   texture=root/"textures"/(path+".png")
   if not texture.exists(): errors.append(f"Missing texture referenced by {p.relative_to(root)}: {texture.relative_to(root)}")
if errors:
 print("\n".join(errors)); sys.exit(1)
print("Resource audit passed.")
