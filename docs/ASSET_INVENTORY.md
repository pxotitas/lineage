# Asset inventory — Lineage / RP Engine

Status: initial research inventory (no third-party model files imported yet).
Working branch: `feature/rp-engine-model-library`.

## Scope

The visual library covers the 32 primary Lineage classes documented in `docs/CLASSES.md`, plus six new JoJo classes requested for this project:

- Echoes — Acts 1, 2 and 3 are separate model variants.
- Crazy Diamond.
- Killer Queen — alternate forms/evolutions are separate entries where applicable.
- Purple Haze — alternate forms/evolutions are separate entries where applicable.
- Weather Report — Heavy Weather is a separate form.
- Soft & Wet — Go Beyond is a separate form.

Existing JoJo-themed Lineages remain in scope: The World, King Crimson, November Rain, Hamon, Spin, C-Moon and Made in Heaven. C-Moon and Made in Heaven must remain distinct models. The catalogue is not a request to model every JoJo character.

## Acceptance criteria for every candidate

A candidate is not considered selected until all of these have been checked:

1. Actual downloadable source file exists (prefer `.bbmodel` with embedded textures).
2. Preview has been visually inspected; model silhouette, proportions and texture quality are appropriate for Minecraft.
3. Geometry is compatible with RP Engine. Reject or convert unsupported mesh geometry; verify the model's Blockbench format rather than assuming every `.bbmodel` is interchangeable.
4. Animation data is present and usable where needed (idle, walk, attack, hurt, death; Stand barrage/punch timing where applicable).
5. License and provenance are recorded per asset. A repository's software license does not automatically clear third-party assets or underlying character IP.
6. Runtime cost is reasonable: bone count, display-entity count, texture size and number of simultaneous models are recorded.
7. Attribution and license notices are preserved in the project.

No asset is copied into this repository during this research stage.

## Class-to-asset requirements

| Lineage | Required model families / visual targets |
|---|---|
| Apiarist | Individual bees / queen bee; swarm and honey splash VFX |
| Arachno | Detailed spider; web projectile, web field and pounce trails |
| Bard | Instrument (horn); visible musical-note / sound-wave VFX |
| Beastmaster | Horse and wolf pack; stampede presentation |
| Bog Witch | Witch/toad familiar; potion vial, poison cloud and curse VFX |
| C-Moon | Full humanoid Stand; gravity inversion and gravity-field VFX |
| Deepdelver | Distinct cave/stone creature or delver prop; seismic shockwave and cave-in |
| Dinosaur | Full raptor transformation model with locomotion, attack and tail animations |
| Druid | Nature spirit / staff; flowers, roots and wild-shape presentation |
| Frostborn | Ice creature or sculptural ice prison; nova and ice-wall VFX |
| Gunslinger | Revolver, dynamite and lasso; firing/reload and explosion effects |
| Hamon | Hamon user/fighter presentation; sunlight-ripple aura and extended-punch effect |
| Herobrine | Distinct ghostly humanoid; blink afterimage, decoys and lightning |
| Iceologer | Illager mage, vex and animated ice chunk; blizzard VFX |
| Infernal Smith | Armored smith / molten guardian; anvil, forge burst and molten armor |
| Jungle Shaman | Totem, parrot and jungle-spirit elements; vines and poison fog |
| King Crimson | Full humanoid Stand; Epitaph/time-erasure afterimages and impalement animation |
| Made in Heaven | Separate full Stand model; acceleration trails and multi-dash afterimages |
| Magmaborn | Magma creature/cube; bounce, eruption and molten-shell effects |
| Mariner | Marine creature / trident; tidal wave and whirlpool VFX |
| Necromancer | Skeleton/undead thralls, bone spear and detailed scythe |
| Nomad | Desert-themed creature/props; sandstorm, mirage and dash effects |
| November Rain | Full humanoid Stand; rain-column, downpour and crushing-drop effects |
| Pale Guardian | High-quality Creaking form, separate from the vanilla mob; roots and eye-mark effect |
| Ranger | Wolf / hawk companion, bow/crossbow and bear trap |
| Samurai | Detailed katana and samurai presentation; draw, counter and petal-storm effects |
| Sculk Warden | Original sculk creature; sonic shriek, echolocation and grasp effects |
| Spin | Steel ball and horse; spinning projectile and golden-spin trail |
| Sporeling | Characterful mushroom creature; spore cloud, mycelium and mushroom-launch effects |
| Stormcaller | Storm spirit / rod; lightning lance, wind and thunderclap effects |
| Warped Seer | Enderman-like original creature; blink, stare and swap effects |
| The World | Full humanoid Stand; knife set, Road Roller and time-stop presentation |

