# Awaken 10.2 — Sentinel

Native Android Home launcher · `app.awaken.rpg` · version 10.2.0 / code 21 · Android 8+

Install over Awaken 10.1 to preserve your quests, exercise goals, saved sets and XP. The package, signing certificate and SQLite schema 7 remain the same. The app remains offline with its existing local models and exercise guides bundled.

## Lock screen

Open the shield button on Home, or Settings → Home → Lock screen.

- Original monochrome hunter artwork, a live stacked clock, date, ARISE typography and a finite orbital-seal reveal.
- Swipe up or tap the native accessible unlock control. Android handles the actual PIN, pattern or biometric authentication. Cancelling the Android prompt keeps the device locked.
- Close the scene with × or Back to reveal the normal Android lock screen.
- Apply the same original artwork to Android’s real lock wallpaper. This works when waking the phone from other apps; Android or ColorOS controls its clock, cropping and system controls.
- Optional automatic scene when turning the screen off from Awaken Home. This is off by default. Android and ColorOS may restrict activity launches; it does not replace the lock screen over every other application.
- Optional daily quest count, off by default. Quest titles, evidence, journal content and app notifications are never displayed by this scene.
- Optional “Awaken Lock Scene” Quick Settings tile, added using Android’s normal tile editor.

The scene is a decorative Android activity, not a new security boundary or a replacement operating system. Opening it while unlocked is explicitly labelled a preview. It does not create a second PIN or bypass Android Keyguard. Pressing Power still controls the physical screen lock.

The only added permission is the normal `SET_WALLPAPER` permission. There is no new overlay, device-admin, foreground service, microphone permission or background wake loop.

## App drawer

Orbit, Wobble and Still controls sit below search. All apps remain in one continuous native grid.

- Orbit moves the icon graphics through small circular paths and adds restrained orbital line work.
- Wobble adds spring rotation and touch-responsive tilt.
- Native cell bounds and labels remain fixed. Taps open real apps, and long presses retain app actions and quest links.
- Motion responds to entry, touch and scroll, then settles after 1.6 seconds. It stops on leaving the page, hiding the window or detaching the view.
- Still, reduced motion, Android animation settings and battery saver disable the motion.
- Search, scroll position, app guard rules and the existing denied-app VFX remain available.
- Drawer mode and lock-scene preferences are included in appearance backups; old backups use private, opt-out lock-scene defaults.

## Assets and build

The hunter, typography and existing sound assets retain the provenance recorded in `Anime-Asset-Sources.md`. The new frame, orbital line work, gestures and animations are native Android code. No new media download is required.

Use Java 17, Android SDK platform 35 and build tools 35.0.0. Set `ANDROID_SDK_ROOT` if needed, then run `bash build.sh`. Output: `out/Awaken.apk`. Native packaging now selects actual `.so` libraries rather than bundling incomplete staging files.

Signing keys are excluded from the public repository. If no keystore is supplied, `build.sh` generates a local development keystore under `build/local-signing.jks`. To sign updates with your own key, set `AWAKEN_KEYSTORE`, `AWAKEN_KEY_ALIAS`, `AWAKEN_STORE_PASS`, and `AWAKEN_KEY_PASS`.

See `validation/sentinel102/VALIDATION.md` for executed checks and their limits. A physical ColorOS device is still needed to assess OEM wake behavior and animation performance.
