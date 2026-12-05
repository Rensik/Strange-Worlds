# Strange Worlds — Existing Resource and Library Audit

- **Document status:** Initial research; candidates are not approved dependencies
- **Version:** 0.1
- **Research date:** 2026-12-04
- **Target:** Minecraft 1.21.1, NeoForge
- **Design authority:** [Design specification v0.3](../design/Strange_Worlds_Design_Specification_v0.3.md)

## 1. Purpose

Identify existing Minecraft, NeoForge, and open-source foundations that can reduce custom work without compromising the Strange Worlds design.

A library being available for 1.21.1 does not automatically mean it belongs in the mod. We should prefer built-in Minecraft/NeoForge systems, keep optional dependencies limited, check licenses, and verify the exact artifact and minimum NeoForge version before adding anything.

## 2. Recommended baseline: use the platform first

| Existing capability | Potential use in Strange Worlds | Recommendation |
|---|---|---|
| Vanilla data-driven dimensions and worldgen | Dimension definitions, dimension types, noise settings, biome sources, structures, features | Use as the baseline for static/predeclared world-generation definitions |
| NeoForge registries, codecs, and datagen | Convergence/world profiles, anomaly definitions, repeatable JSON generation | Use for extensible definitions; keep runtime save state separate |
| NeoForge SavedData | Server-wide connection graph and per-level persistent state | Use instead of inventing a save framework |
| NeoForge data attachments | Chunk, entity, and player-specific state | Use selectively for data whose ownership matches the attached object |
| Vanilla item data components | Sponge attunement, portable research records, item-specific state | Prefer over a custom item NBT convention |
| Vanilla/NeoForge block entities | Portals, sponge apparatus, research facilities, machines | Use for interactive persistent blocks |
| NeoForge networking | Client/server state synchronization and validated requests | Use for multiplayer authority |
| NeoForge GameTests | Repeatable tests of block, entity, world, and interaction behavior | Integrate from the start |

### Important distinction

Vanilla dimension JSON and world-generation resources describe dimensions and their generation. They do not, by themselves, prove that arbitrary new dimensions can be created after a server has started. Runtime world-instance creation remains the highest-priority technical investigation.

## 3. External library candidates

### 3.1 Dynamic Dimensions

