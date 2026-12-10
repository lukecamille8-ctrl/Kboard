# Kboard

**A personal Android keyboard built on FlorisBoard.**

Kboard is an independently maintained keyboard project based on [FlorisBoard](https://github.com/florisboard/florisboard), an open-source Android input method. This repository is your workspace for changing the keyboard's identity, behavior, layouts, themes, and features.

> Kboard is an unofficial fork. It is not affiliated with or endorsed by the FlorisBoard contributors. Original copyright notices and the Apache 2.0 license are retained.

## Build Kboard

### Requirements
- Android Studio with Android SDK
- JDK 17
- The Gradle wrapper included in this repository

### Build a debug APK
From the repository root:

```bash
./gradlew assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`

The debug build uses a distinct application ID (`io.github.lukecamille8ctrl.kboard.debug`) so it can coexist with an official FlorisBoard installation.

## Where to customize

| Area | Starting point |
| --- | --- |
| App identity and package ID | `app/build.gradle.kts`, `app/src/main/res/values/strings.xml` |
| Keyboard and input-method behavior | `app/src/main/kotlin/dev/patrickgold/florisboard/ime/` |
| Settings and onboarding UI | `app/src/main/kotlin/dev/patrickgold/florisboard/app/` |
| Keyboard layouts and defaults | `app/src/main/assets/ime/keyboard/` |
| Bundled themes | `app/src/main/assets/extensions/` (includes Kboard Light and Kboard Midnight) |
| Android manifest and IME registration | `app/src/main/AndroidManifest.xml` |
| Version and Android SDK levels | `gradle.properties` |

New installations start with the Kboard Light and Kboard Midnight keyboard themes. Change them under Settings → Theme. See [CUSTOMIZATION.md](CUSTOMIZATION.md) for a practical starting guide.

## Upstream source and license

- Original project: [florisboard/florisboard](https://github.com/florisboard/florisboard)
- Fork baseline commit: `5e84280e09eae7156f20bca74e5c7e84c5b34053`
- License: [Apache License 2.0](LICENSE)

Keep upstream copyright headers and license notices in modified files and preserve required attribution when redistributing source or builds.

The upstream [AI_POLICY.md](AI_POLICY.md) governs contributions proposed to the official FlorisBoard project. Do not submit AI-generated code or AI-authored contribution material upstream; keep fork-specific work clearly identified.

## Project status

This repository starts from the full FlorisBoard Android app and Gradle multi-module source. Kboard-specific changes are tracked here. Review upstream updates deliberately rather than overwriting customizations.
