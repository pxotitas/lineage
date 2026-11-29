# Commands and controls

## Player commands

| Command | Purpose |
|---|---|
| `/class`, `/classes` | Open the lineage picker or the active lineage profile. |
| `/lineage lang <en|ptbr|es>` | Save the preferred interface language. |
| `/class-ptbr`, `/classes-ptbr`, `/lineage-ptbr` | Set Brazilian Portuguese and open the lineage screen. |
| `/class-es`, `/classes-es`, `/lineage-es` | Set Spanish and open the lineage screen. |
| `/skills`, `/skilltree` | Open the active lineage skill tree. |
| `/skills-ptbr`, `/skilltree-ptbr` | Set Portuguese and open the skill tree. |
| `/skills-es`, `/skilltree-es` | Set Spanish and open the skill tree. |

Localized aliases change and save the player's language preference. Ordinary commands use the saved preference.

## Administrator commands

All `/lineageadmin` commands require `lineage.admin` (operators by default).

| Command | Purpose |
|---|---|
| `/lineageadmin set <player> <class>` | Change a player's primary lineage. |
| `/lineageadmin reset <player>` | Clear the active lineage and reopen the picker. |
| `/lineageadmin rebirth <player>` | Give a Rebirth Star. |
| `/lineageadmin xp <player> <amount>` | Grant lineage XP. |
| `/lineageadmin reload` | Reload class content and report the number of loaded lineages. |
| `/lineageadmin level <player> <1-60>` | Set the active lineage level and clear its current XP remainder. |
| `/lineageadmin respec <player>` | Refund skill ranks by clearing them. |
| `/lineageadmin cooldowns <player>` | Reset active-lineage ability cooldowns. |
| `/lineageadmin relocate <class>` | Forget and rediscover a lineage homeland. |

## Ability binds

The default bind is defined per ability in its JSON file. Supported bind values are `F`, `SHIFT_F`, `SHIFT_LMB`, `SHIFT_RMB`, `DOUBLE_SNEAK` and `NONE`. Players can customize binds in the profile menu. Left-click cycles a bind; right-click restores its default.

The binds/settings menu also controls empty-hand casting and cooldown HUD display. Empty-hand casting only applies to lineages/abilities that permit it. Minecraft does not send a right-click-in-air interaction when both hands are empty, so the implementation provides the documented alternate bind for that case.
