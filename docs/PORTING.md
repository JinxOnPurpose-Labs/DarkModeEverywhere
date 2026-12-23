# 26.4 port notes

Based on TeamAOF's public `1.19` Fabric branch, retaining its MIT license and history. The older Forge default branch was not used as the port base.

## Verified

- Gradle build and four JUnit mode/color regression tests pass.
- An actual isolated Minecraft26.4 client starts with Fabric Loader0.20.1/Fabric API0.170.1+26.4.1. The title screen, DME mode button and changed GUI textures were visually inspected.
- The real button cycles modes2/3/0, with matching persisted config readbacks.
- Real F8 events cycle modes1/2/3/0, with matching config readbacks and screenshots.
- Off and Perfect Dark show a large button-texture brightness difference in recorded pixel comparisons.
- The final JAR independently passes `scripts/verify-jar.py`: correct client-only metadata/exact game requirement, nine Java25 classes byte-identical to compiled output, MIT notice, current shaders, resource pack format104.0, no bundled Minecraft classes/Forge metadata/test classes/runtime config.

The client ran on an isolated virtual display with software Vulkan (llvmpipe), using Minecraft's developer CPU-device option. This is real rendering, not a mocked renderer, but not a physical GPU/modpack acceptance test. The developer VM's unavailable narrator library was nonfatal. No real account, saved world, server or player's instance was used.

The initial automatic readiness check misread the Minecraft-font `DME` label as `DHE`. Readiness was therefore confirmed by visual inspection, followed by separate real input/config/pixel assertions; that OCR check is not presented as a passing automated gate.

## Not verified

- The owner's hardware/launcher/modpack, other modded GUI pipelines, every inventory/container, world rendering interactions, or Minecraft26.4.1.
- Complete feature parity with the later1.20.1 binary, including custom shader JSON registration and configurable button placement.

Source and the exact personal-test JAR are in this fork. No upstream pull request, third-party mod publication or account/service migration is part of this task.

## 1.0.1-jinx.1: Fabric API compatibility correction

The first JAR required Fabric API0.170.1 because that was the build/test version, not because the port actually needed an API introduced there. This unnecessarily blocked the installed `0.169.4+26.4.1` package.

The compatibility build compiles and runs against that exact0.169.4 package on Minecraft26.4, then requires `fabric-api >=0.169.4`. Four unit tests and packaged JAR verification pass. A fresh isolated real client reaches the main menu, the button/F8 controls cycle1→2→3→0→1 with persisted config readbacks, and Off vs Dark texture brightness checks pass. The corrected readiness detector accepts the verified Minecraft-font DME/DHE OCR ambiguity before exercising actual input; the full compatibility gate now passes.

The new binary has a distinct version/name/hash. The original JAR is retained unchanged for provenance. No other mods, user launcher profiles, game versions or accounts were modified. The owner's complete modpack remains untested.
