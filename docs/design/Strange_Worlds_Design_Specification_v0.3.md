# Strange Worlds
## Dimensional Convergence — Core Concept and Gameplay Design Specification

- **Document status:** Expanded design baseline
- **Version:** 0.3
- **Last updated:** 2026-12-04
- **Target platform:** Minecraft 1.21.1 — NeoForge
- **Implementation status:** Design; implementation not yet started
- **Supersedes:** Version 0.2

---

## 1. Purpose and status of this document

This document records the currently established design for Strange Worlds. It preserves the original concept while incorporating decisions made during subsequent design discussions.

The document distinguishes:

- **Confirmed design:** Decisions explicitly established in discussion.
- **Open design:** Details that still require decisions or investigation.
- **Implementation guidance:** Architectural considerations that should support the design without prematurely fixing implementation details.

Recommendations are not automatically confirmed design. Where a recommendation has not been accepted, it remains identified as open.

## 2. Vision

Create a substantial new Minecraft experience built around exploration, discovery, experimentation, dimensional interaction, technological development, and emergent gameplay.

Minecraft remains the foundation, but the experience extends well beyond conventional Vanilla gameplay.

The familiar Minecraft worlds remain recognizable. Beyond them exist strange worlds governed by fundamentally different rules. These worlds are beautiful, dangerous, unfamiliar, and sometimes profoundly alien.

Players discover these worlds, establish connections, investigate their properties, develop new technologies, and influence how different realities interact.

The central gameplay system is dimensional convergence.

Convergence allows different worlds to influence and transform one another. These transformations can produce extraordinary opportunities, dangerous consequences, or entirely new environments.

Players must learn how convergence works if they want to preserve their worlds and benefit from dimensional interaction.

The player is not locked into a class or profession. Exploration, construction, research, engineering, combat, survival, and cooperation are different ways to participate in the same interconnected world.

## 3. Design principles

### 3.1 Strange, not arbitrary

Things should retain recognizable characteristics when those characteristics serve familiar functions.

A tree should still read as a tree. A creature should communicate that it is a living organism. A machine should visually communicate its purpose.

However, familiar forms do not guarantee familiar behavior.

Other dimensions can challenge the underlying assumptions behind familiar objects, organisms, and environments.

### 3.2 Different realities have different rules

Dimensions should not simply be alternate Minecraft biomes.

They can have fundamentally different rules governing:

- Biology and ecosystems.
- Gravity and physical behavior.
- Space and spatial relationships.
- Time and environmental processes.
- Materials and their properties.
- Energy, light, sound, and other natural phenomena.

These rules should be internally consistent and discoverable through observation and experimentation.

When different rules overlap, their interaction can produce phenomena that exist naturally in neither original dimension.

### 3.3 Discovery before explanation

Players should encounter phenomena before necessarily understanding them.

Investigation, experimentation, progression, and direct interaction all contribute to discovery.

Understanding something does not automatically make it safe or controllable.

### 3.4 Emergent gameplay

Systems should interact rather than exist as isolated feature lists.

Organisms, materials, technology, environmental conditions, dimensional rules, and player actions should produce consequences that players can discover and exploit.

### 3.5 Permanent consequences

Fundamental transformations cannot simply be reversed.

Players should have meaningful opportunities to understand and manage risks before making consequential decisions.

Replacement by another convergence is not restoration: the new influence replaces the old one, including its benefits and drawbacks.

## 4. Atmosphere

Four experiences coexist throughout the mod:

- **Wonder:** Beautiful, mysterious, unfamiliar environments worth exploring.
- **Cosmic horror:** Incomprehensible phenomena, unsettling discoveries, and dangerous encounters.
- **Science and experimentation:** Investigation, research, engineering, and understanding unfamiliar systems.
- **Adventure and survival:** Exploration, preparation, resource gathering, encounters, and overcoming environmental challenges.

These are not separate game modes. They should naturally transition into one another.

A discovery can lead to danger. Danger can motivate research. Research can enable engineering. Engineering can create entirely new adventures.

## 5. World structure

### 5.1 Familiar Minecraft worlds

The established Minecraft dimensions remain recognizable:

- Overworld
- Nether
- End

Strange phenomena can appear in these worlds through localized dimensional interaction. Incursions into familiar Minecraft dimensions are tied to full convergence of attached strange worlds, rather than unrelated random events.

