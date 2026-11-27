# Choosing a lineage

New players see the lineage menu a couple of seconds after joining. It can also be opened with `/class`.

- Hover over a lineage to see its homeland, ability, passive, weakness and affinity enchantments.
- Click one, then confirm. **The choice is permanent.** Only an admin can change it, with `/lineageadmin set` or `/lineageadmin reset`.

## Homelands

Every lineage has a homeland biome. When you pick a lineage you're sent there, with your lineage item and, for some lineages, a companion.

- Homelands are found once per world, near world spawn, and shared by everyone in that lineage.
- Surface homelands put you on dry land in that biome. Cave homelands (Dripstone Caves, Deep Dark) put you on solid ground in an open space, away from sculk shriekers. The Infernal Smith's homeland is in the Nether.
- If a biome can't be found within `search-radius`, that lineage uses the world spawn and the console logs a warning. `/lineageadmin relocate <lineage>` searches again.

## Respawning

If you die without a bed or respawn anchor, you respawn in your homeland. Beds and anchors still win when you have one.

## Your lineage item

Each lineage has an item (a katana, a bow, a hex wand...) that:

- stays with you when you die
- can't break
- upgrades itself as you level up
- casts your ability when you press the swap-hands key while holding it

If you lose it, open `/class` and use "Get your lineage item back".
