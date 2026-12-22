# Mekanized Colonies - 1.20.1 Forge Port (Scaffold)

This folder is a **separate 1.20.1 Forge scaffold** for Mekanized Colonies.

## Target
- Minecraft: 1.20.1
- Forge: 47.3.0 (Java 17)
- Mekanism: 10.4.x (1.20.1 line)
- MineColonies/Structurize: 1.20.1 releases

## Status
- Scaffolded from the 1.21.1 NeoForge implementation.
- Core mod/content/power/tier classes ported to Forge 1.20.1 APIs (registries, config, capabilities).
- MineColonies building/job integration copied; **MineColonies 1.20.1 API signatures may require small adjustments** (compile-verify against the exact 1.20.1 MineColonies jars).
- **Not runtime-validated in this workspace** (no 1.20.1 MineColonies/Mekanism runtime jars cached here).

## Build (when deps are available)
```bat
gradlew.bat build
```

Add MineColonies/Structurize/Domum Ornamentum/BlockUI/MultiPiston/Mekanism 1.20.1 jars as local deps (or maven coords) in `build.gradle`, then compile and run a client/server smoke test.
