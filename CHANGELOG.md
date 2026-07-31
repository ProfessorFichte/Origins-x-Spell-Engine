# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [0.1.0] - 2026-07-13

### Added
- Initial project setup targeting Minecraft 1.21.1 (Fabric), depending on Fabric API, Spell Engine and Origins.
- `origins_se:spell_access` Origins power type, granting the player access to a single Spell Engine spell.
- `origins_se:spell_pool_access` Origins power type, granting the player access to every spell in a Spell Engine spell tag (spell pool).
- Both power types hook into Apoli's `onGained`/`onLost` power lifecycle, so granted spells appear and disappear as the origin is gained or lost (e.g. on class change or origin reselect).