## Initial source candidates

### A. FrenchKrab — mc-blockbench-models

- Source: https://github.com/FrenchKrab/mc-blockbench-models
- License declared by repository: CC BY 4.0 (attribution required).
- Verified files: actual `.bbmodel` files in `mobs/` and `tools/`.
- Inspected examples:
  - `mobs/tree_monster.bbmodel`: Blockbench `free` format; 28 elements, 13 groups, 3 animations, 3 textures.
  - `mobs/krab.bbmodel`: Blockbench `free` format; 41 elements, 3 groups, 3 animations, 1 texture.
- Possible use: tree monster as a visual candidate/reference for Pale Guardian/Creaking direction; tools such as katana as a possible weapon candidate. These are not yet selected: inspect rendered previews, pivots, animation names and RP Engine import before acceptance.
- License: preserve author attribution and CC BY 4.0 notice.

### B. cleannrooster — forg-cleannrooster-assets

- Source: https://github.com/cleannrooster/forg-cleannrooster-assets
- Repository README grants broad use, including commercial projects, for assets created by the author on or before 2026-04-29; attribution is optional but appreciated. The grant is explicitly limited to assets actually contained in this repository. Keep the README and license with any adopted files and verify each file is in scope.
- Verified inventory includes humanoid mobs, weapons, armor, spell icons, animation JSON and Blockbench files under `bb/`; preview images are under `bb_preview/`.
- Inspected example `bb/templarmob.geo.bbmodel`: Blockbench `bedrock` format, 24 elements, one group and one texture. This is not the same format as the generic/free Blockbench projects and needs a compatibility test/conversion before use.
- The repository documents a shared humanoid skeleton and reusable animation pool. This could be valuable for humanoid enemies or original Stand-like rigs, but the separate animation files and Bedrock format must be validated with RP Engine.
- Possible use: humanoid silhouettes/armor, spell icons, weapons and animation references. No individual model is selected yet.

### C. Blockbench Workshop catalogue

- Browse: https://blockbenchworkshop.com/browse
- Useful discovery index, not a blanket asset license. It exposes license filters and tags for animated models, creatures, animals, mobs and weapons.
- The catalogue currently shows both permissive assets and all-rights-reserved assets. Only individual listings with verified download terms may be adopted.
- Candidate leads seen during initial scan: Tyrannosaurus Rex Skeleton, Cellar Spider Giant, Redstone Golem and other creature/weapon models. Their individual licenses and source files remain unverified.

### D. JoJo datapacks as visual research leads (not approved for asset extraction)

- SVM JoJo: https://modrinth.com/datapack/svm-jojo
  - Modrinth lists MIT and describes The World, King Crimson, Killer Queen, Weather Report, Whitesnake, Star Platinum and Killer Queen variants.
  - The published project targets older Minecraft versions (1.20–1.21.1). Its resource pack and actual model implementation still need inspection.
  - MIT on the project listing is not, by itself, proof that all included character artwork/model assets can be redistributed independently; verify source/provenance and IP before adopting anything.
- JOJO — Stone Block Crusaders: https://modrinth.com/datapack/jojo-stone-block-crusaders
  - Modrinth lists MIT and describes 16 Part 3 Stands with a required resource pack, targeting 1.21.11.
  - Useful as a visual/implementation research lead only. Its individual model files, source format, animation quality and rights have not yet been inspected.

## Initial selection status

| Category | Status |
|---|---|
| Existing class catalogue | Verified against repository docs: 32 primary Lineages |
| Six new JoJo classes | Scope recorded; not yet implemented in Lineage |
| Generic animated mob models | Two real FrenchKrab `.bbmodel` files inspected structurally |
| Humanoid/weapon/FX library | cleannrooster repository inventory verified; format compatibility pending |
| JoJo Stand models | Research leads identified; no model approved for redistribution |
| Dinosaur / raptor | No suitable, rights-cleared model selected yet |
| Creaking / Pale Guardian | Tree-monster candidate found; visual and compatibility review pending |
| RP Engine integration | Not started; wait until candidate assets pass acceptance criteria |

## Next research actions

