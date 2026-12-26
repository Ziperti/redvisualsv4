# RedVisual 1.0.0

Starter project for a client-side visual mod for **Minecraft Java 1.21.11**.

## Included
- Fabric client mod
- Dark red / black HUD panel
- RedVisual watermark
- FPS counter
- Player XYZ coordinates
- GitHub Actions workflow that builds and uploads the remapped `.jar`

## Build the JAR using GitHub
1. Download and unzip this project.
2. Create a new repository on GitHub.
3. Upload the **contents** of the `RedVisual` folder to the repository root (so `.github`, `src`, `build.gradle`, and `gradle.properties` are at the top level).
4. Open the repository's **Actions** tab.
5. Select **Build RedVisual** and run it, or push a commit to trigger it automatically.
6. Open the completed workflow run and download the `RedVisual-1.0.0` artifact.
7. Inside the downloaded artifact is `redvisual-1.0.0.jar`.

## Install
Use Minecraft Java 1.21.11 with Fabric Loader and Fabric API for 1.21.11. Put `redvisual-1.0.0.jar` in the `.minecraft/mods` folder.

## Build locally
Install JDK 21 and Gradle 9.2.1, then run:

```bash
gradle build
```

The remapped installable JAR is written to `build/libs/redvisual-1.0.0.jar`.

## Technical notes
- Minecraft 1.21.11 uses the remapping Loom plugin and official Mojang mappings.
- The HUD is registered with Fabric's `HudElementRegistry`, not the deprecated `HudRenderCallback`.
- This is the first working-scope starter, not yet the complete feature list. The ClickGUI, settings persistence, draggable HUD editor, theme editor and additional widgets are planned for later iterations.
