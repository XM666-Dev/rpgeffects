# Repository Guidelines

## Project Structure & Module Organization

This is a single-module Minecraft 1.21.1 NeoForge mod targeting Java 21. Production Java code lives under `src/main/java/com/xm666/rpgeffects/`:

- `effect/` contains custom `MobEffect` implementations.
- `handler/` contains reusable effect timing and scaling calculations.
- `mixin/` contains targeted changes to Minecraft behavior.
- `RPGMobEffects.java` registers effects; `RPGEffects.java` initializes the mod and registers configuration specs.
- `RPGEffectsConfig.java` defines common gameplay settings; `RPGEffectsClientConfig.java` integrates the configuration screen.

Resources are in `src/main/resources/`. Keep Mixin declarations in `rpgeffects.mixins.json` and translations in `assets/rpgeffects/lang/`. Mod metadata is generated from `src/main/templates/`. Generated resources belong in `src/generated/resources/`; do not edit files under `build/` or `run/` as source.

## Build, Test, and Development Commands

Use the checked-in Gradle wrapper:

- `./gradlew build` (`.\gradlew.bat build` on Windows): compile, validate resources, and create the mod JAR.
- `./gradlew compileJava`: quickly verify Java and Mixin compilation.
- `./gradlew runClient`: launch a development client.
- `./gradlew runServer`: launch a dedicated development server.
- `./gradlew runGameTestServer`: execute registered NeoForge game tests.
- `./gradlew runData`: regenerate data into `src/generated/resources/`.

Use `--offline` only when the required Gradle and Minecraft artifacts are already cached.

## Coding Style & Naming Conventions

Use four-space indentation, UTF-8, and standard Java brace placement. Classes use `PascalCase`; methods, fields, and registry IDs use `camelCase`, `UPPER_SNAKE_CASE`, and `snake_case`, respectively. Name Mixins after their target (for example, `PoisonMixin`) and keep injections narrowly scoped. Put timing/scaling formulas in handlers instead of duplicating them across Mixins. Keep configurable gameplay behavior behind values in `RPGEffectsConfig`, preserving existing behavior as the default unless a change explicitly requires otherwise. Register every new Mixin in `rpgeffects.mixins.json`; client-only Mixins must use its `client` section. Add configuration screen translation keys to both `en_us.json` and `zh_cn.json`.

## Testing Guidelines

There is currently no unit-test source set or coverage threshold. At minimum, run `compileJava` and manually verify changed effects with `/effect give` in `runClient`. For configurable scaling changes, test with the option both enabled and disabled, including regeneration, poison, wither, burning, instant health, and instant damage. Test boundary levels where tick intervals reach their cap, plus unusually high amplifiers. Add NeoForge game tests under `src/test` or the appropriate game-test package when behavior can be automated.

## Commit & Pull Request Guidelines

Use short, specific imperative commit subjects, for example `Fix high-level poison scaling`. Keep commits focused. Pull requests should describe gameplay behavior, implementation risks, and verification commands, link relevant issues, and include screenshots or video when UI or visible effects change.
