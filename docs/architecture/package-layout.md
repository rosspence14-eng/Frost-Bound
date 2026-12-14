# Package layout

The Java namespace is `io.github.rosspence14_eng.frostbound`, normalized from the GitHub owner `rosspence14-eng` because hyphens are not valid in Java identifiers.

Planned responsibilities are grouped under `registry`, `entity`, `combat`, `encounter`, `item`, `block`, `worldgen`, `event`, `effect`, `networking`, `config`, `data`, `client`, and `util`. Boss-specific code will live under `entity/boss/core` and `entity/boss/frosttitan`.

Only packages with implemented code should be created. This keeps the initial repository free of empty placeholder classes while preserving the intended architecture here.
