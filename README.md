# AuramOrigins

AuramOrigins owns Zero, origin selection, reset, spawn preparation, personal quests, travel rules, starter equipment and guide access.

Install `AuramOrigins-1.0.0.jar` on both sides with AuramCore 1.0.442 or later, AuramProgression and AuramInterface 1.x. Older releases of Core already include this functionality. The [Origins API](docs/ORIGINS_API.md) keeps the `art.arcane.auram.origin` package, existing events and `auram:` IDs. Core calls `registerLoot` with its shared registry, `connect` before progression networking, and `registerQuests` after Adapt setup. Author guides in `src/main/resources/auram/journal-guides.json`. Resolve skills through AuramProgression rather than importing a content pack.

Build for Minecraft 1.20.1 and Forge 47.4.10 with Java 17 and `./gradlew clean build --no-daemon`. Publish the reobfuscated `AuramOrigins-<version>.jar` from `build/libs`, not a development or slim jar. Set `mod_version` in `gradle.properties` for later releases.
