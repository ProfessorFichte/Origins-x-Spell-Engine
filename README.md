<div align="center" style="text-align:center">
<img src="https://github.com/ProfessorFichte/Origins-x-Spell-Engine/blob/1.21.1/.media/images/origins_spell_engine_banner.png?raw=true" alt="Origins x Spell Engine">
<h1>Hand out Spell Engine spells through Origins!</h1>
<a href="https://www.curseforge.com/minecraft/mc-mods/origins-x-spell-engine"><img src="https://img.shields.io/badge/curseforge-black?style=for-the-badge&amp;logo=curseforge&amp;labelColor=black&amp;color=grey" alt="CurseForge"></a> <a href="https://modrinth.com/mod/origins-x-spell-engine"><img src="https://img.shields.io/badge/modrinth-black?style=for-the-badge&amp;logo=modrinth&amp;labelColor=black&amp;color=grey" alt="Modrinth"></a> <a href="https://discord.com/invite/AShKd5XrTu"><img src="https://img.shields.io/discord/1209063880790376468?style=for-the-badge&amp;logo=discord&amp;label=discord&amp;labelColor=black&amp;color=grey" alt="Discord"></a> <a href="https://ko-fi.com/fichteee"><img src="https://img.shields.io/badge/donations-black?style=for-the-badge&amp;logo=kofi&amp;labelColor=black&amp;color=grey" alt="Ko-fi"></a> <a href="https://github.com/ProfessorFichte/Origins-x-Spell-Engine"><img src="https://img.shields.io/badge/github-black?style=for-the-badge&amp;logo=github&amp;labelColor=black&amp;color=grey" alt="GitHub"></a>
</div>

---

## 📂 Installation

### Required Mods

This file is for Spell Engine 0.15.x (legacy 1.20.1).

<table>
<thead><tr><th>Mod</th><th>Download</th></tr></thead>
<tbody>
<tr><td><b>Fabric API</b></td><td><a href="https://www.curseforge.com/minecraft/mc-mods/fabric-api"><img src="https://img.shields.io/badge/-CurseForge-F16436?style=flat-square&logo=curseforge&logoColor=white" alt="CurseForge"></a> <a href="https://modrinth.com/mod/fabric-api"><img src="https://img.shields.io/badge/-Modrinth-00AF5C?style=flat-square&logo=modrinth&logoColor=white" alt="Modrinth"></a></td></tr>
<tr><td><b>Origins</b> </td><td><a href="https://www.curseforge.com/minecraft/mc-mods/origins"><img src="https://img.shields.io/badge/-CurseForge-F16436?style=flat-square&logo=curseforge&logoColor=white" alt="CurseForge"></a> <a href="https://modrinth.com/mod/origins"><img src="https://img.shields.io/badge/-Modrinth-00AF5C?style=flat-square&logo=modrinth&logoColor=white" alt="Modrinth"></a></td></tr>
<tr><td><b>Spell Engine</b> </td><td><a href="https://www.curseforge.com/minecraft/mc-mods/spell-engine"><img src="https://img.shields.io/badge/-CurseForge-F16436?style=flat-square&logo=curseforge&logoColor=white" alt="CurseForge"></a> <a href="https://modrinth.com/mod/spell-engine"><img src="https://img.shields.io/badge/-Modrinth-00AF5C?style=flat-square&logo=modrinth&logoColor=white" alt="Modrinth"></a></td></tr>
<tr><td><b>Spell Power</b></td><td><a href="https://www.curseforge.com/minecraft/mc-mods/spell-power"><img src="https://img.shields.io/badge/-CurseForge-F16436?style=flat-square&logo=curseforge&logoColor=white" alt="CurseForge"></a> <a href="https://modrinth.com/mod/spell-power"><img src="https://img.shields.io/badge/-Modrinth-00AF5C?style=flat-square&logo=modrinth&logoColor=white" alt="Modrinth"></a></td></tr>
</tbody></table>

### Highly Recommended

<details>
<summary><b>Show recommended &amp; compatible mods</b></summary>

<table>
<thead><tr><th>Mod</th><th>Compatibility Info</th><th>Download</th></tr></thead>
<tbody>
</tbody></table>

</details>

---

## 🕹️ Features