The familiar worlds should remain worthwhile places to inhabit and explore.

### 5.2 Strange worlds

Strange worlds are additional dimensions within the same Minecraft save. They are procedurally generated and persist when unvisited, subject to performance and gameplay requirements.

Each strange world can have its own:

- Environmental rules.
- Terrain and geography.
- Organisms and ecosystems.
- Resources and materials.
- Environmental hazards.
- Anomalies.
- Dimensional characteristics.

Their inhabitants are not automatically hostile. Organisms can be hostile, neutral, useful, symbiotic, or otherwise ecologically significant.

Players can travel directly between strange worlds without having to return to the Overworld.

### 5.3 Dimensional interaction

When dimensions overlap, their rules can interact.

The resulting phenomena do not necessarily exist naturally in either original dimension.

Interactions can produce:

- New organisms and ecosystems.
- Unusual materials.
- Environmental transformations.
- Conflicting physical properties.
- New opportunities and hazards.

These interactions are governed by discoverable rules rather than arbitrary random effects.

### 5.4 Weak zones and natural convergence

Weak zones are naturally occurring locations where dimensions are close enough to interact.

Players can discover and investigate these locations without automatically initiating major convergence.

Convergence can exist without a portal. At designated locations, it can provide a natural means of passage between connected worlds. These crossing locations are determined in relation to the connection and terrain, are discoverable in the environment, and may allow some player influence over their placement or use.

The exact location-generation and player-influence rules remain open.

## 6. Dimensional connections, portals, and directional stabilization

### 6.1 Connections are relationships between worlds

Each dimensional connection links exactly two worlds. A world can have multiple connections to different worlds.

Each connection has its own convergence relationship and type.

A convergence is not identical to a portal. A convergence can exist without a portal, and passage through a convergence can occur at designated natural crossing locations.

### 6.2 Portal structures

Portals and portal structures stabilize travel from a particular direction; they are not the underlying existence of the connection itself.

Portal ruins can be discovered in worlds and must be completed by players. Completing a ruin makes it activatable, but does not activate it automatically. Players choose when to activate it so they can prepare first.

Upon activation, the connection is immediately usable from that stabilized direction. Players do not need to visit the destination first or construct the far-side structure before making the initial journey: natural convergence passage can provide that initial crossing.

A corresponding structure built around the designated crossing location on the other side can stabilize travel in the reverse direction. Directional stabilization is independent: stabilizing one direction does not automatically stabilize the other.

Portal ruins are expected to occur in strange worlds, although the exact distribution and exceptions remain open.

### 6.3 Portal and convergence type compatibility

A portal connection is associated with a convergence type.

Both endpoint worlds must support the same convergence type for that connection. While a portal is linked, its convergence type cannot be changed.

If a world loses the relevant convergence type, it cannot be linked using that type. Players must find another suitable world that supports it to establish that type of connection again.

The portal's identity and locked type are distinct from the regional influence currently affecting a location. Another convergence can overwrite regional influence without changing the original portal's locked identity.

### 6.4 Reconfiguration and disconnection

A portal can be reused or connected to a different destination as long as the relevant convergence still exists and is available.

Disconnecting a portal ends that portal connection immediately. There is no shutdown timer or delayed disconnection. The associated convergence pauses; transformations already made remain.

Re-linking resumes the convergence relationship. Dismantling or disconnecting does not restore the region to its earlier state.

The exact physical procedure for disconnecting and reconfiguring a portal remains open.

### 6.5 Forced portals and incursions

Portals can also be forced open by phenomena or entities other than players. These incursions are part of the larger dimensional narrative, particularly within strange worlds.

Incursions into familiar Minecraft dimensions depend on attached strange worlds reaching full convergence.

## 7. Convergence

### 7.1 Definition and behavior

Convergence is the process through which two connected worlds influence and transform one another.

Convergence can exist without a portal. A portal stabilizes travel from a particular direction; it is not a prerequisite for the convergence itself.

Convergence progresses through linkage and use rather than merely because a portal is sitting linked in the background. Any entity that uses the connection can contribute, not only players. Traversing the convergence in either direction contributes to its progression.

Convergence spreads radially from its connection origin and can transform existing environments through block replacement and biome mechanics. It is a geographical phenomenon and a means of passage, not merely an environmental influence field.

