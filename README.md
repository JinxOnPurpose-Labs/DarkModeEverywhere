# Dark Mode Everywhere: personal Fabric 26.4 port

An **experimental, unofficial port** of [Dark Mode Everywhere](https://github.com/TeamAOF/DarkModeEverywhere/tree/1.19) for **Minecraft Java 26.4 / Fabric**. This is a small personal-testing fork, not an official upstream release or a promise of modpack compatibility.

The original mod's saturation-sensitive GUI shaders have been adapted to Minecraft 26.4's RenderPearl pipelines and GUI extraction system.

## Requirements

- **Minecraft Java 26.4 exactly.** Other releases, including 26.4.1, are not claimed as tested.
- **Java 25**.
- **Fabric Loader 0.20.1 or newer**.
- **Fabric API 0.169.4 or newer** for 26.4. Compatibility builds are checked against the exact `0.169.4+26.4.1` package; the original build was tested with `0.170.1+26.4.1`. Both packages are listed for 26.4.

Use a **duplicated launcher instance** for the first attempt. Keep just one `darkmodeeverywhere` mod installed in that instance. Do not replace the original instance or experiment on your only copy of a world.

The exact experimental JAR is in [`builds/`](builds/) with its checksum. See [verification and limits](docs/PORTING.md).

## Controls

- The **DME** button appears near the bottom-left of the title screen and container screens.
- Click it to cycle **Perfect Dark → Less Perfect Dark → Toasted Light → Off → Perfect Dark**.
- **F8** cycles the same modes while a screen is open.
- The selected mode is saved to `config/darkmodeeverywhere-26.json`.

During loading overlays and shader reloads, the GUI stays vanilla until the mod's shader assets and the real resource-backed shader cache are ready. This avoids requesting custom shaders from early-loading renderers.

Perfect Dark is the default on a fresh configuration. The port uses its own configuration file and does not migrate or overwrite the old mod's JSON/TOML configuration.

## What changed

- Replaced obsolete `ShaderInstance` hooks with 26.4 GUI pipeline selection during texture extraction.
- Preserved the vanilla pipeline's layout, vertex bindings, blending and other render state while substituting the darkening fragment shader.
- Adapted all three fragment shaders to the current shader interface.
- Updated dark-text brightening and screen controls to the current GUI/input APIs.
- Replaced the old Forge Config API Port dependency with a small local configuration file.
- Updated the build to Java 25, Fabric Loom 1.20.2 and a checksum-pinned Gradle 9.9.4 wrapper.

The mod is client-only. It does not add a server component, send chat, scan worlds or access accounts.

## Rough edges

- The shader transforms normal textured GUI drawing, including some logos/icons. It is not a hand-authored texture pack.
- Custom render pipelines supplied by other mods may remain unchanged.
- Individual formatted text colors may still need adjustment, and some screens may have awkward button placement.
- The original custom-shader JSON registry and configurable button-position options have not been carried forward.
- World/inventory/modpack acceptance on an actual player's installation remains separate from a successful build or an isolated test client.

This is deliberately a personal beta. If a screen breaks, switch Off with F8 or test without the mod in the duplicate instance.

## Build

With JDK 25 installed:

```sh
./gradlew --no-daemon build
```

On Windows:

```powershell
.\gradlew.bat --no-daemon build
```

Output:

```text
build/libs/dark-mode-everywhere-fabric-26.4-1.0.2-jinx.1.jar
```

`./gradlew policyTest` runs the mode/color regression tests. `./gradlew runClient` starts an isolated development client; it is not required to use the built JAR. Minecraft assets and build dependencies are downloaded from their normal providers.

No automatic publishing workflow is enabled in this personal fork. No upstream pull request or Modrinth/CurseForge publication is part of this port.

## Credits and license

Original mod by **Buuz135**; Fabric work by **AlphaMode / TeamAOF**. Experimental 26.4 adaptation by **JinxOnPurpose**.

Based on the upstream public `1.19` Fabric branch. The Modrinth project's later 1.20.1 binary is not represented as a source branch in that repository, so this is not advertised as an exact feature-for-feature update of that binary.

The original [MIT license](LICENSE) and upstream Git history are retained.
