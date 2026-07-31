# Origins x Spell Engine

Adds two [Origins](https://modrinth.com/mod/origins) powers that grant a player
[Spell Engine](https://modrinth.com/mod/spell-engine) spells automatically. Great for
class/origin datapacks that want a player to start knowing spells without having to hand
them a specific item.

Granted spells appear the moment the power is gained and disappear the moment it's lost -
picking a new origin, switching class, whatever triggers it.

## Requirements

- Minecraft 1.21.1, Fabric Loader
- [Fabric API](https://modrinth.com/mod/fabric-api)
- [Origins](https://modrinth.com/mod/origins)
- [Spell Engine](https://modrinth.com/mod/spell-engine)

## Installation

Drop the jar in your `mods` folder alongside the mods listed above. That's it - there's
nothing to configure in-game, it only does anything if a datapack (see below) actually
uses one of its powers.

## For datapack authors

Two new power types are available for use in origin/class datapacks:

- `origins_se:spell_access` grants a single spell:
  ```json
  { "type": "origins_se:spell_access", "provide_spell": { "spell_id": "wizards:frost_nova" } }
  ```
- `origins_se:spell_pool_access` grants every spell in a spell tag:
  ```json
  { "type": "origins_se:spell_pool_access", "provide_spell_pool": { "spell_tag": "wizards:spell_book/frost" } }
  ```

Both behave like any other Origins power - add conditions, put them behind a resource
badge, whatever your datapack normally does.

## License

MIT - see [LICENSE](LICENSE).
