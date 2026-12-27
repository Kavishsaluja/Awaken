<p align="center">
  <img src="branding/awaken-lockup.png" alt="Awaken" width="520">
</p>

<p align="center">
  <strong>A native, offline, monochrome Android Home launcher with daily quests, on-device AI exercise tracking, a voluntary app guard, and guided setup.</strong>
</p>

<p align="center">
  <code>app.awaken.rpg</code> · <strong>v10.2.0</strong> (code 21) · Android 8.0+ (API 26–35) · MIT License
</p>

---

## Screenshots

| Home (Sanctuary) | Apps Drawer (Orbit) | Quests | Lock Scene |
| :---: | :---: | :---: | :---: |
| <img src="validation/anime101/screens/home.png" width="210" alt="Home"> | <img src="validation/sentinel102/screens/drawer-orbit.png" width="210" alt="Orbit App Drawer"> | <img src="validation/anime101/screens/quests.png" width="210" alt="Quests"> | <img src="validation/sentinel102/screens/lock-scene-private.png" width="210" alt="Lock Scene"> |

---

## Key Features

- **Monochrome Home Launcher:** Pure OLED `#000000` / `#FFFFFF` native UI with swipeable **Sanctuary** and **Today** panes, 4-app dock, Rajdhani display typography, and optional manga/anime styling (`Settings → Experience → Anime elements`).
- **Kinetic App Drawer:** Continuous single-grid app vault with search and selectable **Orbit**, **Wobble**, or **Still** icon motion. Motion settles automatically and honors reduced-motion and battery saver settings.
- **Mandatory 7-Step Spotlight Setup:** A dark-scrim spotlight overlay with animated pointer arrows (`SetupCoach` / `SpotlightOverlayView`) guides first-time setup without bypassing required steps:
  1. **Daily Plan** — name, path, wake/sleep/water, and starting exercises (`RoutineSetupActivity`)
  2. **Default Home** — Android Home role selector
  3. **App Rules (Quest Guard)** — link a favourite app to a quest (auto-skipped if no quests/eligible apps)
  4. **Lock Screen** — apply monochrome artwork to Android's lock screen (falls back to scene preview if OS restricts wallpaper)
  5. **Offline AI & Voice** — pick `Fast`/`Detailed` tracking, configure bundled voice coach with live audio preview, and run the on-device SHA-256 + inference self-check (`LocalEngineActivity`)
  6. **App Drawer Motion** — pick `Orbit`, `Wobble`, or `Still`
  7. **Visual Tutorial** — 6-slide low-text walkthrough with custom monochrome manga illustrations (`TutorialActivity`)
- **6-Slide Visual Tutorial:** Re-open any time from the `?` button on Home or `Settings → Home → Quick tutorial`. Uses bundled AI-generated monochrome illustrations and glyph icons (`assets/notices/Tutorial-Assets.txt`).
- **On-Device AI Trainer & Voice Coach:** Bundled BlazePose Lite/Full (Android 9+), MoveNet Lightning (Android 8), and SSD MobileNet object detection via MediaPipe + LiteRT CPU runtimes—zero API keys, zero downloads, zero internet permission. Includes 12 camera exercise modes, 28 pre-rendered offline voice clips, bundled exercise guides, and self-logged sets/timers.
- **Voluntary Quest Guard:** Link selected apps to unfinished quests. Optional Android Accessibility service enforces locks outside Awaken, with essential apps always accessible and a 15-minute emergency release.
- **Lock Scene & Android Lock Wallpaper:** Live stacked clock, monochrome hunter artwork, swipe-to-unlock handoff to Android Keyguard (Android retains PIN/pattern/biometrics), optional Quick Settings tile, and real `FLAG_LOCK` wallpaper export.
- **Local Progress & Backups:** XP, ranks, streak, weekly chart, achievements, journal, and JSON export/restore stored strictly on-device.

---

## Privacy & Platform Notes

- **100% offline:** No `INTERNET` permission, no accounts, no analytics, no cloud AI, and no runtime downloads.
- **Android retains security:** Awaken's lock scene is decorative; Android handles actual PIN, pattern, and biometric unlock.
- **Voluntary guard & honest metrics:** Quest Guard is opt-in and can be paused or released at any time. Camera form scores are geometric estimates from 2D landmarks, not clinical assessments.
- **Permissions declared:** `VIBRATE`, `SET_WALLPAPER`, `CAMERA`, `POST_NOTIFICATIONS`, `RECEIVE_BOOT_COMPLETED` (plus optional user-enabled AccessibilityService for Quest Guard).

---

## Build from Source

No Gradle or Maven downloads required—all Java/native dependencies, models, media, and fonts are bundled.

### Prerequisites
- **Java 17** (JDK)
- **Android SDK** `platforms;android-35` and `build-tools;35.0.0`
- `bash` and `zip` (on Windows, WSL Ubuntu works smoothly)

### Build
```bash
export ANDROID_SDK_ROOT=/path/to/android-sdk
bash build.sh
```

Output: `out/Awaken.apk` (aligned and verified with `zipalign` + `apksigner`).

### Signing
Signing keys are **not** committed to this repository. By default, `build.sh` generates a local development keystore at `build/local-signing.jks`. To sign releases/updates with your own keystore:

```bash
export AWAKEN_KEYSTORE=/path/to/your-release.jks
export AWAKEN_KEY_ALIAS=your_alias
export AWAKEN_STORE_PASS=your_store_password
export AWAKEN_KEY_PASS=your_key_password
bash build.sh
```

---

## Project Layout

```text
app/src/main/
  java/app/awaken/rpg/   # Native Java 8 Android launcher, AI trainer, setup coach & tutorial
  assets/                # Bundled models, fonts, exercise catalogue & notices
  res/                   # Monochrome drawables, tutorial art, raw audio & demo videos
branding/                # Awaken SVG/PNG brand lockups & marks
tests/                   # Host unit tests & Android instrumentation checks
third_party/             # Bundled LiteRT, MediaPipe, exercise demos & license texts
tools/ scripts/          # Asset generation & verification utilities
build.sh                 # Standalone SDK build script (aapt2 -> javac -> d8 -> zipalign -> apksigner)
```

---

## Licenses & Credits

- **Original Awaken source:** [MIT License](LICENSE).
- **Exercise illustrations & demos:** CC BY-SA 4.0 — see `third_party/exercise-demos/` and [EXERCISE-GUIDES-7.md](EXERCISE-GUIDES-7.md).
- **Models, runtimes, voice & fonts:** Apache 2.0, BSD 3-Clause, Unlicense, CC0, and SIL OFL 1.1 — see [OFFLINE-ASSETS.md](OFFLINE-ASSETS.md), [Anime-Asset-Sources.md](Anime-Asset-Sources.md), and [app/src/main/assets/notices/Tutorial-Assets.txt](app/src/main/assets/notices/Tutorial-Assets.txt).

See [CONTRIBUTING.md](CONTRIBUTING.md) and [SECURITY.md](SECURITY.md) for guidelines. Historical release notes live in [RELEASE-10.2.md](RELEASE-10.2.md) and earlier `RELEASE-*.md` files.