By default, convergence does not rely on a passive, continuously spreading background aura. Short-term environmental effects may be explored separately.

### 7.2 Convergence types

A convergence type identifies the nature of the dimensional influence involved in a connection.

Convergence types matter for:

- Portal compatibility.
- Identifying compatible worlds.
- Determining dimensional influence.
- Discovering and engineering new convergence types.
- Determining which attuned components can interact with a convergence.

A world that has lost a particular convergence type can no longer be linked using that type. A player seeking to establish that type of connection again must discover another suitable world supporting it.

### 7.3 Convergence spread and replacement

Convergence spreads through connected worlds. Its influence can transform existing environments rather than simply creating separate new terrain.

Different convergences can overlap and overwrite one another.

One convergence can replace another convergence's regional influence. This is replacement, not cleansing or restoration. The replacement removes the previous convergence's benefits as well as its negative effects.

Players can deliberately use one convergence to eliminate another:

1. A world develops a convergence that provides valuable benefits but also creates dangerous conditions.
2. The player discovers another suitable world supporting the desired replacement convergence type.
3. The player disconnects the original portal, pausing its convergence.
4. The player establishes the replacement connection.
5. The new convergence spreads and can overwrite the previous regional influence.
6. The original convergence's benefits disappear along with its negative effects.

Once a convergence has been completely overwritten, the player must discover another suitable world of the original convergence type to establish that type of connection again.

### 7.4 Full convergence

Full convergence has consequences beyond the two directly connected worlds.

When an attached strange world reaches full convergence, it can begin forcing dimensional connections into familiar Minecraft dimensions.

This provides a progression from localized dimensional interaction to broader incursions.

### 7.5 Convergence stages and rates

The exact measurable stages, progression rates, spatial rules, and thresholds for full convergence remain open.

The established principle is that use and activity contribute to progression; a linked portal alone does not cause unrestricted passive progression.

## 8. Dimensional sponges and stabilization

### 8.1 Purpose

Stabilization regulates the uncontrolled consequences of dimensional interaction. It is not isolation: stable connections still permit intentional travel and limited dimensional influence.

A dimensional sponge absorbs dimensional influence and provides a finite period of controlled operation.

### 8.2 Independent sponges

Each convergence has its own independent sponge. Separate convergences do not share an absorption pool or capacity.

Not all convergence types are the same, and an attuned sponge is not compatible with every convergence type.

### 8.3 Universal empty state and permanent attunement

An unused, unattuned sponge is universal: it can absorb any convergence type.

When a sponge absorbs a convergence, it becomes permanently attuned to that convergence type. Its identity is retained thereafter.

A sponge never truly returns to its original universal state. Releasing accumulated influence does not erase its attunement or make it an unattuned sponge again.

Players can investigate a convergence to discover compatible sponge properties and can use experimentation to reveal unknown compatibilities. Compatibility should not be entirely hidden until a player risks testing a component.

### 8.4 Finite capacity and release

A sponge has finite capacity for accumulated dimensional influence.

When its accumulated influence reaches capacity, it undergoes a release/incursion. The release expels the accumulated influence and restores the sponge's usable absorption capacity, but does not remove its permanent attunement.

This is a recurring pressure cycle, not permanent failure.

Players should have time to build defenses during controlled operation. They can also deliberately trigger a release before the sponge reaches capacity, trading away the remaining controlled-operation time in exchange for choosing when the release occurs and preparing for it.

### 8.5 Capacity and release severity

Sponge capacity creates a meaningful trade-off:

- Larger-capacity sponges allow longer periods of controlled operation but produce stronger releases.
- Smaller-capacity sponges have shorter cycles but weaker releases.

The exact capacity values, absorption rates, release scaling, and event composition remain open.

### 8.6 Sponge compatibility and advanced systems

An attuned sponge retains the convergence identity it absorbed and can be used as a component in more advanced dimensional systems.

Advanced systems can combine:

- Multiple sponges attuned to the same convergence type.
- Sponges attuned to different convergence types.

Same-type combinations can scale or amplify existing effects. Mixed-type combinations can interact to produce new effects.

Attuned sponges are required for any player-chosen convergence, not merely for reproducing a type the player has already encountered or is currently connected to. Attuned sponges are also required to mix convergences.

