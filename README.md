# More Biomes

A **Fabric** Minecraft mod for **1.21.1** that adds **42** custom overworld biomes with per-biome fog.

## Requirements

- Minecraft 1.21.1
- [Fabric Loader](https://fabricmc.net/use/)
- [Fabric API](https://modrinth.com/mod/fabric-api)
- [TerraBlender](https://modrinth.com/mod/terrablender) (Fabric)

### Run better / look better (OptiFine alternative)

**OptiFine** is the most famous performance/graphics mod, but it can’t be bundled into this project (closed license) and doesn’t play well with Fabric.

Install these next to More Biomes instead:

| Goal | Mod | Link |
|------|-----|------|
| Run better (FPS) | **Sodium** | [Modrinth](https://modrinth.com/mod/sodium) |
| Look better (shaders) | **Iris** | [Modrinth](https://modrinth.com/mod/iris) |
| Run better (server/logic) | **Lithium** | [Modrinth](https://modrinth.com/mod/lithium) |

They load automatically in `./gradlew runClient`. For a real install, drop the jars into your `mods` folder with this mod.

## Build

```bash
./gradlew build
```

The mod jar is written to `build/libs/`.

## Run in dev

```bash
./gradlew runClient
```

Create a **new world** so TerraBlender can inject the biomes into generation.

## Biomes

Temperate, cold, arid, lush, fantasy, and coastal sets — birch grove, cloud forest, dune sea, crystal caverns, coral shallows, and more. Each biome ships with its own colors, surface rules, and fog density (peat bogs and cloud forests are thick; deserts stay clear).

## God Armor

Unbreakable, Binding-cursed, soulbound armor found in **Ancient Ruins**.

- Reliquary chests generate rarely in that biome (`god_reliquary` feature)
- Curse of Binding keeps it on; death does not drop or vanish it — it returns on respawn

## Fog

Biome JSON sets fog color. The client mixin scales fog start/end distance from each biome’s density profile, so walking into a cloud forest actually closes in the mist.
