# HellyPrefixes

Client-side local text replacement mod for Minecraft Java 1.21.4 (Fabric).

## Features
- Press **B** to open the settings screen.
- Configure one text replacement rule (for example, replace a rank prefix or title).
- Settings are stored locally in `.minecraft/config/hellyprefixes.properties`.
- No Fabric API dependency; Fabric Loader supplies the required Mixin runtime.
- Changes are client-side only and do not modify server data or other players' clients.

## Build
Requires Java 21. From this directory run:

```sh
gradle build
```

The mod JAR is written to `build/libs/`.

## Current scope
The renderer mixin transforms text sent through the ordered-text rendering path. Exact coverage of chat, player list, scoreboard, and nametags must be verified in-game against the target server and its custom UI. Formatting may be flattened for text that is changed. This is a local visual replacement only; it does not grant ranks or change server permissions.
