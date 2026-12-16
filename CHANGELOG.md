# Changelog

All notable changes to Origins x Spell Engine are documented in this file.
The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).

## [1.0.0+1.21.1]

### Added
- `origins_se:spell_access` and `origins_se:spell_pool_access` power types for granting Spell Engine spells and spell tags.
- Granted spells show as icon badges on the origin screen, with their Spell Engine tooltip.
- Built-in "Fire Wizard Example" datapack, off by default.

### Changed
- Updated to Spell Engine 1.10.9 and Spell Power 1.6.0.
- Requires Origins 1.13.0-pre.2+ and Apoli 2.12.0-pre.2+.
- The Fire Wizard example is now a datapack you enable yourself, and its namespace is `origins_se_example`.

### Removed
- Class test origins moved to the RPG Origins mod.

### Fixed
- Power conditions are respected again.
- Spell pools update after `/reload`.
- A missing spell tag no longer crashes the game; it grants nothing and logs a warning.
- Spell icon badges and badge types now work on dedicated servers.

## [0.1.0] - 2026-07-13

### Added
- Initial project setup for Minecraft 1.21.1 (Fabric).
