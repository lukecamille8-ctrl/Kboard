# Kboard customization guide

Kboard is a standalone fork of FlorisBoard. Keep the upstream project structure recognizable while making changes in this repository.

## Fork identity

- App label: **Kboard**
- Application ID: `io.github.lukecamille8ctrl.kboard`
- Debug application ID: `io.github.lukecamille8ctrl.kboard.debug`
- Gradle root project: `Kboard`

The Kotlin namespace remains `dev.patrickgold.florisboard` in this first identity pass. Changing it requires a coordinated package, manifest, resource, and generated-code migration, so it should be done as a separate tested change.

## Build and test

Use JDK 17 and the Android SDK expected by the project:

```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

The debug APK is produced at `app/build/outputs/apk/debug/app-debug.apk`.

## Main customization areas

- **Input handling and keyboard behavior:** `app/src/main/kotlin/dev/patrickgold/florisboard/ime/`
- **Settings and onboarding screens:** `app/src/main/kotlin/dev/patrickgold/florisboard/app/`
- **Keyboard layouts:** `app/src/main/assets/ime/keyboard/`
- **Themes and extension bundles:** `app/src/main/assets/extensions/`
- **App name and UI strings:** `app/src/main/res/values/strings.xml`
- **IME declaration and Android integration:** `app/src/main/AndroidManifest.xml`

For visual customization, start with bundled layout and theme assets. For behavioral changes, trace the corresponding IME flow and update/add tests alongside the implementation.

## Maintaining your fork

1. Commit one coherent customization at a time.
2. Keep original copyright and license notices in source files.
3. Review upstream changes before syncing; don't blindly overwrite customized files.
4. Run the Android build and relevant tests before relying on a change.
5. Keep AI-assisted modifications in this fork. The upstream `AI_POLICY.md` prohibits AI-generated code and AI-authored contributions to the official FlorisBoard project.

## Provenance

Kboard began as a GitHub fork of [florisboard/florisboard](https://github.com/florisboard/florisboard), based on upstream commit `5e84280e09eae7156f20bca74e5c7e84c5b34053`. The upstream Apache 2.0 license remains in [LICENSE](LICENSE).


## Kboard theme presets

Kboard ships two original keyboard themes in
`app/src/main/assets/extensions/io.github.lukecamille8ctrl.kboard.themes/`:

- **Kboard Light** — soft slate surfaces, teal action keys, and warm amber accents.
- **Kboard Midnight** — deep navy surfaces with bright teal actions and amber highlights.

New installations use these themes automatically: Light in day mode and Midnight in night mode.
Existing installations keep any theme preference they have already saved. You can switch either
preset in **Settings → Theme → Day theme / Night theme**. The theme files are full Snygg
stylesheets, so key colors, pressed states, popups, and smartbar surfaces stay coordinated.


## Default typing layout

Fresh installations show a dedicated number row above the QWERTY keys. This keeps digits
available without switching layers. The setting remains optional: open **Settings → Keyboard**
and turn off **Number row** to reclaim vertical space.
