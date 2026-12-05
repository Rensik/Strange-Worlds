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
- NeoForge ModDevGradle
- Dynamic Dimensions 0.10.0 source (MIT), pinned to upstream commit `cb83d221d3b6688dab267bafe496cf34f349846a`

The Dynamic Dimensions source is pinned as a Git submodule at `external/DynamicDimensions`. The root Gradle build builds its NeoForge jar from that source before compiling this prototype. This avoids reliance on the currently unavailable Galacticraft/Terra Maven host and keeps the dependency source and version reproducible.

### Commands

Run these commands in a development world with permission level 2:

- `/swpoc create` — create the sample dynamic dimension, or load it if it is already known.
- `/swpoc visit` — teleport into the sample world.
- `/swpoc unload` — save and unload the sample world.
- `/swpoc load` — restore a previously created sample world.
- `/swpoc status` — report whether the world is known and currently loaded.

The sample world uses a desert biome source with the registered vanilla Overworld noise settings. The generator reads that settings holder directly instead of copying the live Overworld generator, because GameTest servers can use a different generator for their test world. This keeps the sample profile deterministic across development and automated-test environments while isolating biome-source customization.

### Automated test

`./gradlew runGameTestServer` runs the lifecycle test: it creates a dynamic dimension, checks its biome source, writes and saves a marker block, unloads and reloads the dimension, verifies the marker survived, checks catalog serialization, and deletes only the temporary test dimension.

The test is registered through `RegisterGameTestsEvent` and its method is static. NeoForge uses the annotation's `templateNamespace` both to identify the test namespace and to resolve its structure template. The test class name is automatically prefixed to the annotation's `template` value when Minecraft resolves the structure. The existing structure is `data/minecraft/structure/dimensionlifecyclegametests.empty.nbt`, so the annotation must use `template = "empty"` with `templateNamespace = "minecraft"`; repeating the class-name prefix in `template` produces an invalid doubled path. The run configurations explicitly enable both `strangeworlds_poc` and `minecraft` GameTest namespaces.

The test emits STARTED and PASSED markers. CI requires both markers, so a server launch that exits successfully without running the test is treated as a failure.

### Restart test

Dynamic Dimensions does **not** persist its own list of created dimensions across restarts. The POC stores dimension IDs and their generation-profile IDs in a mod-owned `SavedData` catalog attached to the Overworld. A `DynamicDimensionLoadCallback` reads that catalog and explicitly reloads each known dimension with its recorded profile.

CI automates the full process restart using an isolated dedicated-server run directory. The `prepare` process creates the test dimension, writes a diamond-block marker, and shuts down normally. The `verify` process starts against the same save, then requires the restored dimension and marker block to exist. The workflow requires explicit PREPARED and PASSED log markers, so a server that merely starts or exits without completing the check does not count as a pass.

Manual restart check:
1. Clone with `git clone --recurse-submodules`, or run `git submodule update --init --recursive` in an existing checkout.
2. Start a fresh development world.
3. Run `/swpoc create`, then `/swpoc visit`.
4. Place a distinctive block and record its coordinates.
5. Leave the dimension, then stop the server normally.
6. Restart the same save.
7. Run `/swpoc status`; it should report `known=true, loaded=true` because the mod-owned catalog restores it.
8. Visit the dimension and verify the block remains.

### Known limitations

- This is a single fixed sample dimension, not the final arbitrary world catalog.
- The generator reuses the Overworld noise settings and changes the biome source to desert. It does not yet implement Strange Worlds' different physical laws.
- The automated lifecycle GameTest covers create, biome lookup, save, unload, reload, marker persistence, catalog serialization, and cleanup within one server process. CI also runs a separate dedicated-server restart test: one server process creates the dimension and saves a marker, shuts down normally, and a second process must restore the dimension from the Overworld catalog and find that marker. This verifies process-restart persistence rather than only unload/reload within one process.
- Dedicated-server multiplayer synchronization and multiple simultaneous dynamic worlds still require verification.
- No production gameplay, portal, convergence, or sponge systems are included.
- Dynamic Dimensions uses internal Minecraft access and must be evaluated for compatibility and long-term maintenance before approval as a permanent dependency.

## Build

Requirements: Java 21 and Git with submodules initialized.

```sh
git submodule update --init --recursive
./gradlew build
./gradlew runGameTestServer
```
