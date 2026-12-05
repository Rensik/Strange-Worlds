# Strange Worlds — Technical Architecture Proposal

- **Document status:** Initial technical proposal; not an implementation commitment
- **Version:** 0.1
- **Date:** 2026-12-04
- **Target:** Minecraft 1.21.1, NeoForge, Java 21
- **Design authority:** [Design specification v0.3](../design/Strange_Worlds_Design_Specification_v0.3.md)
- **Implementation status:** Not started

## 1. Purpose

This document proposes a technical shape for implementing the confirmed Strange Worlds design. It is deliberately provisional. It must not turn unresolved gameplay questions into technical assumptions or constrain the design to whatever is easiest to code.

The governing rule is to use Minecraft, NeoForge, and suitable existing open-source capabilities where they satisfy the design. Custom systems should be built only for the parts that are genuinely unique to Strange Worlds.

## 2. Baseline and project foundation

### Confirmed project constraints

- Minecraft 1.21.1.
- NeoForge.
- Java 21.
- Single-player and multiplayer are first-class.
- The server is authoritative for shared world state.
- Persistent world history and transformations are required.

### Recommendation

Start from the official **NeoForge 1.21.1 ModDevGradle MDK**, rather than assembling a Gradle project manually. NeoForge publishes both ModDevGradle and NeoGradle MDKs; its documentation endorses both. ModDevGradle is the simpler fit for a project targeting one Minecraft version. Retain the generated Gradle wrapper, run configurations, metadata conventions, and example workflow where useful.

Do not add optional runtime libraries to the initial project template. Add each dependency only after a concrete feature requires it and its exact 1.21.1 NeoForge release, license, and transitive dependencies have been checked.

## 3. Proposed module boundaries

Keep gameplay systems separated by responsibility, with explicit interfaces between them. These are conceptual boundaries, not a demand to create a large number of tiny packages immediately.

| Area | Responsibility |
|---|---|
| `bootstrap` | Mod entry point, registration, lifecycle wiring |
| `content` | Blocks, items, block entities, entities, sounds, effects |
| `world` | Dimension access, world identity, world metadata |
| `worldgen` | Dimension definitions, biomes, terrain, structures, features |
| `connection` | Two-world connection records, endpoint identity, portal linkage |
| `convergence` | Convergence types, progression, regional influence, replacement |
| `stabilization` | Sponge attunement, absorption, capacity, release |
| `research` | Samples, scans, knowledge records, experiments, probabilities |
| `ecology` | Organism roles, behavior, migration, infection and corruption |
| `technology` | Reusable dimensional components and engineered devices |
| `network` | Server-to-client synchronization and client requests |
| `client` | Rendering, screens, particles, sounds, visual feedback |
| `config` | Server and client configuration |
| `test` | GameTests and other automated checks |

Avoid circular dependencies. For example, the convergence engine should not depend on a particular portal block implementation; portals should call a connection service.

## 4. Data ownership and persistence

Use the persistence mechanism that matches the lifetime and owner of the data. Do not store every system in one giant world-data object.

### Server-wide records

**Candidate:** Minecraft/NeoForge `SavedData` attached to the server.

Potential contents:
- The registry of discovered/generated strange-world identities.
- The graph of connections between worlds.
- Persistent connection identifiers and endpoint identities.
- Global discovery records that are genuinely shared.
- Schema/version information for migrations.

The exact split between server-wide and per-level records needs a prototype. NeoForge documents `SavedData` for level/server data and requires changes to mark the data dirty so it is written.

### Per-world records

**Candidate:** `SavedData` attached to the relevant server level.

Potential contents:
- World-specific convergence support and state.
- World-level progression and history.
- World-specific discoveries and generation metadata.
- Data that should remain with that dimension rather than the entire server.

### Per-chunk regional state

**Candidate:** NeoForge chunk data attachments, or a compact region index stored in level data if that is more efficient.

Potential contents:
- Regional convergence influence identifiers and intensity/stage.
- Transformation bookkeeping needed to avoid repeating work.
- Local anomaly or environmental state where required.

Do not attach large redundant objects to every chunk. Prototype memory and save size before choosing the final representation. A regional index may be more efficient than a full attachment if many chunks share the same influence.

### Player-owned knowledge

**Candidate:** Player data attachments or another persistent player-data store.

Potential contents:
- Personal research discoveries and interpretations.
- Known qualitative or numerical probability information.
- Personal discovery progression where the design says knowledge is not automatically shared.

Physical research records remain actual inventory/world items and can be copied, traded, transported, or lost as specified by the design.

### Item data

**Candidate:** Vanilla item data components.

Potential contents:
- Sponge attunement identity.
- Current accumulated influence and capacity-related state.
- Research record identity and contents.
- Scans or other portable recorded information.

Permanent sponge attunement must be separate from releasable accumulated influence. A release must never erase attunement.

### Machines and structures

