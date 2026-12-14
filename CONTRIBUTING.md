# Contributing to Frostbound

Frostbound welcomes focused, reviewable contributions.

## Before contributing

- Read `AGENTS.md` and the relevant documentation under `docs/`.
- Open an issue for substantial gameplay or architecture changes.
- Do not include credentials, private server settings, generated runtime data, or proprietary assets.

## Workflow

- Branch from `develop` using `feature/<short-name>` or `fix/<short-name>`.
- Keep commits focused and use descriptive messages.
- Run `gradlew.bat build` before opening a pull request on Windows.
- Target pull requests at `develop`; release preparation targets `main` by agreement.

## Code conventions

- Use Java 21 and clear, descriptive names.
- Keep gameplay logic server-authoritative and client-only code isolated.
- Prefer the official NeoForge APIs and data-driven resources.
- Document significant architectural decisions.
