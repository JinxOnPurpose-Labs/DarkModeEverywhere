# Personal test builds

## Current: 1.0.2-jinx.1

[`dark-mode-everywhere-fabric-26.4-1.0.2-jinx.1.jar`](dark-mode-everywhere-fabric-26.4-1.0.2-jinx.1.jar)

- Minecraft26.4 exactly, Java25, Fabric Loader0.20.1+, Fabric API0.169.4+.
- Defers custom shader use until a successful shader-resource apply, stays vanilla during loading overlays, and resets its pipeline wrappers on reload.
- Tested with FancyMenu3.11.3, Drippy Loading Screen3.2.1, Konkrete1.11.2 and Melody1.0.18: cold menu start, button/F8 mode switching and real F3+T resource reload.
- The full owner's configuration, Iris/Sodium stack and physical OpenGL driver are not reproduced. See the root README and docs/PORTING.md.

SHA-256: `033b6da75029d1d740c39f8c26eaa52fd2a36f1f4578be82bc9b6441ab3faa5a`

Replace the previous DME JAR in a duplicate/test instance; keep only one DME version installed. No Fabric API update is needed for the reported0.169.4 package.

## Earlier builds

The1.0.1 API compatibility build and initial1.0.0 build are retained unchanged for provenance. Prefer the current loading-guard build. All hashes are in SHA256SUMS. These are personal test builds, not official upstream or Modrinth/CurseForge releases. Do not install the sources JAR.
