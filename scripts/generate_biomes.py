#!/usr/bin/env python3
"""Generate Minecraft 1.21.1 biome JSONs for More Biomes from vanilla templates."""
from __future__ import annotations

import json
import pathlib
import copy

TEMPLATES = pathlib.Path("/tmp")
OUT = pathlib.Path("src/main/resources/data/morebiomes/worldgen/biome")
OUT.mkdir(parents=True, exist_ok=True)


def load(name: str) -> dict:
    return json.loads((TEMPLATES / f"{name}.json").read_text())


def rgb(hex_color: str) -> int:
    h = hex_color.lstrip("#")
    if len(h) == 3:
        h = "".join(c * 2 for c in h)
    return int(h, 16)


def make(
    biome_id: str,
    template: str,
    *,
    temperature: float,
    downfall: float,
    fog: str,
    sky: str,
    water: str,
    water_fog: str,
    grass: str | None = None,
    foliage: str | None = None,
    precipitation: bool = True,
) -> None:
    data = copy.deepcopy(load(template))
    data["temperature"] = temperature
    data["downfall"] = downfall
    data["has_precipitation"] = precipitation
    effects = data["effects"]
    effects["fog_color"] = rgb(fog)
    effects["sky_color"] = rgb(sky)
    effects["water_color"] = rgb(water)
    effects["water_fog_color"] = rgb(water_fog)
    if grass:
        effects["grass_color"] = rgb(grass)
    if foliage:
        effects["foliage_color"] = rgb(foliage)
    # Drop mood/music overrides that might reference wrong ambience keys oddly — keep particle if present
    path = OUT / f"{biome_id}.json"
    path.write_text(json.dumps(data, indent=2) + "\n")
    print("wrote", path)