Origins x Spell Engine is an add-on for datapack and modpack makers. It adds two [Origins](https://modrinth.com/mod/origins) power types that grant [Spell Engine](https://modrinth.com/mod/spell-engine) spells via Origins.

* Granted spells appear when the power is gained and disappear when it is lost (origin change, class change, etc.)
* Granted spells need a matching casting item in the main hand: a bow or crossbow for archery spells, a staff, wand or melee weapon for all others
* The origin screen shows the granted spells as icon badges with the Spell Engine tooltip
* An origin can use the icon of any spell as its own icon

<div align="center" style="text-align:center">
<img src="https://github.com/ProfessorFichte/Origins-x-Spell-Engine/blob/1.21.1/.media/images/spell_providing_origin.png?raw=true" alt="Origin screen with spell icon badges">
</div>

### Power Types


* `origins_se:spell_access` grants one spell:

```json
{ "type": "origins_se:spell_access", "provide_spell": { "spell_id": "wizards:fire_breath" } }
```

* `origins_se:spell_pool_access` grants every spell of a spell pool:

```json
{ "type": "origins_se:spell_pool_access", "provide_spell_pool": { "spell_pool": "wizards:fire" } }
```

Both accept a normal `condition`. A missing or empty spell pool grants nothing and logs a warning.


### Spell Icons

An origin can show the icon of a spell instead of an item. Add `origins_se:spell_icon` to the tag of the icon:

```json
"icon": {
  "item": "wizards:staff_fire",
  "tag": "{\"origins_se:spell_icon\":\"wizards:fire_meteor\"}"
}
```

The item is the fallback. It shows up when the spell has no icon texture.


### Example Datapack

If you need guidance, for creating your own origin with a spell, here is an example datapack: <a href="https://github.com/ProfessorFichte/Origins-x-Spell-Engine/tree/legacy/1.20.1/src/main/resources/resourcepacks/fire_wizard_example">Fire Wizard Example</a>

The pack is built into the mod and disabled by default. Turn it on when you create the world under "Data Packs" ("Fire Wizard Example"), or with `/datapack enable "origins_se:fire_wizard_example"`. It needs Wizards and Runes.

The second built-in pack is "Origins x Spell Engine Test Origins" (`origins_se:test_origins`). It is disabled by default. Turn it on when you create the world under "Data Packs", or with `/datapack enable "origins_se:test_origins"`. It adds four test origins to the normal origin layer: "Test: Single Spell" grants Frost Nova, "Test: Spell Pool" grants all Arcane spells, "Test: Conditioned Spell" grants Frost Shield only while sneaking, and "Test: Missing Pool" points to a spell pool that does not exist, so it grants nothing and writes a warning to the log. It needs Wizards. Source: <a href="https://github.com/ProfessorFichte/Origins-x-Spell-Engine/tree/legacy/1.20.1/src/main/resources/resourcepacks/test_origins">Test Origins</a>

### For Developers

```gradle
modImplementation("maven.modrinth:origins-x-spell-engine:1.0.1+1.20.1-legacy-fabric") {
    transitive = false
}
```

---

## 🙌 Credits

<details>
<summary><b>Show credits</b></summary>

<table>
<thead><tr><th>Who</th><th>Contribution</th></tr></thead>
<tbody>
<tr><td>Daedelus</td><td>Created the amazing Spell Engine API!</td></tr>
</tbody></table>

</details>

---

<div align="center" style="text-align:center">
<h3>Check out my other RPG-themed mods!</h3>
<!-- BANNERS:own -->
<table>
<tbody>
<tr><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/additional-rpg-jewelry"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/additional_jewelry_banner_275x220.png" alt="Additional RPG Jewelry"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/archers-expansion"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/archers_expansion_banner_275x220.png" alt="Archers Expansion"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/bard-more-rpg-classes"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/bard_banner_275x220.png" alt="Bard"></a></td></tr>
<tr><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/berserker-rpg-class"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/berserker_banner_275x220.png" alt="Berserker"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/elemental-wizards-rpg"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/elemental_wizards_banner_275x220.png" alt="Elemental Wizards"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/forcemaster-rpg-class"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/forcemaster_banner_275x220.png" alt="Forcemaster"></a></td></tr>
<tr><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/loot-n-explore"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/loot_n_explore_banner_275x220.png" alt="Loot &amp; Explore"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/witcher-rpg-class"><img src="https://raw.githubusercontent.com/ProfessorFichte/More-RPG-Library/1.21.1/.media/small_banners/witcher_banner_275x220.png" alt="Witcher"></a></td></tr>
</tbody>
</table>
<!-- /BANNERS:own -->
</div>

<div align="center" style="text-align:center">
<h3>Discover more of the RPG Series by Daedelus</h3>
<!-- BANNERS:series -->
<table>
<tbody>
<tr><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/archers"><img src="https://media.forgecdn.net/attachments/755/169/archers_full_275.png" alt="Archers"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/paladins-and-priests"><img src="https://media.forgecdn.net/attachments/755/170/paladins_full_275.png" alt="Paladins"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/wizards"><img src="https://media.forgecdn.net/attachments/755/171/wizards_full_275.png" alt="Wizards"></a></td></tr>
<tr><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/rogues-and-warriors"><img src="https://media.forgecdn.net/attachments/899/332/rogues_full_bg_275.png" alt="Rogues"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/jewelry"><img src="https://media.forgecdn.net/attachments/760/387/jewelry_full_275.png" alt="Jewelry"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/relics-rpg"><img src="https://media.forgecdn.net/attachments/1103/296/relics_275-png.png" alt="Relics"></a></td></tr>
<tr><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/arsenal-rpg-series"><img src="https://media.forgecdn.net/attachments/1103/295/arsenal_full_275-png.png" alt="Arsenal"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/armory-rpg-series"><img src="https://media.forgecdn.net/attachments/1311/866/armory_275-png.png" alt="Armory"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/skill-tree"><img src="https://media.forgecdn.net/attachments/1311/865/skilltree_275-png.png" alt="Skill Tree"></a></td></tr>
</tbody>
</table>
<!-- /BANNERS:series -->
</div>

<div align="center" style="text-align:center">
<h3>More RPG content by other Spell Engine devs</h3>
<!-- BANNERS:others -->
<table>
<tbody>
<tr><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/anarchy-rpg"><img src="https://media.forgecdn.net/attachments/1358/177/anarchy-png.png" alt="Anarchy"></a></td><td align="center" style="text-align:center"><a href="https://www.curseforge.com/minecraft/mc-mods/mercenaries-and-artificers"><img src="https://media.forgecdn.net/attachments/1346/857/merc_275-png.png" alt="Mercenaries and Artificers"></a></td><td align="center" style="text-align:center"><a href="https://modrinth.com/mod/death-knights"><img src="https://media.forgecdn.net/attachments/953/998/death_knights_275_2.png" alt="Death Knights"></a></td></tr>
</tbody>
</table>
<!-- /BANNERS:others -->
</div>

---

<div align="center" style="text-align:center">
<p>Questions, bugs or ideas? Join the <a href="https://discord.com/invite/AShKd5XrTu">Discord</a> or open an issue on <a href="https://github.com/ProfessorFichte/Origins-x-Spell-Engine/issues">GitHub</a>.</p>
</div>
