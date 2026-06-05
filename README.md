# Stellar Echoes

A celestial magic mod for Minecraft 1.21.11 (Fabric). Mine Starfall Crystal Ore, craft Star Fragments, and wield the Starweave Wand to reveal hidden creatures with starlight.

## Requirements

- Minecraft 1.21.11
- [Fabric Loader](https://fabricmc.net/use/installer/) 0.19.3+
- [Fabric API](https://modrinth.com/mod/fabric-api)

## Content

### Items

| Item | Description |
|------|-------------|
| Celestial Dust | Base crafting material, found in creative mode |
| Star Fragment | Crafted from Celestial Dust, used in all recipes |
| Starweave Wand | Applies Glowing to all entities within 8 blocks; 128 durability, 2s cooldown |

### Blocks

| Block | Description |
|-------|-------------|
| Starfall Crystal Ore | Generates underground (Y 60–120), drops 3–7 XP, requires a pickaxe |
| Astral Lantern | Light level 15, non-opaque glass block |
| Void Blossom | Purple flower, generates naturally, breaks instantly |

## Crafting Recipes

**Star Fragment**
```
[Celestial Dust][Celestial Dust]
[Celestial Dust][Celestial Dust]
```

**Astral Lantern**
```
[Glass][Glass        ][Glass]
[Glass][Star Fragment][Glass]
[Glass][Glass        ][Glass]
```

**Starweave Wand**
```
[_][_              ][Star Fragment]
[_][Star Fragment  ][_            ]
[Blaze Rod][_      ][_            ]
```

## World Generation

Starfall Crystal Ore generates in all overworld biomes between Y=60 and Y=120, in veins of up to 6 blocks, with 4 attempts per chunk. It replaces both stone and deepslate.

## Building

```bash
./gradlew build
```

The compiled `.jar` will be in `build/libs/`.

## Running in Development

```bash
./gradlew runClient
```

Or use the **Minecraft Client** run configuration in IntelliJ IDEA after importing the Gradle project.

## License

All Rights Reserved.
