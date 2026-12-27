# Awaken 6.1 Sanctuary — validation

`app.awaken.rpg`, version 6.1.0 / code 11; Android 8/API 26 minimum, target API 35. APK: 66,025,800 bytes. SHA-256: `a1b714963f368b049f9d31d0ecb32fd36fdc842511e55576e3a74b05dc34fd66`. The v1/v2/v3 signatures verify; the certificate matches the delivered Awaken 6.0.

| Check | Observed result |
|---|---|
| Update from delivered 6.0 | Preserved 35 XP of seeded test data, custom quest, configured camera objective, voice preference and local schema |
| Native constellation / focus / grid | 28 assertions passed: horizontal projection and vertical pitch, laid-out native app tiles, paging, app focus/actions, idle motion, reduced motion, search and saved grid choice |
| Sanctuary / Today | 25 assertions passed: actual horizontal gestures, accessible page buttons, local XP and quest totals, offscreen accessibility exclusion, independent vertical scrolling, Back and visible next-order action |
| Native navigation | 81 assertions passed across Home, search/filters, Quests, Profile, actual XP and Settings |
| Compact / enlarged text | 15 visibility plus 25 home-page assertions passed at 360×640dp and 1.3× font scale |
| Core data / rewards / backup | 40 Android assertions passed, including exact/idempotent XP, partial targets, validated restore, essential-app protection and emergency release |
| Default Home app launches | Four touch-driven external Activity resumes passed: two from dock and two through drawer search; hardware Home returned to Awaken each time |
| Launch with motion enabled | A further touch-driven dock launch resumed external Probe Beta and hardware Home returned to Awaken; the native animation request path was exercised |
| Native screen inspection | Actual Sanctuary, Today, constellation, grid, focused app, Quests, Profile, Settings and compact Home captures reviewed |
| Offline package | Four model hashes match 6.0; weights stored uncompressed; four ABI runtimes and all 33 Ogg assets match the previous APK; no internet, network-state or microphone permission |

Evidence is in `validation/sanctuary/`. The screenshot fixtures use actual installed AOSP apps, actual local quest data and a fixed public test profile. Continuous motion is disabled during still captures. They are native captures, not rendered UI mockups.

## Camera engine retained from 6.0

The seven key camera/measurement source files listed in packaging.json, all neural weights, native runtime libraries and audio assets were compared byte-for-byte with the delivered 6.0 source/APK. They are unchanged. The 6.0 evidence remains in `validation/citadel/` and `VALIDATION-CITADEL-6.md`: 34 native model/storage/audio, 64 measured endpoint/audio, and 7 live-camera/lifecycle assertions passed. Those expensive inference checks were not repeated for this launcher UI update. The pure-Java temporal/feedback and narrow recorded-video regressions remain historical evidence for the unchanged engine, not new device or population accuracy measurements.

The installed scope remains 12 exercise measurement modes and two object/presence modes. The 876 reference records are not trained recognition modes. No additional exercise, truth/liveness, reading-comprehension, swallowing or water-volume verification is claimed.

## Conditions, fixes and limits

Testing used a disposable Android 9 x86_64 AOSP emulator with software CPU translation, no KVM, 432×960 pixels at density 180. The compact fixture overrides size/density and text scale; its screenshot letterboxing comes from that emulator override. No real user's phone was controlled.

An initial emulator System UI ANR obscured the launcher and was cleared using that dialog's Wait control. A later genuine gesture check found that the movement cancelling a child icon press was not yet applied to rotation; both sphere and home-page interception now apply that first movement. A first external-launch run could not obtain an idle hierarchy while the hidden dashboard refreshed its countdown every second. Home now updates clock text only when it changes, updates the dashboard only when visible, and displays its reset/deadline countdown in minutes. The final external touch runs and screen captures completed after this change. Android 9 UiAutomator also returned a null root on an uncompressed traversal after a Home return; the harness uses fresh compressed hierarchies for actionable nodes and resumes the two unfinished drawer cases without repeating the completed dock checks. External Activity and Home-return assertions were not relaxed.

Sphere geometry and orb shaders reuse frame data instead of constructing hundreds of temporary coordinate arrays and gradients every frame. Motion respects app preference, system animator scale and power saver; the native idle/reduced-motion tests verify the projected position changes/stops. They do not establish physical-device FPS, battery use or smoothness.

**Physical ARM/ColorOS performance remains unmeasured.** The previous unaccelerated inference examples took 26,891 ms for combined human pose/object detection and 37,392 ms for a live frame; those are not phone benchmarks or real-time speed passes. The trainer marked delayed results stale and awarded no progress. Camera orientation, exercise accuracy across users, frame pacing, heat and battery still require real-device checks. The native transition request may be overridden by Android/ColorOS.

Awaken is a Home launcher. Android/ColorOS retains its lock screen, notification shade, permissions and other app interfaces. Quest Guard remains voluntary, with essential-app exclusions and emergency release.

## Reproduce

Build with `bash build.sh` and `bash tests/android/build-tests.sh`. Start `tests/device_runner.py` with a fresh `AWAKEN_QA_DIR` and `AWAKEN_QA_AVD=awaken-motion28`. Use separate unused three-digit `AWAKEN_QA_SEQUENCE` ranges for `tests/sanctuary_device_checks.py`, `tests/launcher_device_flow.py`, `tests/sanctuary_motion_launch.py` and `tests/sanctuary_capture.py`. Build the public launch fixtures with `bash tests/launchprobe/build.sh` first. These device tools are for a disposable emulator, not a user's phone. Historical 6.0 model tests and public fixtures are also included.
