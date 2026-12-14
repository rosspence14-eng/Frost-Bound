# Branching and releases

`main` contains stable releases. `develop` integrates upcoming beta work. Use `feature/*`, `fix/*`, `hotfix/*`, and optional `release/*` branches for focused work.

Versions use semantic versioning with `-alpha.N` and `-beta.N` prerelease suffixes. GitHub Actions builds tag releases but does not publish to external mod platforms.
