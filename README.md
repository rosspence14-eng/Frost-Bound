# ❄️ Frostbound

**A world of winter wonders, frozen mysteries, and festive adventures.**

![Development Status](https://img.shields.io/badge/Status-In%20Development-orange)
![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-green)
![Mod Loader](https://img.shields.io/badge/Mod%20Loader-NeoForge-blue)
![Java](https://img.shields.io/badge/Java-21-red)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

---

## About Frostbound

Frostbound is an open-source, winter-themed expansion for Minecraft Java Edition that brings new adventures, creatures, structures, equipment, and seasonal experiences to the world of Minecraft.

Explore forgotten frozen ruins, discover mysterious creatures, challenge powerful bosses, collect unique equipment, and celebrate the winter season with friends.

Designed with both singleplayer and cooperative multiplayer in mind, Frostbound aims to blend challenging encounters, rewarding exploration, cozy building, and festive activities into an experience that feels naturally integrated into Minecraft.

What began as a holiday server project for a group of friends is intended to grow into a standalone, community-driven Minecraft expansion.

## ✨ Planned Features

### ⚔️ Boss Encounters

Challenge powerful winter-themed bosses with unique abilities, attack patterns, and multiple combat phases.

- Multi-phase boss battles
- Telegraphing and dodgeable attacks
- Cooperative multiplayer encounters
- Unique boss arenas
- Exclusive equipment and trophies
- Configurable encounter difficulty

### 🏰 Exploration & Structures

Discover new locations hidden throughout the Minecraft world.

- Frozen castles and ancient ruins
- Abandoned workshops
- Festive villages
- Remote winter cabins
- Hidden dungeons
- Unique treasure and exploration rewards

### 🦌 Creatures & Wildlife

Encounter a variety of friendly, neutral, and hostile winter-themed creatures.

- Reindeer
- Penguins
- Gingerbread creatures
- Frostlings
- Living toys
- Mysterious winter monsters

### 🎁 Items & Equipment

Discover and craft equipment inspired by winter folklore and holiday traditions.

- Unique weapons and armor
- Magical artifacts
- Festive foods and drinks
- Collectible boss trophies
- Functional holiday items
- Equipment with special abilities

### 🎄 Decorations & Building

Transform your home into a cozy winter retreat.

- Christmas lights and ornaments
- Wrapped presents
- Wreaths and stockings
- Festive furniture
- Seasonal decorative blocks

### 🌨️ Seasonal Events

Experience a world that feels alive throughout the winter season.

- Dynamic blizzards
- Special creature encounters
- Gift-giving mechanics
- Community activities
- Cooperative challenges
- Seasonal rewards

## ⛄ Featured Boss — The Frost Titan

*Currently planned as Frostbound's first major boss encounter.*

Deep within the frozen wilderness, an ancient guardian awaits.

The Frost Titan is an enormous snowman brought to life by mysterious winter magic. Once awakened, it unleashes devastating attacks and commands the frozen environment around it.

Planned encounter mechanics include:

- Giant snowball projectiles
- Sweeping melee attacks
- Ground-shaking slams
- Summoning smaller snow creatures
- Blizzard attacks
- Multiple combat phases
- Unique rewards and collectible trophies

The Frost Titan will serve as the foundation for Frostbound's reusable boss encounter system.

## 📦 Installation

> **Frostbound is currently in early development. Public playable releases are not yet available.**

Once releases become available:

1. Install the supported version of Minecraft Java Edition.
2. Install the corresponding version of NeoForge.
3. Download Frostbound from the GitHub Releases page.
4. Install any required dependencies listed in the release notes.
5. Place the downloaded `.jar` files in your Minecraft `mods` directory.
6. Launch Minecraft and enjoy!

For multiplayer, the appropriate mod version and dependencies must be installed on both the dedicated server and participating clients.

## 🛠️ Development

Frostbound is being developed with a modular architecture intended to support future content, maintainability, and community contributions.

### Target Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Core programming language |
| Minecraft 1.21.1 | Target game version |
| NeoForge | Modding framework |
| GeckoLib | Entity models and animations |
| Blockbench | 3D modeling and asset creation |
| Gradle | Build and dependency management |
| GitHub Actions | Continuous integration and release automation |

Target versions and dependencies may change during early development.

### Architecture

The project is organized around independent gameplay systems, allowing new content to be introduced without unnecessarily duplicating existing functionality.

```text
Frostbound/
├── .github/          # Automation and contribution templates
├── docs/             # Technical and gameplay documentation
├── assets-source/    # Editable models, textures, and audio
├── screenshots/      # Gameplay media
├── src/
│   ├── main/
│   │   ├── java/     # Core mod implementation
│   │   └── resources/
│   │       ├── assets/ # Models, textures, and animations
│   │       └── data/   # Recipes, loot, and world generation
│   ├── generated/    # Generated Minecraft resources
│   └── test/         # Automated tests
└── gradle/           # Build tooling
```

Key architectural goals include:

- Reusable boss encounter and combat systems
- Modular entity behavior
- Data-driven gameplay configuration
- Server-authoritative gameplay logic
- Dedicated server compatibility
- Extensible world generation
- Clear separation of client and server responsibilities

### Building from Source

Once the development environment has been initialized, the project can be built using the included Gradle wrapper.

**Prerequisites**

- Java Development Kit 21
- Git
- A Java-compatible IDE, such as IntelliJ IDEA or VS Code

**Clone the repository**

```bash
git clone <repository-url>
cd Frostbound
```

**Build on Windows**

```powershell
.\gradlew.bat build
```

**Build on Linux or macOS**

```bash
./gradlew build
```

Compiled mod files will be available in:

```text
build/libs/
```

**Launch the development client**

```powershell
.\gradlew.bat runClient
```

**Launch the development server**

```powershell
.\gradlew.bat runServer
```

On Linux or macOS, replace `.\gradlew.bat` with `./gradlew`.

## 🌿 Branches & Releases

Frostbound uses a structured development workflow to separate experimental features from stable releases.

| Branch | Purpose |
|---|---|
| `main` | Stable, tested code |
| `develop` | Upcoming features and beta development |
| `feature/*` | Individual feature development |
| `fix/*` | Bug fixes |
| `hotfix/*` | Urgent stable-release fixes |
| `release/*` | Release preparation |

### Release Channels

| Channel | Description |
|---|---|
| Alpha | Experimental and incomplete features |
| Beta | Playable builds undergoing testing |
| Stable | Tested releases intended for regular gameplay |

Frostbound follows semantic versioning:

```text
MAJOR.MINOR.PATCH
```

Experimental versions may include prerelease identifiers such as `v0.1.0-alpha.1` or `v1.0.0-beta.1`.

## 🗺️ Development Roadmap

### Phase 1 — Foundation

- [ ] Initialize the modding environment
- [ ] Establish project architecture
- [ ] Configure version control
- [ ] Configure automated builds
- [ ] Verify dedicated server compatibility

### Phase 2 — The Frost Titan

- [ ] Register the first custom entity
- [ ] Create the Frost Titan model and textures
- [ ] Implement entity animations
- [ ] Develop reusable combat systems
- [ ] Implement boss attacks
- [ ] Implement combat phases
- [ ] Add boss rewards
- [ ] Create the boss arena

### Phase 3 — Winter Exploration

- [ ] Naturally generating structures
- [ ] Additional winter creatures
- [ ] Custom loot tables
- [ ] Unique weapons and equipment
- [ ] Exploration-based progression

### Phase 4 — Festive Content

- [ ] Holiday decorations
- [ ] Festive food and drinks
- [ ] Gift-giving mechanics
- [ ] Seasonal world events
- [ ] Multiplayer activities

### Phase 5 — Public Release

- [ ] Multiplayer playtesting
- [ ] Performance optimization
- [ ] Gameplay balancing
- [ ] Bug fixes
- [ ] Player documentation
- [ ] First stable release

The roadmap is subject to change as development progresses and player feedback is collected.

## 🤝 Contributing

Frostbound is an open-source project, and community contributions are welcome.

Contributions can include:

- Java development
- Bug reports and fixes
- 3D models and animations
- Pixel art and textures
- Sound design
- Structure design
- Gameplay balancing
- Documentation
- Feature suggestions
- Playtesting

To contribute:

1. Fork the repository.
2. Create a feature branch from `develop`.
3. Make and test your changes.
4. Commit your changes with descriptive commit messages.
5. Submit a pull request targeting `develop`.

Please review `CONTRIBUTING.md` before submitting substantial changes.

## 🐛 Reporting Issues

When reporting a bug, please include:

- Frostbound version
- Minecraft version
- NeoForge version
- Relevant installed mods
- Steps to reproduce the issue
- Expected and actual behavior
- Relevant logs or crash reports

Feature requests and gameplay suggestions are also welcome through GitHub Issues.

## 📜 License

Frostbound's original source code is licensed under the MIT License.

Third-party dependencies and contributed assets may be subject to their respective licenses. See the repository's license files for details.

Frostbound is an independent community project and is not affiliated with, endorsed by, or sponsored by Mojang Studios or Microsoft.

---

**Made for the love of Minecraft, winter adventures, and playing games with friends.**

*The cold is only the beginning.*