- **Purpose:** Runtime creation, loading, unloading, and deletion of Minecraft dimensions.
- **Source:** [Team Galacticraft / DynamicDimensions](https://github.com/TeamGalacticraft/DynamicDimensions)
- **1.21.1 status found:** The `minecraft/1.21` branch targets Minecraft 1.21.1 and declares library version 0.10.0. The NeoForge module declares NeoForge 21.1.148 for development and a minimum NeoForge version of 21.1.
- **License:** MIT.
- **API verified in source:** `DynamicDimensionRegistry#from(MinecraftServer)`; `createDynamicDimension`; `loadDynamicDimension`; `unloadDynamicDimension`; and `deleteDynamicDimension`. The create/load APIs accept a dimension ID, chunk generator, and dimension type. The library's API documentation says newly registered dimensions are synchronized to clients.
- **Persistence behavior:** Unloading saves the level to disk. Loading an existing ID restores prior level data. The library does not persist its own list of dynamic dimensions across server restarts; the integrating mod must save the catalog and load the dimensions again.
- **Important caveats:** Dimension IDs and dimension types must be unique. Registration/removal may take one tick to complete. The create method overwrites previous data for the same ID; use the load method when restoring an existing world. Deleting a dimension removes its files and is destructive.
- **Potential Strange Worlds use:** This directly addresses the requirement to discover and persist many strange worlds as additional dimensions in one save.
- **Recommendation:** **Highest-priority proof-of-concept candidate.** Test it before writing any custom dimension lifecycle code. Do not approve it as a permanent dependency until persistence, restart recovery, multiplayer synchronization, unique identity/type allocation, custom chunk generators, and safe unload/reload all pass.
- **Dependency note:** Its current NeoForge build declares Bad Packets as a runtime dependency. Confirm the exact published artifact and dependency packaging before integration. The repository also contains optional Sable integration; do not assume it is required for the basic API.

References:
- [Source repository and README/API usage](https://github.com/TeamGalacticraft/DynamicDimensions)
- [Runtime registry API source](https://github.com/TeamGalacticraft/DynamicDimensions/blob/minecraft/1.21/common/src/main/java/dev/galacticraft/dynamicdimensions/api/DynamicDimensionRegistry.java)
- [Current 1.21 branch build properties](https://github.com/TeamGalacticraft/DynamicDimensions/blob/minecraft/1.21/gradle.properties)

### 3.2 Lithostitched

- **Purpose:** Data-driven world-generation compatibility and configurability.
- **Relevant features:** Biome modifiers, template-pool injectors, surface-rule modifiers, and other worldgen tooling.
- **1.21.1 status found:** NeoForge release line exists; CurseForge lists a 1.21.1 NeoForge v1.8.1 release (October 14, 2026).
- **License found:** MIT on the Modrinth 1.21.1 release listing.
- **Potential Strange Worlds use:** Improve compatibility when adding worldgen content alongside other mods/datapacks, especially structures, surface rules, and biome placement.
- **Recommendation:** **Evaluate later; do not make it a core dependency yet.** First prototype world generation using vanilla and NeoForge resources. Add Lithostitched only if it solves a specific compatibility or configurability gap.
- **Caution:** Its API and feature set vary by Minecraft version. Pin and test the exact 1.21.1 NeoForge artifact.

References:
- [Lithostitched project](https://www.curseforge.com/minecraft/mc-mods/lithostitched)
- [1.21.1 file listings](https://www.curseforge.com/minecraft/mc-mods/lithostitched/files/all?page=1&pageSize=20&version=1.21.1)
- [MIT-licensed 1.21.1 NeoForge release listing](https://modrinth.com/mod/lithostitched/version/1.5.4-neoforge-1.21.1)

### 3.3 TerraBlender

- **Purpose:** Compatibility-oriented biome addition and biome distribution.
- **1.21.1 status found:** The project lists 1.21.1 and NeoForge support.
- **License found:** LGPL-3.0-only on Modrinth.
- **Potential Strange Worlds use:** Biome distribution/compatibility if strange-world generation needs to coexist with other mods that inject biomes.
- **Recommendation:** **Conditional candidate.** It is not a substitute for the dimension-instance system or a full terrain generator. Evaluate only if biome-source compatibility becomes a demonstrated problem.
- **Caution:** Review LGPL obligations and confirm the maintained 1.21.1 NeoForge artifact before adopting it.

Reference:
- [TerraBlender project](https://modrinth.com/mod/TerraBlender)

### 3.4 GeckoLib

- **Purpose:** 3D keyframe animation and rendering for entities, blocks, items, armor, and other animated models.
- **1.21.1 status found:** NeoForge 1.21.1 supported; a 4.9.6 release was listed on CurseForge on November 30, 2026.
- **License found:** MIT.
- **Potential Strange Worlds use:** Distinctive creature animation, animated portal machinery, research devices, and unusual organism movement.
- **Recommendation:** **Strong optional candidate for the content/visual phase.** Do not make it a prerequisite for the first dimension, persistence, or convergence prototypes. It is a rendering/animation library, not an entity AI or world simulation framework.

References:
- [GeckoLib project and compatibility](https://modrinth.com/project/geckolib)
- [GeckoLib 1.21.1 NeoForge files](https://www.curseforge.com/minecraft/mc-mods/geckolib/files)

### 3.5 Patchouli

- **Purpose:** Data-driven in-game guidebook and documentation.
- **1.21.1 status found:** Patchouli 1.21.1-93 NeoForge release listed March 8, 2026.
- **Potential Strange Worlds use:** Optional field guide, research journal reference, and discoverable documentation.
- **Recommendation:** **Defer.** The design's research system is more than a guidebook; Patchouli should not become the research database or experimentation engine. A custom research interface may still be needed.
- **Caution:** Confirm current license and dependency requirements before adoption; the version listing alone does not settle suitability.

Reference:
- [Patchouli 1.21.1 NeoForge files](https://www.curseforge.com/minecraft/mc-mods/patchouli/files/all?page=1&pageSize=20&version=1.21.1)

### 3.6 Curios API

- **Purpose:** Expandable accessory/equipment slots and integration API.
- **1.21.1 status found:** NeoForge 1.21.1 release line; 9.6.0+1.21.1 was published November 18, 2026, with later 9.6.1 listing also found.
- **License found:** LGPL-3.0-or-later.
- **Potential Strange Worlds use:** Optional wearable dimensional instruments or equipment if the design later needs dedicated accessory slots.
- **Recommendation:** **Do not add initially.** Minecraft's ordinary equipment and item systems may be sufficient. Add Curios only if a real equipment-slot requirement emerges and compatibility is valuable.
- **Caution:** Review LGPL obligations and the exact minimum NeoForge version; the 9.6.0 listing specifies NeoForge >=21.1.265.

Reference:
- [Curios API 1.21.1 NeoForge release](https://modrinth.com/mod/curios/version/9.6.0%2B1.21.1)

## 4. Development and testing resources

### Official NeoForge MDK

**Recommendation:** Use [NeoForgeMDKs/MDK-1.21.1-ModDevGradle](https://github.com/NeoForgeMDKs/MDK-1.21.1-ModDevGradle) as the initial project scaffold.

Reasons:
- Official NeoForge MDK organization.
- Correct Minecraft 1.21.1 target.
- Java 21 toolchain.
- Existing Gradle wrapper and standard run configurations.
- ModDevGradle is the simpler build setup for a single target version.
- Keep the template's GitHub Actions/test setup where appropriate rather than recreating CI from scratch.

NeoForge also publishes [the 1.21.1 NeoGradle MDK](https://github.com/NeoForgeMDKs/MDK-1.21.1-NeoGradle). It remains a valid alternative if multi-version support becomes a real goal.

### NeoForge GameTests

Use the built-in [NeoForge GameTest system](https://docs.neoforged.net/docs/1.21.1/misc/gametest/) for in-game automated tests. It is suitable for checking interactions and behaviors in a controlled world, and has a dedicated GameTest server run configuration.

**Recommendation:** Add test scaffolding in the first project commit. Do not defer automated tests until after complex world state exists.

## 5. Not selected / not yet justified

The following are deliberately not dependencies at this stage:

- **A separate world-generation overhaul mod:** A content mod is not automatically a reusable world-generation API. Avoid importing a large terrain overhaul merely to borrow a few concepts.
- **A general-purpose animation framework beyond GeckoLib:** No need until the first custom animated entity or block proves it useful.
- **An accessory-slot API:** Not required by the confirmed design yet.
- **A research/technology framework:** Strange Worlds' sample, knowledge, probability, and reverse-engineering rules are specific enough that an existing guidebook or recipe mod is not a replacement.
- **An abstraction loader such as Architectury:** The target is NeoForge only. Add cross-loader abstraction only if multi-loader support becomes an explicit project goal.
- **A custom persistence framework:** Minecraft/NeoForge already provide SavedData, data attachments, and item components.

## 6. Dependency policy

Before adopting any external library, record:
1. Exact project and source repository.
2. Exact Minecraft 1.21.1 NeoForge artifact/version.
3. License and obligations.
4. Required NeoForge version and transitive dependencies.
5. Dedicated-server behavior.
6. Whether it is mandatory or optional.
7. What specific custom code it replaces.
8. What happens if the library is absent or abandoned.

Pin exact versions. Do not use floating or latest-version dependency declarations for reproducible builds.

## 7. Audit conclusion

**Use now:** Official NeoForge MDK, vanilla/NeoForge worldgen, SavedData, data attachments, item data components, block entities, networking, datagen, and GameTests.

**Evaluate when needed:** Lithostitched for worldgen compatibility; TerraBlender for biome distribution; GeckoLib for animated content.

**Defer:** Patchouli for an optional in-game reference guide; Curios for optional accessory slots.

**Prototype first:** Dynamic Dimensions is the leading candidate for runtime creation and lifecycle management of strange-world dimensions. Its persistence catalog, restart recovery, generator integration, and multiplayer synchronization still require a focused prototype.

This audit is a snapshot of publicly listed 1.21.1 compatibility as of the research date. Re-check exact artifacts, source APIs, licenses, and required NeoForge versions when dependencies are actually added.