**Candidate:** Block entities for portal equipment, sponge infrastructure, research apparatus, and other machines that need inventories, state, ticking, or interaction.

Keep their persistent data compact. Shared connection and convergence truth belongs in the appropriate server/world services, not duplicated as competing copies in every block entity.

## 5. Data-driven definitions

Prefer registries, codecs, tags, and datapack resources for definitions that should be extensible.

Candidate data-driven definitions:
- Convergence types and their properties.
- World-generation profiles, biomes, features, structures, and spawn rules.
- Anomaly definitions and effects.
- Organism/ecology configuration.
- Research subjects and experiment definitions.
- Compatibility classifications and catalyst definitions, once those rules are decided.

Keep runtime state (what actually happened in this save) separate from definitions (what a type can do). This makes new content and future compatibility easier without confusing a definition with a world’s current state.

Do not encode every convergence type as a Java enum. Engineered types need persistent identities and may be created after world generation.

## 6. Major gameplay services

### Connection service

Owns the relationship between exactly two world identities, endpoint state, connection identity, locked convergence type, and directional stabilization state.

It must support:
- Multiple connections per world.
- Immediate disconnection.
- Reconfiguration where valid.
- One-way stabilization until the far-side structure is built.
- Forced connections caused by non-player phenomena.

A portal block is an interface to this service, not the connection itself.

### Convergence service

Owns progression and regional influence. It receives traversal/use events from entities, records contribution, and advances the connection's state.

Regional transformation should be incremental and server-authoritative. Avoid a continuously ticking global aura. Use bounded work queues or chunk/region processing so a large convergence cannot monopolize a server tick.

The service must distinguish:
- The connection's locked convergence identity.
- A world's supported convergence types.
- The current regional influence.
- Historical transformations that remain after disconnection.

### Sponge service

Owns permanent attunement and temporary accumulated influence as separate fields. It handles absorption, capacity, release, and compatibility checks.

The same-type/mixed-type combination system should use stable type identities and a recorded one-time resolution result. Do not reroll incompatible-effect selection during later ticks or world loads.

### Research service

Owns recorded knowledge and experiment execution. An experiment should record its inputs, known conditions, probability model/version, outcome, and resulting knowledge. A failed experiment may still create a useful research record.

The exact probability mathematics, experiment modifiers, and data schema remain open design questions. The architecture should support qualitative and numerical representations without deciding those rules prematurely.

### Ecology and transformation services

Keep foreign, influenced, infected, and corrupted as distinct concepts. Entity transformation should be represented as explicit state/progression rather than inferred from a visual effect alone. Ecological behavior should remain server-authoritative.

## 7. World generation strategy

Use vanilla data-driven world-generation resources and NeoForge's supported world-generation systems wherever possible.

Candidate foundation:
- Dimension and dimension-type resources.
- Noise settings and biome sources.
- Custom biomes, configured/placed features, structures, and spawn rules.
- NeoForge biome modifiers for data-driven biome changes.
- Datagen for repeatable generation of large JSON registries and resource sets.

A strange world can begin with a distinct generation profile and biome/ecology set. More unusual physical rules can be layered as separate runtime systems only where vanilla dimension settings do not provide the required behavior.

Do not assume that adding a new biome or changing a dimension type implements arbitrary gravity, spatial behavior, time, biology, or material rules. Those require separate capability prototypes.

## 8. Critical technical risk: runtime creation of strange dimensions

The design expects strange worlds to be discovered and persist as additional dimensions in the same save. Vanilla custom dimensions are data-driven and loaded as part of world configuration. Research has now identified **Dynamic Dimensions** (Team Galacticraft) as an existing MIT-licensed library with a NeoForge 1.21.1 implementation and an API for runtime dimension creation, loading, unloading, and deletion.

Its 1.21 branch currently declares version 0.10.0 for Minecraft 1.21.1 and a minimum NeoForge version of 21.1. Its API accepts a chunk generator and dimension type, updates clients when dimensions are registered, and supports loading existing level data. Its README explicitly says the library does not remember dynamic dimensions across server restarts: Strange Worlds must persist the world identities and recreate/load their dimensions during startup. The API also documents unique-ID/type requirements and a possible one-tick delay. Creating an existing ID with the create method overwrites prior data; loading is the operation intended to preserve it.

This is now the leading candidate for the runtime-dimension foundation, but it is **not yet approved as a dependency**. It uses internal access to Minecraft server behavior, so we must verify lifecycle, compatibility, and failure handling against our exact use case before relying on it.

Before committing to the world model, build a small isolated proof-of-concept using Dynamic Dimensions first. Compare a custom implementation only if the library fails a required test. The proof-of-concept must answer:

1. Can a new dimension be registered after server startup using supported 1.21.1 NeoForge/Minecraft APIs?
2. Can it be safely loaded, entered, exited, unloaded, and reloaded?
3. Does it persist its own chunks and data across server restarts?
4. Can many distinct instances coexist without registry collisions or unsafe lifecycle behavior?
5. Can a server create these instances in multiplayer without client/server registry desynchronization?
6. What happens when a dimension is disconnected or no player is currently there?

