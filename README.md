# NightPlugins Monorepo

All NightExpress Folia forks in one folder, built with Gradle. Every project
produces **exactly one jar**, and the final output is a single clean folder:
`target/jars/` with the five plugin jars and nothing else.

```
night-plugins/
├── settings.gradle.kts   Project tree
├── build.gradle.kts      Shared conventions + collectJars task
├── gradle.properties     Parallel + build cache + configuration cache
├── gradlew               Gradle wrapper (9.9.3)
├── build.sh              ./gradlew collectJars + listing
├── nightcore/            Single project, single jar (src/main/java)
├── coinsengine/          Single jar
├── economybridge/        Single jar
├── excellentcrates/      Single jar
├── excellentshop/        Single jar (ExcellentShop)
└── target/jars/          Final output: 5 jars, ready to drop into a server
```

## Dependency tree

One acyclic tree, one reactor build:

```
nightcore
  └─ coinsengine
       └─ economybridge
            ├─ excellentcrates
            └─ excellentshop

```

EconomyBridge does not depend on ExcellentCrates: it defines the
`CrateItemBridge` SPI (`su.nightexpress.economybridge.api.item.CrateItemBridge`),
its item handler only delegates to the registered bridge, and ExcellentCrates
registers its own implementation (`EconomyBridgeHook`) on enable.

NightCore is one project with one jar: the former bridge/utils/paper/main
modules were merged into `nightcore/src/main/java`. The old `spigot` module
is gone as well — this is a Folia/Paper-only fork, so the whole tree compiles
against a single API: `paper-api` 26.1.2 (no `spigot-api` artifact anywhere).

## Build

Requirements: **JDK 25+** (Minecraft 26.1.2 API). The Gradle wrapper handles
the rest.

```bash
./build.sh                  # wrapper + collect jars into target/jars/
./gradlew collectJars       # same, directly
```

## Notes

- No FoliaLib anywhere: all scheduling uses the direct Folia API
  (`Bukkit.getGlobalRegionScheduler()`, entity/region/async schedulers).
- Target server: Paper/Folia **26.1.2** (compile API `26.1.2.build.74-stable`).
  Only this version is supported — older Minecraft versions were dropped and
  NightCore's multi-version `Version` checks were removed entirely.
- Dependency versions live in `gradle/libs.versions.toml` (no locking —
  resolutions float; bump versions there when needed).
- Gradle features on: parallel execution, build cache, configuration cache.