1. Inspect previews and animation tracks for the FrenchKrab tree monster, krab, reindeer, fish and tool models.
2. Inspect cleannrooster preview images and identify specific humanoid, weapon and VFX assets; test Bedrock-format import separately.
3. Find a rights-cleared animated raptor/dinosaur and high-quality spider, skeleton/undead, sculk, ice and elemental creature models.
4. Inspect the JoJo resource packs as references, while keeping redistribution approval separate from the project listing's software license.
5. Build a per-asset manifest with exact source URL, creator, license, file path, format, texture dimensions, bone count, animations and intended Lineage use.


## Individually inspected Blockbench Workshop candidates

### Cellar Spider Giant — Arachno candidate (conditional)

- Listing: https://blockbenchworkshop.com/pt-BR/model/yair/cellar-spider-giant
- Creator: @yair.
- File: Generic Blockbench `.bbmodel`, 1.5 MB.
- Structure reported by listing: 143 elements, 48 bones, one 128×128 texture.
- Animations: idle, walk, attack, hurt, death.
- License: CC BY 4.0; attribution and change notes required. Creator marks it AI-assisted and declares it original; the platform says that declaration is not independently verified.
- Visual inspection: preview shows a detailed dark spider with eight articulated legs and red eyes; fits Arachno's creature direction.
- Runtime warning: 48 bones imply a potentially high display-entity cost (approximately 49 model entities if the RP Engine's one-entity-per-bone behavior applies). Test and consider reducing static bones before adopting.
- Status: strong candidate, pending actual download/import and performance test.

### Tyrannosaurus Rex Skeleton — Dinosaur reference/candidate (not the desired final)

- Listing: https://blockbenchworkshop.com/pt-BR/model/octopuslab/tyrannosaurus-rex
- Creator: @octopuslab.
- File: animated entity `.bbmodel`, 193 KB; 40 elements, 35 bones, two 256×256 textures.
- Animations: 11, including walk, run, attack, idle and death.
- License: CC BY 4.0; attribution and change notes required. Listing says human-created and creator-declared original.
- Visual inspection: preview is a skeletal T-Rex, not a living raptor. It may work as a skeletal dinosaur/undead variant, but does not meet the requested living Dinosaur transformation.
- Runtime warning: 35 bones imply potentially ~36 display entities. Test before adopting.
- Status: viable skeletal variant/reference only; not accepted as the main Dinosaur model.

### Living Tyrannosaurus Rex — quality reference, not currently reusable

- Listing: https://blockbenchworkshop.com/model/octopuslab/tyrannosaurus-rex-1
- The living T-Rex has 40 elements, 35 bones and 9 animations, but the listing is marked **All Rights Reserved**. It is not available for use or redistribution without written permission.
- A separate paid listing by @octopusstudio advertises a similar 11-animation T-Rex under the Workshop Standard License ($10 at time of inspection). That license allows use in one commercial project and distribution of runtime files needed by that project, but does not allow redistributing the editable source project. It is not selected or purchased.
- Status: do not use unless the creator grants permission or the project owner obtains the required license. Prefer a freely redistributable living dinosaur model if one can be found.

## What this means for the first selection pass

- Arachno now has a credible animated candidate to test, but its 48-bone cost must be measured.
- Dinosaur does **not** yet have a rights-cleared living raptor/T-Rex candidate. The free skeleton model is not a substitute for the transformation fantasy.
- The FrenchKrab tree monster remains a structural candidate for Pale Guardian, but its preview and animation quality still need inspection.


## Additional inspected candidates (Blockbench Workshop)

### Better Creaking — Pale Guardian candidate

- Listing: https://blockbenchworkshop.com/model/gloriouslokib/better-creaking
- Creator: @gloriouslokib.
- File: Generic Blockbench `.bbmodel`, 73 KB; 62 elements, 6 bones, 2 textures at 16×16.
- Animations: none. It is rigged, so idle/walk/attack/death clips would need to be authored or borrowed from a compatible skeleton.
- License: CC BY 4.0; attribution and change notes required. Listing says human-created; originality is creator-declared.
- Visual inspection: a recognizable Creaking silhouette with a broad pale canopy and a narrow wooden body. More character than a vanilla blocky stand-in, but the canopy is visually dominant and should be tested at gameplay camera distance.
- Runtime: 6 bones imply a much lighter model than the 48-bone spider.
- Status: strong low-cost geometry candidate; animation work required.

### Ironshod Charger — Beastmaster / Spin horse candidate

- Listing: https://blockbenchworkshop.com/pt-BR/model/yair/ironshod-charger
- Creator: @yair.
- File: Generic Blockbench `.bbmodel`, 2.5 MB; 152 elements, 30 bones, one 128×128 texture.
- Animations: gallop, walk, front kick, rear up, idle, jump, graze, hit, death and trot proud.
- License: CC BY 4.0; attribution and change notes required. Creator marks it AI-assisted and declares it original; the platform does not independently verify that declaration.
- Visual inspection: armored war horse with barding, braided mane, saddle and rider seat bone. Good for an elite mount, but may be too ornate for the default Beastmaster horse.
- Runtime warning: 30 bones imply potentially ~31 display entities per mount.
- Status: candidate for an elite mount/visual upgrade, not yet selected as the standard horse.

### Bogstride Toad — Bog Witch / creature candidate

- Listing: https://blockbenchworkshop.com/model/yair/bogstride-toad
- Creator: @yair.
- File: Generic Blockbench `.bbmodel`, 1.9 MB; 153 elements, 24 bones, one 128×128 texture.
- Animations: hop, walk, tongue lash, rear up, idle, jump, catch fly, hit, death and croak.
- License: CC BY 4.0; attribution and change notes required. Creator marks it AI-assisted and declares it original; the platform does not independently verify that declaration.
- Visual concept: giant swamp toad with animated throat pouch and tongue. A plausible Toad Hex/familiar creature, but not automatically a fit for every Bog Witch ability.
- Runtime warning: 24 bones imply potentially ~25 display entities.
- Status: strong thematic candidate; inspect full preview and import before selecting.

### Duskfang Dire Wolf — Beastmaster / Ranger candidate

- Listing: https://blockbenchworkshop.com/model/yair/duskfang-dire-wolf
- Creator: @yair.
- File: Generic Blockbench `.bbmodel`, 2.5 MB; 165 elements, 29 bones, one 128×128 texture.
- Animations: gallop, walk, bite lunge, rear up, idle, jump, sniff track, hit, death and howl.
- License: CC BY 4.0; attribution and change notes required. Creator marks it AI-assisted and declares it original; the platform does not independently verify that declaration.
- Visual concept: charcoal-and-silver dire wolf with thick mane, scarred muzzle and amber eyes. Suitable as an elite companion or upgraded wolf pack, not necessarily the default vanilla-adjacent wolf.
- Runtime warning: 29 bones imply potentially ~30 display entities per wolf; avoid spawning a full pack of these without optimization.
- Status: strong companion candidate; performance needs attention.

### Skeleton Lord — Necromancer boss candidate, high cost

- Listing: https://blockbenchworkshop.com/pt-BR/model/anim/skeleton-lord
- Creator: @anim.
- File: Generic Blockbench `.bbmodel`, 890 KB; 286 elements, 88 bones, 5 textures at 256×256.
- Animations: 9, including idle, walk, run, spell and knockback.
- License: CC BY 4.0; attribution and change notes required. AI use is undisclosed; creator declares it original, which the platform does not independently verify.
- Visual inspection: highly detailed undead mage/king silhouette; visually strong for a Necromancer boss or named elite.
- Runtime warning: 88 bones imply potentially ~89 display entities. Do not use for ordinary summoned thralls; consider a reduced-bone variant for the boss too.
- Status: visually promising, but only for a single major boss after a performance test.

### Dinosaur candidates: current best leads

- **Razorclaw Raptor** by @yair: listed as free and animated in the Workshop Raptor category. Individual file details and animation/bone counts still need to be opened and verified. https://blockbenchworkshop.com/models/raptor
- **Warplated Rex** by @yair: Generic Blockbench `.bbmodel`, 1.4 MB; 257 elements, 32 bones, 1 texture at 256×256; idle, walk, run, attack and roar. CC BY 4.0. Strong large dinosaur/boss candidate, but deliberately armored and AI-assisted. https://blockbenchworkshop.com/model/yair/warplated-rex
- **Tricrest Horned Dino** by @yair: Generic Blockbench `.bbmodel`, 1.2 MB; 204 elements, 26 bones, 1 texture at 256×256; idle, walk, run, attack and roar. CC BY 4.0. Good dinosaur quality, but a horned quadruped rather than the raptor transformation described in Lineage. https://blockbenchworkshop.com/model/yair/tricrest-horned-dino
- **Trex / Spinosaurus / Triceratops / Pteranodon** by @mucuk: free CC BY files with 8 animations each, but listed as Minecraft Bedrock format. They need a separate RP Engine compatibility test or conversion; do not assume they load just because the extension is `.bbmodel`.
- **Tyrannosaurus Rex Skeleton** by @octopuslab remains a free CC BY skeletal option; the living T-Rex version is separately listed as All Rights Reserved.
- Status: Dinosaur now has several genuine options, but the best raptor-shaped model still needs its individual file/format/animation metadata verified. Do not substitute an armored rex or horned quadruped without deciding that its silhouette fits the class.

## Runtime cost rule

RP Engine documents that animated models create one display entity per moving bone plus one static entity. The rough planning estimate is therefore `bone count + 1` entities per instance. This is not yet a measured Lineage server benchmark. High-bone models are reserved for single bosses or rare summons; pack companions and frequently spawned minions need much lighter rigs or merged/static geometry.


## Lineage source-code audit: what currently needs a model

I inspected the current Java behavior classes, not only the class descriptions. The code audit changes the asset priorities:

- **Dinosaur:** `Scary Monsters` currently tracks a timed transformed state, changes the player's scale attribute and emits particles/sounds. It does not currently turn the player into a raptor model. A raptor disguise/model is a real missing visual, not a replacement for an existing model.
- **The World, King Crimson, C-Moon, Made in Heaven and November Rain:** their current Java abilities are implemented through player state, particles, sounds, projectiles, velocity and timed effects. The inspected classes do not spawn a visible Stand entity. The Stand models therefore need a separate summon/attachment lifecycle and attack animation integration; simply replacing particles will not satisfy the intended physical appearance.
- **Hamon and Spin:** these are techniques, not humanoid Stands. Their important assets are aura/impact VFX and a Steel Ball projectile. They should not get an unrelated full humanoid Stand model.
- **Necromancer:** Raise Dead currently spawns vanilla skeletons, zombies or wither skeletons as thralls. Model attachment should be scoped to the thralls owned by that Necromancer, never a global replacement of vanilla undead.
- **Pale Guardian:** the behavior explicitly uses the native Paper `Creaking` entity and its activation/AI. A custom Creaking appearance should be bound only to relevant Creakings, preserving the native brain and lifecycle.
- **Beastmaster:** the class creates and modifies native horse entities; companion abilities also need to be checked for their spawned wolf/horse types. A custom mount appearance must be applied only to the class-owned mount.
- **Iceologer:** the ice chunk is currently a `BlockDisplay`; the Vex companion should be checked separately before selecting a custom model.
- **Arachno:** the web snare uses a `BlockDisplay` with cobweb block data. It does not need a giant spider model for that effect; a spider model is a class/companion or mob-visual enhancement, not a direct replacement for the web.
- **Other non-Stand classes:** most abilities currently use particles, vanilla projectiles, block displays, status effects and sounds. They need curated effect/item models where the ability calls for a tangible object, not a full humanoid entity for every cast.

### Priority order implied by the code

1. Physical Stand companions for the existing JoJo Stand lineages and the six new JoJo classes.
2. Dinosaur raptor transformation (player model/disguise), then attack/tail animations.
3. Owned summoned entities: Necromancer thralls, Beastmaster companions/mounts, Iceologer Vex, and any other class-owned summons verified in source.
4. Pale Guardian Creaking appearance, keeping the native Creaking behavior.
5. Tangible ability objects and class kits: Steel Ball, knives, scythe, katana, revolver, dynamite, totems, rods, trident, bows/crossbows, potion/food items.
6. VFX packs for gravity, time stop/erase, Hamon, Spin, rain, ice, fire, lightning, sculk, spores, roots, webs, sand and sonic attacks.

The model integration must not globally replace vanilla entities or alter Lineage gameplay. Bindings should be scoped to the exact player/entity UUID and cleaned up when the ability ends, the entity dies/unloads, the player changes class, or either plugin disables.


## JoJo-specific source and variant audit

### A server-side Stand pack exists, but its assets are not reusable

- Reference: https://www.minecraftresources.info/project/stands
- The project advertises 22 animated Stands that follow players on a normal Paper server, without client mods. It lists The World, King Crimson, Killer Queen, Crazy Diamond, Weather Report, Purple Haze, Echoes Act 3, Gold Experience Requiem and other Stands.
- It uses BetterModel, not RP Engine, and requires Paper 26.3 / Java 25.
- Its listing explicitly marks the project **All Rights Reserved**. The author says the models and skins came from their own earlier Forge mod and were created by them.
- Status: excellent architecture/visual reference for the desired “Stand follows the player and appears during combat” experience, but **do not copy, extract or redistribute its models, skins or code** without separate written permission.

### JoJo project leads reviewed

- SVM JoJo (MIT listing): https://modrinth.com/datapack/svm-jojo — six listed Stands including The World, King Crimson, Killer Queen and Weather Report; targets older Minecraft versions. Treat as a reference until the resource pack's file provenance and rights are checked.
- Stone Block Crusaders (MIT listing): https://modrinth.com/datapack/jojo-stone-block-crusaders — 16 Part 3 Stands and a required resource pack, currently targeting 1.21.11. Treat as a visual reference until actual model files and rights are checked.
- JCraft: Eyes of Ender: https://github.com/JCraft-EoE/jcraft-eoe — source is public, but the repository explicitly states that its code is all rights reserved. Do not reuse its models/code without permission.
- JoJo's Bizarre Survival: https://github.com/Novarch129/JoJo-s-Bizarre-Survival — README lists many Stands and Acts, but this is a reference lead only; the actual asset licenses and redistribution permissions have not been cleared.
- ARR resources and fan packs remain reference-only. A datapack's MIT software license does not automatically establish that every included derivative JoJo model can be redistributed as a separate server resource pack.

### Variant ledger — keep separate model IDs

The following are separate inventory entries, not skins silently folded into a base model:

| Base Lineage / new class | Separate model or visual entry | Classification |
|---|---|---|
| The World | The World (base) | Base Stand |
| The World | The World Over Heaven | Alternate / non-canon game form; keep separate if included |
| King Crimson | King Crimson (base) | Base Stand |
| King Crimson | Epitaph | Forehead/secondary visual component and prediction effect; not a second full Stand body |
| November Rain | November Rain (base) | Base Stand; do not invent an evolution |
| C-Moon | C-Moon | Base form |
| Made in Heaven | Made in Heaven | Separate evolution from C-Moon, not a reskin |
| Hamon | Hamon aura / Overdrive / Zoom Punch visuals | Technique VFX, not a Stand body |
| Spin | Steel Ball / Golden Spin | Projectile and technique VFX, not a Stand body |
| Echoes | Echoes Act 1, Act 2, Act 3 | Three distinct body models |
| Crazy Diamond | Crazy Diamond | Base Stand |
| Killer Queen | Killer Queen | Base Stand |
| Killer Queen | Sheer Heart Attack | Separate autonomous sub-unit model |
| Killer Queen | Bites the Dust | Separate ability/visual entry; not automatically a second full body |
| Purple Haze | Purple Haze | Base Stand |
| Purple Haze | Purple Haze Distortion | Alternate novel form; separate model |
| Weather Report | Weather Report | Base Stand |
| Weather Report | Heavy Weather | Separate alternate form/evolution |
| Soft & Wet | Soft & Wet | Base Stand |
| Soft & Wet | Go Beyond bubbles | Separate ability projectile/effect; not automatically a second full body |

**Requiem rule:** none of the currently selected base Stand classes has a canonical Requiem body form in the source material. I will not invent “Requiem” versions for them. Gold Experience Requiem belongs to a Stand not in the approved Lineage scope, so it is not being added as a seventh new class. If a fan-made/non-canon Requiem variant is desired, it must be clearly labeled as such rather than presented as canon.

## Immediate next candidate checks

- Get the individual Razorclaw Raptor listing and verify its exact generic/GeckoLib/Bedrock format, bone count, animation names and CC BY terms. If it is not a generic Blockbench file, test conversion before selection.
- Compare Razorclaw Raptor against the free CC BY Tricrest Horned Dino and Warplated Rex; do not select solely by title.
- Inspect actual downloadable previews for Better Creaking, Cellar Spider Giant, Ironshod Charger, Bogstride Toad and Skeleton Lord in Blockbench, then test the exact files in RP Engine.
- Search for a low-bone humanoid generic Blockbench rig for original Stand silhouettes. Do not adopt any JoJo-specific ARR pack as a shortcut.
