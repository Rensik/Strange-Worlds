# Strange Worlds

A Minecraft mod about strange dimensions, dimensional convergence, exploration, research, and emergent gameplay.

## Project documentation

- [Documentation index](docs/README.md)
- [Current design baseline — v0.3](docs/design/Strange_Worlds_Design_Specification_v0.3.md)
- [Technical architecture proposal](docs/implementation/technical-architecture-proposal-v0.1.md)
- [Existing resource and library audit](docs/implementation/resource-audit-v0.1.md)

## Isolated technical prototype

This branch contains the first runtime-dimension proof-of-concept. It is deliberately separate from the main branch and is not the production mod implementation.

- Minecraft 1.21.1
- NeoForge 21.1.268
- Java 21
- Official NeoForge ModDevGradle MDK
- Dynamic Dimensions 0.10.0 (MIT)

### Commands

Run these commands in a development world with permission level 2:

- `/swpoc create` — create the sample dynamic dimension, or load it if it is already known.
- `/swpoc visit` — teleport into the sample world.
- `/swpoc unload` — save and unload the sample world.
- `/swpoc load` — restore a previously created sample world.
- `/swpoc status` — report whether the world is known and currently loaded.

The sample world uses a desert biome source with the Overworld noise settings. This isolates biome-source customization while keeping the first prototype small.

### Automated test

`./gradlew runGameTestServer` creates a dynamic dimension, checks its biome source, writes and saves a marker block, unloads and reloads the dimension, verifies the marker survived, and deletes only the temporary test dimension.

### Restart test

Dynamic Dimensions records created dimension IDs in world metadata but does not store the mod's generator/type configuration. The POC registers a `DynamicDimensionLoadCallback` that reconstructs the sample generator and dimension type when the same save restores known dynamic dimensions.

Manual restart check:
1. Start a fresh development world.
2. Run `/swpoc create`, then `/swpoc visit`.
3. Place a distinctive block and record its coordinates.
4. Leave the dimension, then stop the server normally.
5. Restart the same save.
6. Run `/swpoc status`; it should report `known=true, loaded=true`.
7. Visit the dimension and verify the block remains.

### Known limitations

- This is a single fixed sample dimension, not the final arbitrary world catalog.
- The generator reuses the Overworld noise settings and changes the biome source to desert. It does not yet implement Strange Worlds' different physical laws.
- Dedicated-server multiplayer synchronization and multiple simultaneous dynamic worlds still require manual verification.
- No production gameplay, portal, convergence, or sponge systems are included.
- Dynamic Dimensions uses internal Minecraft access and must be evaluated for compatibility and long-term maintenance before approval as a permanent dependency.

## Build

Requirements: Java 21.

```sh
./gradlew build
./gradlew runGameTestServer
```
