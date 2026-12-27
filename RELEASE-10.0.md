# Awaken 10.0 — Aperture

Native Android Home launcher · app.awaken.rpg · 10.0.0 / code 19 · Android 8+

Built from the approved 9.2 project. The exercise goals, local models, quest rules, daily plan, app launching and emergency release are retained. This release adds no assistant, API key, language model, network download or broad system-access permission.

## What changed

- Original Aperture A mark, SVG/PNG wordmark, adaptive icon, themed monochrome icon and Android 12+ splash.
- Rebuilt Home, Apps, Profile, Settings and Training screens. Four labelled primary destinations appear consistently. Child tools have clear back actions.
- A quiet signature backdrop drawn natively, with the previous Threshold artwork still selectable in Settings.
- Compact app action sheet: open, pin/unpin, link a quest and open Android app info.
- Real seven-day XP activity, level progress, attributes and streak in Profile. No fake weather, music playback or system-health statistics.
- Shared page, list, press, sheet and reward transitions. Brief signature reveal and reward halo settle after the event. No perpetual particle redraw loop.
- Eight original sound cues. App mute and volume, silent/vibrate mode, media volume and screen-reader tap behavior are respected. Haptics have a separate preference.
- Dedicated controls for animations, effects, sound, volume and haptics. These and the backdrop choice survive backup and restore. Disabling effects also selects the quiet denied-app warning.
- Reused app cells and one adapter during search, visible quest-lock badges, and preserved page/grid positions. Home search waits for its destination input to exist before focusing it.
- Three-step setup, exercise selection, training tools, focus tools and daily-plan screens use the updated branding and shared controls.
- Camera set completion can continue into the next set. Intermediate sets no longer need an XP reward dialog. Full quest and level rewards retain their animated receipt.
- Clock follows the phone's 12/24-hour setting.

The 888 installed exercise choices remain available, with twelve explicitly supported camera exercise modes. Other catalogue entries retain honest foreground timers or self logs. Form scores are estimates, not clinical accuracy.

## Research and assets

`Awaken-10-Research.md` records the source-backed product decisions and limitations. `branding/` contains original masters and PNG exports. `scripts/create-brand.py` and `scripts/create-sonic-identity.py` reproduce the generated vector and audio assets. These scripts are optional; committed assets are already included for building the APK.

## Build

Use Java 17, Android SDK platform 35 and build tools 35.0.0. Set `ANDROID_SDK_ROOT`, then run:

```sh
bash build.sh
```

Output: `out/Awaken.apk`. The existing signing identity is retained for updates over 9.2. No Gradle or post-install model download is required.

Host checks: `bash tests/run-unit-tests.sh`. Native instrumentation: build with `bash tests/android/build-tests.sh`, install both APKs on a disposable test device and select a named instrumentation from `tests/android/AndroidManifest.xml`.

Current release evidence is in `validation/professional10/`. Earlier validation folders describe their own releases.
