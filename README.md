# MoonlightMixin

A tiny early-plugin transformer that boots SpongePowered Mixin inside the Hytale server and applies mixins before the server fully starts.

It is designed for Moonlight’s injection pipeline, but works as a standalone “bring your own mixins” early plugin as well.

## What it does

- Registers a `ClassTransformer` (Hytale early plugin API) and initializes Mixin on first load
- Provides the required Mixin services via `META-INF/services`:
  - `IMixinService`
  - `IMixinServiceBootstrap`
  - `IGlobalPropertyService`
- Loads the built-in `moonlight.mixin.json`
- Scans `./earlyplugins/*.jar` for additional mixin configs (any entry whose name contains `mixin` and ends with `.json`) and registers them automatically
- Transforms classes through the Mixin transformer during Hytale class loading

## How it loads mixins

On startup, the transformer:

1. Bootstraps a small classloader bridge (`Bootstrapper`)
2. Sets Mixin system properties to point at MoonlightMixin’s service implementations
3. Calls `MixinBootstrap.init()` and injects the platform
4. Adds `moonlight.mixin.json`
5. Adds any extra mixin config JSONs found inside jars in `./earlyplugins`

The repo ships a minimal example mixin (`InjectMixin`) that injects into `com.hypixel.hytale.LateMain.lateMain(...)` and logs a line when it runs.

## Usage

### 1) Install as an early plugin

Copy the built jar into the server’s `earlyplugins` directory:

```
Server/
  earlyplugins/
    moonlightmixin.jar
```

Then start the server with early plugins enabled:

```bash
java -jar HytaleServer.jar --accept-early-plugins --assets /path/to/Assets.zip
```

If you use the RunHytale Gradle plugin from the Moonlight toolchain, it can do this wiring for you.

## Adding your own mixins

Put your mixin config JSON inside your own jar and make sure:

- the file name contains `mixin`
- the file ends with `.json`
- the jar is placed in `./earlyplugins`

Example: `myplugin.mixin.json`

MoonlightMixin will discover and register it automatically at boot.

### Minimal config example

```json
{
  "required": true,
  "minVersion": "0.8",
  "package": "com.example.myplugin.mixins",
  "mixins": [
    "MyMixin"
  ]
}
```

## Notes

- Early plugins are explicitly “unsupported” by the server, so expect breaking changes across server versions.
- Mixin runs in the server process. If you crash the transformer, you crash the server.
- This project is intentionally small: it focuses on getting Mixin booted correctly in Hytale’s early classloading phase.

## License

see LICENSE file
