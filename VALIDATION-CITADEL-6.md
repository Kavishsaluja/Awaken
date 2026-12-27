# Awaken 6.0 Citadel — validation

23 October 2026. `app.awaken.rpg`, version 6.0.0 / code 10, minimum Android 8/API 26, target API 35. APK SHA-256: `2384d8239ddec968b8524c2f103556e09635319a768f096508ea7d07917efbea`. Size: 66,017,608 bytes. The v1/v2/v3 signatures verify and the certificate matches the previous Awaken delivery.

| Check | Actual result |
|---|---|
| Update from delivered 5.0 | Passed; custom quest, configured camera objective and voice preference preserved; seeded XP remained 0 |
| Native orb / focus / grid | 26 assertions passed: real installed-app views, drag projection, idle motion, reduced motion, paging, focus actions, search, saved view choice and clearing search on return to orb |
| Native navigation | 81 checks passed across Home, app search/filters, quests, saved XP/profile, settings and visible controls |
| Compact Home | 15 visibility checks passed at 360×640dp with 1.3× system text; current quest action, search/dock and shortcuts remained accessible |
| Offline exercise archive | 6 UI checks passed: 876 installed records, 14 explicit modes, reference/mode separation and search/filter behaviour |
| Core data / rewards | 40 Android regressions passed, including exact/idempotent XP, partial targets, history, validated restore, essential-app protection and emergency release |
| Real default-Home launches | Four touch-driven external Activity resumes passed, two through dock and two through grid search; hardware Home returned to Awaken after each |
| Actual bundled neural models | 34 Android model/storage/audio assertions passed; human fixture returned 17 confident joints plus SSD person detection; blank input earned no progress |
| Native exercise endpoints and audio | 64 assertions passed: actual Android BlazePose outputs for recorded squat/push-up endpoints drove one accepted cycle each; all 26 correction clips were found and decoded |
| Live camera / lifecycle | 7 assertions passed: real Camera2 frames processed by the model, latency/counters updated, leaving the trainer closed the camera and cleared the overlay; emulator scene earned no XP |
| Temporal measurement rules | 60 pure-Java assertions passed, including full cycles, flicker, stale input, interrupted tracking, missing joints and hold timing |
| Measured feedback and added modes | 43 assertions passed for measured faults, rejection reasons, recovery, cue rearming and additional measurement profiles |
| Recorded video regression | Both bundled BlazePose model variants' frozen outputs counted five push-ups and five squats from Google's 57-frame demonstration; no rejected cycles in this narrow fixture |
| Packaging | Four model hashes match; weights are stored uncompressed; four ABI native libraries, 26 current correction clips plus 2 retained legacy clips, generated artwork and catalogue are present |
| Offline permissions | No INTERNET, network-state or microphone permission; no external model, audio or UI pack request |

Evidence is in `validation/citadel/`; earlier folders describe historical releases or intermediate investigations. The current APK uses the same checked camera/model engine for Android 9+ as the native image and live-camera tests. Earlier API 26 checks verified the bundled MoveNet compatibility path (34 native and 7 camera/lifecycle assertions); the Citadel visual redesign itself was exercised on API 28.

## Test conditions and limits

Disposable AOSP Android 9 x86_64 emulator, software CPU translation without KVM, 432×960 pixels at density 180. Compact checks override it to 360×640 at density 160 with 1.3× font scale. Screenshot letterboxing in the compact fixture is an emulator display override, not the normal phone layout. No real user's phone or camera was controlled.

The native endpoint test uses an initial recorded tracking-acquisition image, followed by recorded endpoint images. It repeats their measured outputs through a deliberately synthetic timing sequence to test the state machine. It does not claim a real-time exercise accuracy study. A cold, compressed isolated push-up image originally failed acquisition; warm acquisition and clear framing matter. The app guide now tells users to acquire the full body on hands and knees before extending into push-up position. The acceptance thresholds were not relaxed to conceal the failure.

The camera test initially failed because an emulator System UI ANR dialog covered the Activity; the focus/visibility guard withheld all inference credit. Clearing the test-device dialog allowed the same production APK to pass the live camera check. An earlier virtual-camera HAL timeout occurred while that foreground setup was blocked. Interrupted host sessions were resumed with new disposable emulator runners. These are documented test-setup failures, not counted as passing camera runs.

**Physical-device performance remains unmeasured.** Combined human-fixture pose/object inference took 26,891 ms on the unaccelerated emulator, and one live frame took 37,392 ms. Those are not phone benchmarks and are not real-time speed passes. The app correctly marked delayed results stale and awarded no progress for them. ARM/ColorOS latency, camera orientation, heat, battery and frame pacing require physical-device checks.

The tests do not validate all exercise variations, every body or technique, liveness, identity, comprehension, water volume or clinical safety. The 876 exercise records are an offline text reference, not 876 trained recognisers. Twelve exercise measurement modes and two object/presence modes use explicit, fallible 2D evidence. No all-exercise accuracy or uncheatable verification guarantee is made.
