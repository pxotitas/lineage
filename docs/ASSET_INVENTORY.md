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