## 9. Convergence mixing and experimental engineering

### 9.1 Purpose

Players can deliberately engineer convergences rather than relying only on naturally occurring examples.

Attuned sponges provide the dimensional components needed to initiate any player-chosen convergence and to mix multiple convergence types.

### 9.2 Resulting convergence identity

Mixing convergence types produces a new convergence type. The result is not merely a temporary stack of the original types.

The resulting type has its own persistent identity and can itself be used in later dimensional engineering and further combinations.

### 9.3 Effect resolution

When convergence types are mixed:

- **Compatible effects:** The resulting effect is based on the average of the compatible contributing effects.
- **Incompatible effects:** One of the incompatible effects is selected at random.
- **Permanent resolution:** Random selection occurs once when the new convergence is created. The selected effect does not continue changing randomly over time.

The resulting convergence is therefore stable in identity, even when its creation involved random resolution.

### 9.4 Same-type and mixed-type combinations

Multiple attuned sponges of the same type can be combined to scale or amplify effects.

Multiple attuned sponges of different types can be combined to produce interactions and potentially new effects.

The system should support combinations of more than two convergence types. The exact limits, costs, and complexity rules remain open.

### 9.5 Research and experimental process

The experimental structure is inspired by the general approach of Once Human's Deviation Fusion system, but Strange Worlds uses its own dimensional rules.

The intended process is:

1. Select the attuned dimensional components.
2. Add optional materials or catalysts that may influence the experiment.
3. Investigate likely interactions and predicted outcomes.
4. Perform the combination.
5. Discover, record, and study the resulting convergence type.

Attuned sponges are reusable components; they are not consumed as one-use parent items. Optional experimental materials may be consumed, but their exact roles and influence are not yet specified.

Players should be able to investigate likely outcomes before committing resources. Field experimentation can still reveal unknown compatibilities and interactions.

The exact research equipment, records, prediction interface, catalyst behavior, and probability model remain open.

## 10. Research, knowledge, and experimentation

### 10.1 Research uses fieldwork and dedicated facilities

Research has two complementary parts:

- **Fieldwork:** Discover phenomena, observe behavior, gather samples, record measurements, and test interactions in the environments where they occur.
- **Facilities:** Analyze discoveries, reproduce experiments, investigate compatibility, predict outcomes, and develop practical applications.

Neither replaces the other. Fieldwork supplies discoveries and context; facilities support controlled investigation and repeatable work.

### 10.2 Physical samples and recorded knowledge

Research can require both physical samples and recorded knowledge.

Physical samples are needed when an experiment or analysis requires the actual material, organism, device, or phenomenon. Recorded knowledge preserves observations, measurements, scans, and conclusions for later study.

Losing, consuming, or destroying a sample does not erase what was learned and recorded from it. A record can support later research even when the original sample is no longer available, although it does not automatically replace physical requirements for experiments that need the real thing.

### 10.3 Failed experiments still provide information

A failed experiment can teach the player something useful. Failure is not a universal penalty state.

Consequences depend on the experiment and its conditions. An attempt may consume materials, damage equipment, release an uncontrolled effect, or simply disprove a hypothesis. Dangerous experiments can have consequences beyond the facility, including uncontrolled dimensional effects.

The outcome should provide information that helps the player revise a hypothesis, improve preparation, or choose a different approach.

### 10.4 Predictable randomness

Experiments use identifiable possible outcomes and probabilities. Preparation and understanding can improve the likelihood of desired outcomes, but cannot guarantee them.

Research, equipment, catalysts, materials, and experimental conditions can influence the odds. No possible outcome probability can ever reach 100%.

Repeating an experiment under the same understood probability model can produce different results. The probability model remains consistent; individual outcomes can vary.

### 10.5 Learning the probabilities

Players can access probabilities at different levels of precision as their understanding improves.

- Early research can provide qualitative estimates such as likely, possible, and unlikely.
- Advanced research can provide increasingly precise numerical probabilities.
- Investigation and experimentation can refine what the player knows about the outcome space and its odds.

The game should not artificially conceal information that can be extracted from the mod's underlying data. In-game research should make that information discoverable, understandable, and useful rather than treating it as forbidden knowledge.

The exact mathematical models, modifiers, and interfaces remain implementation and balance questions.

