# Mekanized Colonies

Mekanized Colonies is a MineColonies addon and Classic-inspired style pack that
puts real Mekanism machinery, power infrastructure, and equipment into the
hands of citizens.

## Status

The project is in early development. The current foundation provides:

- NeoForge 1.21.1 build tooling.
- Hard runtime metadata dependencies on Mekanism, MineColonies, and Structurize.
- A real Colony Power Station with a persistent NeoForge energy capability that
  pulls from and supplies real Mekanism machines, generators, cubes, and cables.
- A research-oriented tier catalog for Basic, Advanced, Elite, Ultimate, and
  detected Mekanism addon tiers.
- Conservative discovery of unknown Mekanism addon namespaces. Unknown tiers
  remain locked until a server owner maps them.
- A building-preview gallery workflow for the complete style pack.

The next vertical slice is citizen-operated machine work, followed by ore
processing.

## Supported platform lines

| Minecraft | Loader | Planned support |
| --- | --- | --- |
| 1.21.1 | NeoForge 21.1.x | Primary development target |
| 1.20.1 | Forge 47.x | Compatibility target |

The first working build targets NeoForge 1.21.1. The Forge 1.20.1 adapter will
share the gameplay/data layer once the public MineColonies extension points are
validated.

## Dependencies

- [Mekanism](https://modrinth.com/mod/mekanism) — required
- [MineColonies on CurseForge](https://www.curseforge.com/minecraft/mc-mods/minecolonies) — required
- [Structurize](https://www.curseforge.com/minecraft/mc-mods/structurize) — required by MineColonies

Mekanized Colonies does not replace Mekanism machines. Citizens will eventually
insert inputs into and retrieve outputs from real Mekanism machines through
server-side capability adapters.

## Tier discovery

Base Mekanism tiers map to MineColonies research nodes:

| Tier | Research |
| --- | --- |
| Basic | Power Foundations |
| Advanced | Industrial Workforce |
| Elite | Advanced Engineering |
| Ultimate | High-Energy Systems |

Mekanism addon namespaces are scanned at startup. Known markers such as
`evolution`, `absolute`, `superior`, `singularity`, and `infinite` add higher
research tiers. Unrecognized addon namespaces create a locked
`external_addon_tiers` node instead of being granted automatically.

Server owners can add mappings in:

```text
config/mekanizedcolonies-common.toml
```

The project home is [GitHub](https://github.com/FriendlyBaconXD/mekanized-colonies)
and the published project page is
[Modrinth](https://modrinth.com/mod/mekanized-colonies).

## Style previews

Every style building must have a preview before the style pack is considered
ready. The manifest is at [`style/buildings.json`](style/buildings.json).

Generate the gallery with:

```powershell
pwsh ./tools/build-preview-gallery.ps1
```

The result is [`previews/index.html`](previews/index.html). Preview images are
stored under `previews/buildings/<building-id>/`.

## Development

Use Java 21 and run:

```powershell
./gradlew build
```

Run a client workspace with:

```powershell
./gradlew client
```

## License

Mekanized Colonies code is released under the MIT License. Third-party mods and
MineColonies/Classic style assets retain their own licenses and attribution
requirements.
