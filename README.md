# Container ESP – Fabric (Minecraft Java 26.2)

Client-side development starter for worlds/servers where this kind of visual aid is permitted.
It does **not** bypass, evade, or conceal itself from anti-cheat systems.

## Included
- Configurable scan distance
- Distinct colors for chests, trapped chests, barrels, and hoppers
- Simple outline rendering approach using Minecraft's block outline event
- Toggle key and config file

## Important compatibility note
Minecraft 26.2 and Fabric API mappings may change. This is a source project template, not a verified compiled JAR. Update the Gradle/Loom and Fabric API versions to the exact 26.2 releases before building.

## Build
1. Install JDK 21 or the Java version required by the 26.2 Fabric toolchain.
2. Install a matching Gradle version (or use the included wrapper if added).
3. Set `minecraft_version`, `yarn_mappings`, `loader_version`, and `fabric_version` in `gradle.properties` to published 26.2-compatible versions.
4. Run `gradle build`.
5. Put the resulting JAR from `build/libs/` into `.minecraft/mods/` with Fabric Loader and Fabric API installed.

## Controls
- `O`: toggle ESP on/off
- Config: `.minecraft/config/containeresp.json`