### 10.6 Two routes to technological advancement

Technological advancement supports both understanding-first and experimentation-first approaches.

- **Understanding first:** Investigate a phenomenon, establish how it works, and deliberately develop a technology. This supports informed engineering and more controlled results.
- **Experimentation first:** Players can attempt to construct or use something before fully understanding it. It may work, produce an unexpected result, or reveal a new direction for research.

Practical mastery can precede theoretical understanding, and theoretical understanding can precede practical mastery. Neither route is mandatory.

### 10.7 Reverse-engineering discovered technology

Players can reverse-engineer dimensional technology they discover, regardless of whether it originated with themselves, another player, or an unknown civilization.

Three different achievements must remain distinct:

- **Understanding:** Learning how a device or system works does not automatically provide its materials or construction method.
- **Replication:** Reproducing it requires obtaining the necessary components, materials, and capabilities.
- **Adaptation:** Modifying an understood design for a different purpose or new conditions.

Reverse-engineering should not permanently depend on keeping the original device.

### 10.8 Physical examination, scans, and research records

Reverse-engineering can begin with physical examination and continue through scans, measurements, and recorded observations.

Physical study helps identify properties, components, construction, and behavior. Scans and records preserve what was learned so that players can analyze it later, collaborate, and develop designs without always possessing the original object.

Research information exists in both physical and system forms:

- Physical storage, such as notebooks, data drives, and archives, can be carried, traded, transported, copied, or lost.
- Research systems organize, analyze, combine, and apply recorded information. These systems may be personal or shared according to the relevant world or server configuration.

Ordinary research records can be copied freely. Some discoveries may be difficult to reproduce accurately and may require specialized equipment, rare source material, or further investigation. Copying information preserves knowledge; it does not automatically grant the physical means or practical capability to reproduce a discovery.

### 10.9 Multiplayer research

Physical discoveries are shared by default, but personal discoveries and research knowledge are not automatically shared. Server configuration can change these defaults.

Research records can be transported, traded, copied, and used collaboratively. Players may also choose to withhold information. Sharing a record does not automatically transfer samples, equipment, materials, or the practical ability to reproduce the result.

## 11. Corruption, infection, and transformation

### 10.1 Definition

Corruption is a fundamental transformation of something's nature. It is not simply exposure to a foreign environment.

A foreign organism is not automatically corrupted merely because it originates elsewhere.

### 10.2 Distinctions

- **Foreign:** Originates in another world.
- **Influenced:** Experiences effects from another world's properties without fundamental transformation.
- **Infected:** Undergoes a progression that retains recognizable traits of its original form, with different entity forms possible at different stages.
- **Corrupted:** Has undergone a fundamental transformation. It may no longer retain recognizable traits of its original form.

Infection and corruption are related to environmental influence and contact. The exact relationship and progression rules remain open.

### 10.3 Stages

Entities can pass through stages, with different mob forms at different stages. An infection chain may preserve recognizable aspects of the original entity while progressively changing its form and behavior. Corruption can ultimately produce an entirely different entity.

### 10.4 Hostility

Corrupted things are hostile to uncorrupted things, and uncorrupted things are hostile to corrupted things.

This hostility represents incompatibility between different states of existence, rather than necessarily representing deliberate malice.

Corruption does not automatically mean something becomes ugly, less intelligent, more aggressive, or less functional. It can be beautiful, thriving, and still incompatible.

### 10.5 Permanence

Fundamental transformations are permanent.

Players cannot simply cleanse corruption and restore the original state. They can potentially prevent further spread, contain consequences, adapt to transformed environments, or allow another convergence to overwrite the affected region.

## 12. Organisms and ecosystems

Creatures should have meaningful ecological roles.

Possible relationships include:

- Predation and territorial behavior.
- Symbiosis.
- Resource production.
- Environmental modification.
- Gathering and cultivation.
- Hostility and competition.
- Adaptation to unusual conditions.
- Migration through portals and convergence passages.

Not every useful creature should be domesticated or controlled.

Organisms should respond to their environments and to other organisms. Dimensional interaction can create new ecological relationships and potentially new species.

Imported species may become invasive or behave differently in another dimension. Organisms can adapt to another dimension or its influence. Usefulness does not automatically imply domestication or control.

## 13. Player agency and progression