If the answer is no or requires brittle internal manipulation, stop and compare alternatives before choosing:
- A bounded set of predeclared dimension slots whose world identities/data are assigned at runtime.
- A custom world-instance/storage layer that still integrates with Minecraft's world and entity systems.
- Another supported architecture discovered through focused research.

Dynamic Dimensions is the preferred candidate to test first. These alternatives are fallbacks only if it cannot satisfy the requirements; they are possibilities to investigate, not approved design changes. Do not silently replace the confirmed requirement that strange worlds are additional dimensions in the same save.

## 9. Multiplayer and synchronization

- Server owns all authoritative connection, convergence, sponge, research-sharing, and world-persistence state.
- Clients request actions; the server validates compatibility, permissions, distance, costs, and current state.
- Send clients only the information needed for rendering and interaction.
- Do not trust client-supplied convergence progress, sponge capacity, research outcomes, or world identity.
- Keep personal knowledge and shared physical discoveries separate according to the design and server configuration.
- Test dedicated-server operation early; a feature that only works in an integrated single-player server is incomplete.

## 10. Performance and reliability requirements

- Process convergence transformations in bounded batches.
- Avoid scanning every loaded chunk or every entity every tick.
- Persist compact identifiers and state; derive presentation data when possible.
- Make transformation operations idempotent so retries/reloads do not duplicate effects.
- Record enough progress to resume safely after a crash.
- Treat chunk generation, dimension creation, and mass entity migration as expensive operations.
- Profile memory, save size, tick time, and startup time with multiple worlds before scaling content.
- Add data schema versions and migration tests before saves contain substantial player progress.

## 11. Testing strategy

Use NeoForge GameTests for repeatable in-game behavior tests, plus ordinary unit tests for pure logic.

Early test targets:
- Connection records always reference exactly two valid world identities.
- Portal convergence type cannot change while linked.
- Directional stabilization does not imply reverse stabilization.
- Disconnect immediately ends the portal connection but does not undo transformations.
- Traversal contribution works in both directions and for non-player entities.
- Sponge release clears accumulated influence but preserves attunement.
- Incompatible mixed effects resolve once and remain stable after reload.
- Research records survive sample loss and can be copied without granting physical materials.
- Server-side validation prevents clients from forging state.
- Strange-world data and chunk state survive save/restart/reload.

The dimension-instance proof-of-concept must have automated persistence and multiplayer tests before it is accepted.

## 12. Recommended implementation order

This order is provisional and subject to the dimension proof-of-concept:

1. Create a clean official MDK-based project and verify client, dedicated-server, datagen, and GameTest runs.
2. Prototype persistent world identity and runtime dimension lifecycle.
3. Prototype server-wide and per-world persistence.
4. Build one minimal strange world and reliable travel in both directions.
5. Add a minimal connection record and directional portal stabilization.
6. Add one convergence type and bounded regional progression.
7. Add one sponge with permanent attunement, capacity, and release.
8. Add one research loop: field sample → recorded scan → facility analysis → experiment result.
9. Expand data-driven content and add optional libraries only when justified.
10. Add broader ecology, engineered convergence mixing, corruption, and advanced systems incrementally.

## 13. Open technical questions

- What is the supported runtime dimension creation strategy, if any?
- How should a world identity map to a dimension key and persistent storage?
- What is the safe maximum number of active/known strange worlds?
- Which regional state belongs in chunk attachments versus level-level region indexes?
- How should custom physical rules be represented and synchronized?
- What is the least expensive way to apply convergence block/biome transformations?
- How should offline/unloaded worlds accumulate or defer progression?
- Which records are global, per-world, per-player, or physical items?
- What compatibility contract should be offered to datapacks and other mods?

## 14. References

- [NeoForge 1.21.1 getting started and MDK setup](https://docs.neoforged.net/docs/1.21.1/gettingstarted/)
- [NeoForge 1.21.1 Saved Data](https://docs.neoforged.net/docs/1.21.1/datastorage/saveddata/)
- [NeoForge 1.21.1 Data Attachments](https://docs.neoforged.net/docs/1.21.1/datastorage/attachments/)
- [NeoForge 1.21.1 Biome Modifiers](https://docs.neoforged.net/docs/1.21.1/worldgen/biomemodifier/)
- [NeoForge 1.21.1 Game Tests](https://docs.neoforged.net/docs/1.21.1/misc/gametest/)
- [Official NeoForge 1.21.1 ModDevGradle MDK](https://github.com/NeoForgeMDKs/MDK-1.21.1-ModDevGradle)
- [Official NeoForge 1.21.1 NeoGradle MDK](https://github.com/NeoForgeMDKs/MDK-1.21.1-NeoGradle)
- [Dynamic Dimensions source and runtime API (MIT)](https://github.com/TeamGalacticraft/DynamicDimensions)