# id, template, temp, downfall, fog, sky, water, water_fog, grass?, foliage?, precip?
BIOMES = [
    # temperate
    ("birch_grove", "cherry_grove", 0.55, 0.6, "c9d6c4", "7ba3c9", "3f76e4", "050533", "8fbc8f", "6b8f71"),
    ("oak_highland", "windswept_hills", 0.35, 0.55, "c4b89a", "78a0c8", "3f76e4", "050533", "6b7c4a", "5a6b3a"),
    ("maple_forest", "forest", 0.45, 0.7, "e8a84a", "7aa0c0", "3f76e4", "050533", "c45c26", "a84820"),
    ("meadow", "plains", 0.7, 0.45, "e8f0c8", "78a7ff", "3f76e4", "050533", "7cb342", "6aa032"),
    ("prairie", "savanna", 0.85, 0.25, "d4b878", "82a8d8", "3f76e4", "050533", "c4a86a", "8a9a4a"),
    ("rolling_hills", "plains", 0.6, 0.55, "dce8c8", "7aa8e0", "3f76e4", "050533", "b8c98a", "6a8a5a"),
    ("wetland", "swamp", 0.6, 0.9, "6a8a6a", "6a8aaa", "617B64", "232317", "4C763C", "6A7039"),
    ("reed_marsh", "swamp", 0.65, 0.95, "8a9a5a", "6a90a8", "617B64", "232317", "6B8F3C", "5a7a30"),
    ("peat_bog", "swamp", 0.4, 0.95, "4a5a3a", "5a6a70", "4a5a48", "1a1e14", "3a4a28", "2a3020"),
    # cold
    ("tundra", "snowy_taiga", -0.4, 0.2, "d8e0e4", "8290a0", "3938C9", "050533", None, None),
    ("snowy_taiga", "snowy_taiga", -0.5, 0.4, "e8f0f4", "7a8a9a", "3f76e4", "050533", None, None),
    ("ice_cliffs", "frozen_peaks", -0.7, 0.3, "a8d4e8", "90b0c8", "3938C9", "050533", None, None),
    ("glacier_fields", "frozen_peaks", -0.6, 0.25, "c8dce8", "88a0b8", "3938C9", "050533", None, None),
    ("frost_caverns", "dripstone_caves", -0.2, 0.3, "b8d8e8", "607888", "3f76e4", "050533", None, None),
    ("alpine_scree", "windswept_hills", 0.05, 0.35, "a8a098", "8090a0", "3f76e4", "050533", "6a6860", "5a5850"),
    ("wind_scoured_peaks", "frozen_peaks", -0.3, 0.2, "c8d0d4", "8898a8", "3f76e4", "050533", None, None),
    # arid
    ("red_desert", "desert", 2.0, 0.0, "e8a060", "c0d0e8", "3f76e4", "050533", None, None, False),
    ("dune_sea", "desert", 2.0, 0.0, "e8c878", "c8d8e8", "3f76e4", "050533", None, None, False),
    ("salt_flats", "desert", 1.6, 0.0, "f0f0e8", "d0d8e0", "8a9aaa", "3a4048", None, None, False),
    ("badlands", "badlands", 2.0, 0.0, "c4784a", "b0c0d8", "3f76e4", "050533", None, None, False),
    ("scrubland", "savanna", 1.2, 0.15, "c4b078", "90b0d0", "3f76e4", "050533", "a89058", "6a7a40"),
    ("volcanic_ash_plain", "badlands", 1.4, 0.1, "6a6868", "687078", "3a4048", "1a1818", "4a4848", "3a3838", False),
    ("lava_tubes", "dripstone_caves", 1.1, 0.05, "3a2a28", "403830", "3a2820", "1a1210", None, None, False),
    # lush
    ("jungle_canopy", "jungle", 0.95, 0.9, "3a8a4a", "78a0ff", "3f76e4", "050533", "1a5a2a", "0a4a1a"),
    ("mangrove_coast", "mangrove_swamp", 0.8, 0.9, "6a8a6a", "78a8c8", "3a7a6a", "1a3a30", "2a5a4a", "1a4a3a"),
    ("bamboo_thicket", "jungle", 0.85, 0.8, "a8c878", "78b0ff", "3f76e4", "050533", "5a8a3a", "4a7a2a"),
    ("flowering_savanna", "savanna", 1.1, 0.35, "e8c84a", "88b0e0", "3f76e4", "050533", "6a9a3a", "c4782a"),
    ("cloud_forest", "jungle", 0.55, 0.95, "a8c8b0", "90a8b8", "3f76e4", "050533", "4a7a5a", "3a6a4a"),
    ("fungal_woodland", "mushroom_fields", 0.5, 0.85, "c4784a", "6a8090", "3f76e4", "050533", "6a4a3a", "3a5a2a"),
    ("bioluminescent_grove", "mushroom_fields", 0.7, 0.9, "1a3a3a", "203040", "2a6a6a", "0a1a20", "3ad4b0", "1a8a70"),
    # fantasy
    ("crystal_caverns", "dripstone_caves", 0.4, 0.4, "a878e8", "504878", "6a4aaa", "2a1a40", None, None),
    ("floating_isles", "windswept_hills", 0.5, 0.5, "7ab8e8", "90c0f0", "3f76e4", "050533", "6a9a5a", "5a8a4a"),
    ("corrupted_waste", "badlands", 0.6, 0.3, "6a3a4a", "3a2a3a", "4a2030", "1a1018", "3a2a3a", "6a3a4a", False),
    ("mirror_lake_basin", "cherry_grove", 0.45, 0.7, "a8d0d8", "88b0c8", "4a7a8a", "2a3a44", "4a7a5a", "3a6a4a"),
    ("storm_plains", "plains", 0.55, 0.95, "8aa0b0", "4a5a6a", "3f76e4", "050533", "4a5a6a", "3a4a3a"),
    ("ancient_ruins", "forest", 0.6, 0.6, "c4b898", "7a8a90", "3f76e4", "050533", "7a7a6a", "4a6a4a"),
    # coastal
    ("rocky_shore", "beach", 0.4, 0.6, "8aa0a8", "7a98b0", "3f76e4", "050533", None, None),
    ("coral_shallows", "warm_ocean", 0.6, 0.5, "e8c878", "78c0e8", "2a8aaa", "1a5a6a"),
    ("kelp_forest", "beach", 0.35, 0.7, "3a8a6a", "6080a0", "1a4a3a", "0a2a20", None, None),
    ("tide_pools", "beach", 0.5, 0.65, "4a7a8a", "78a8c0", "3f76e4", "050533", None, None),
    ("river_delta", "swamp", 0.7, 0.85, "c4b878", "78a8c8", "617B64", "232317", "6a8a5a", "5a7a4a"),
    ("flooded_forest", "mangrove_swamp", 0.85, 0.95, "5a8a6a", "68a0b0", "3a7a6a", "1a3a30", "2a5a4a", "1a4a3a"),
]

for entry in BIOMES:
    biome_id, template, temp, down, fog, sky, water, water_fog = entry[:8]
    grass = entry[8] if len(entry) > 8 else None
    foliage = entry[9] if len(entry) > 9 else None
    precip = entry[10] if len(entry) > 10 else True
    make(
        biome_id,
        template,
        temperature=temp,
        downfall=down,
        fog=fog,
        sky=sky,
        water=water,
        water_fog=water_fog,
        grass=grass,
        foliage=foliage,
        precipitation=precip,
    )

print(f"Generated {len(BIOMES)} biomes")