Players are not restricted to a predetermined class or profession.

They can pursue exploration, engineering, combat, research, construction, survival, or combinations of these.

Players can:

- Discover dimensional weak zones and natural convergence.
- Investigate anomalies.
- Discover and explore strange worlds.
- Complete and activate portal ruins.
- Study organisms, materials, and convergence behavior.
- Obtain and attune universal sponges.
- Develop technology from discoveries.
- Engineer player-chosen convergences using attuned sponges.
- Mix convergence types and discover new dimensional properties.
- Influence dimensional interactions.
- Stabilize connections and manage sponge releases.
- Deliberately replace unwanted convergences.

Players begin with limited understanding and develop their capabilities through discovery and experimentation, not solely through menu unlocks.

Physical discoveries are shared by default in multiplayer; personal discoveries and research knowledge are not automatically shared. Ordinary research records can be copied freely, and records can be transported or traded, but sharing information does not automatically transfer samples, equipment, materials, or practical capability. Configuration options should allow servers to change the default sharing behavior.

Portal ownership and world management are shared by default, with configuration options to change this behavior.

Progression combines discovery and crafting. Neither is the exclusive progression path.

## 14. Technology and combat

Technology should develop through a combination of familiar Minecraft systems and discoveries from strange worlds.

Potential technological foundations include:

- Mechanical engineering.
- Magical and anomalous processes.
- Biological and symbiotic technologies.
- Unusual materials.
- Environmental manipulation.
- Dimensional engineering.

Dimensional sponges can progress from basic stabilization components into reusable components for more advanced systems. Same-type and mixed-type sponge combinations provide paths to scaling existing effects and engineering new ones.

Combat should remain compatible with Minecraft's visual and mechanical identity.

Modern firearms are not a design requirement. Minecraft-native weapons, equipment, mechanical devices, anomalous abilities, and biological technologies are preferred directions to explore.

## 15. Multiplayer and world persistence

Single-player and multiplayer are both first-class experiences.

Worlds should retain their histories and convergence states, including persistent transformations, discovered convergence types, portal relationships, sponge attunements, and engineered convergence types.

Multiple players can participate in discovering, establishing, engineering, stabilizing, and replacing dimensional connections.

The server must remain authoritative over shared world state and convergence progression.

## 16. Initial development direction

The initial implementation should establish the foundational systems rather than attempt to deliver the entire content vision immediately.

Proposed development milestones:

1. Mod initialization and persistent world data.
2. Procedural strange-world generation.
3. Weak-zone and natural-convergence discovery.
4. Dimensional connection and designated crossing locations.
5. Portal ruins and directional travel stabilization.
6. Convergence type definitions and world compatibility.
7. Persistent convergence progression and regional transformation.
8. Dimensional sponge attunement, capacity, absorption, and release.
9. Field research, research facilities, physical samples, and persistent research records.
10. Experimental convergence mixing, probability investigation, and outcome recording.
11. Initial organisms and ecological interactions.
12. Full-convergence consequences and forced incursions.
13. Advanced dimensional engineering and reverse-engineered technologies.

The architecture should allow additional dimensions, convergence types, organisms, anomalies, sponge behaviors, and technologies without requiring fundamental rewrites.

## 17. Open design questions

These questions remain unresolved. They should not be treated as settled merely because the document describes the surrounding system.

### Convergence mechanics

- What determines convergence progression speed?
- How much does each traversal contribute?
- What are the measurable stages of convergence?
- What exact rules govern radial spread?
- How is full convergence determined?
- How do designated natural crossing locations get selected, and how much can players influence them?

### Convergence types and world compatibility

- How many convergence types exist initially?
- How are types discovered, identified, and recorded?
- How does a world support or lose a convergence type?
- What properties define compatibility between a convergence type and a world?
- How are new engineered convergence types registered and represented?

### Sponge mechanics

- What materials and processes create an unattuned universal sponge?
- How is a sponge first attuned through absorption?
- What determines absorption rate and capacity?
- How are capacity and release severity scaled?
- What exactly happens during a release, beyond expelling accumulated influence?
- Can sponge capacity be modified after attunement?
- What physical forms and infrastructure are needed to use sponges in advanced systems?

### Research and mixing

