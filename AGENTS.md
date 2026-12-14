# Frostbound agent instructions

- Treat `README.md`, `ROADMAP.md`, and the current source as authoritative for implemented status; never describe planned features as complete.
- Do not add gameplay implementations during repository-initialization work.
- Use Java 21, Minecraft 1.21.1, NeoForge 21.1.235, and GeckoLib 4.9.6 unless a deliberate compatibility change is documented.
- Keep dedicated-server compatibility: client-only code belongs under the client package and must not load from the common entry point.
- Keep original source code MIT-compatible and do not commit credentials, private server data, generated runtime directories, or unlicensed assets.
- Run `gradlew.bat build` before handing off Java or Gradle changes.
