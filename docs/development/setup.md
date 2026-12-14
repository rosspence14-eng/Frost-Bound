# Development setup

Frostbound targets Java 21, Minecraft 1.21.1, NeoForge 21.1.235, and GeckoLib 4.9.6. The Gradle wrapper and userdev configuration come from the official NeoForge 1.21.1 NeoGradle MDK.

On the first build, Gradle downloads and decompiles Minecraft and NeoForge dependencies. Use `gradlew.bat build` on Windows or `./gradlew build` on Unix-like systems.

The generated `run/` directory is local-only. Never commit worlds, logs, crash reports, server properties, credentials, or private server configuration.