- What equipment and facility tiers support research, analysis, and prediction?
- Which research tasks require physical samples, and which can use recorded data alone?
- How are scans, measurements, notebooks, drives, and research archives represented?
- How are records organized, copied, traded, and incorporated into personal or shared research systems?
- Which discoveries require specialized equipment or rare source material to reproduce accurately?
- How are qualitative probability estimates refined into numerical probabilities?
- What probability model and modifiers govern experiments while ensuring no outcome reaches 100%?
- How do facilities, catalysts, materials, and experimental conditions alter probabilities?
- How are failed experiments' informational outcomes and possible consequences represented?
- How do players distinguish understanding, replication, and adaptation when reverse-engineering technology?
- Which technologies can be reverse-engineered from scans and records without retaining the original device?
- Which information can players know before performing a combination?
- What are the exact rules for deciding which effects are compatible?
- How is an average calculated when effects have different scales, units, or qualitative properties?
- How are incompatible effects identified and randomly resolved?
- What optional catalysts or materials can influence an experiment, and how?
- What limits, costs, or risks apply to large combinations?
- How are experimental results recorded, shared, and reproduced?

### Corruption and infection

- What are the exact infection stages and triggers?
- How do contact and environmental influence interact?
- When does infection become corruption?
- Which transformations affect behavior, ecology, and regional rules?

### Procedural generation

- How are different physical rules represented?
- How are dimensions given distinct ecosystems?
- How do we generate coherent worlds with fundamentally different properties?
- How do natural crossing locations fit generated terrain?

### Forced incursions

- What causes entities or phenomena to force portals open?
- Can players prevent or close forced connections?
- What happens when incursions reach the familiar dimensions?
- How do sponge releases relate to other forms of incursion?

### World preservation

- How do players understand the consequences of convergence?
- How much warning do they receive before permanent transformations or releases?
- What happens to existing structures, terrain, and inhabitants?
- How do players preserve useful results and prepare for unwanted consequences?

## 18. Guiding principle

The mod should make the world feel like a place that exists independently of the player, with its own ecosystems, processes, and consequences.

Players should be able to discover things that were never intended as obvious objectives, combine systems in unexpected ways, and create outcomes that even they did not initially anticipate.

The goal is not simply to add more content to Minecraft. It is to create a new interconnected experience built on discovery, experimentation, dimensional ecology, and consequential world development.

---

## Change log

### Version 0.3 — 2026-12-04

- Added the research model covering fieldwork and dedicated facilities.
- Established the complementary roles of physical samples and persistent recorded knowledge.
- Established that failed experiments can provide useful information, with contextual rather than universal failure consequences.
- Defined predictable randomness: identifiable outcomes and probabilities, preparation that improves odds without guarantees, and no outcome reaching 100%.
- Added qualitative-to-numerical probability discovery and clarified that underlying data should not be artificially concealed.
- Established understanding-first and experimentation-first routes to technological advancement.
- Added reverse-engineering distinctions between understanding, replication, and adaptation.
- Established physical examination, scans, and records as sources of reverse-engineering knowledge.
- Added physical and system-based research storage, free copying of ordinary records, and additional reproduction requirements for some discoveries.
- Clarified multiplayer research sharing and the distinction between shared information and transferred practical capability.

### Version 0.2 — 2026-12-04

- Clarified that convergence can exist without portals.
- Reframed portals as directional travel-stabilization structures.
- Added natural convergence passage and designated crossing locations.
- Added independent dimensional sponges for each convergence.
- Established universal unattuned sponges and permanent convergence attunement after absorption.
- Clarified that sponge releases restore usable capacity but never erase attunement.
- Added finite sponge capacity, release/incursion cycles, deliberate early release, and capacity-versus-severity trade-offs.
- Added sponge use as reusable components in advanced dimensional systems.
- Added same-type and mixed-type sponge combinations.
- Established attuned sponge requirements for all player-chosen convergences and mixed convergences.
- Established convergence mixing: compatible effects average; incompatible effects are randomly selected once at creation; the result is a new persistent convergence type.
- Added research, prediction, experimentation, and optional catalyst concepts inspired by the experimental structure of Once Human's Deviation Fusion, without copying its one-use parent restriction.
- Expanded infection and corruption distinctions and documented staged entity transformations.
- Updated progression, multiplayer persistence, development direction, and unresolved questions.