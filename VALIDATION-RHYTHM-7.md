# Awaken 7.0 — validation

`app.awaken.rpg`, version 7.0.0 / code 12, schema 5. Minimum API 26; target API 35. APK: 66,899,387 bytes. SHA-256: `2b7006e1e554958a5a47378a2026b2c1f51d0d0c10b62813841319d534985c29`. Same development certificate as delivered 6.1: `5815db4f835041e6970333bf991005d77ef422756fb776479ed5a706e1d4d93a`. v1/v2/v3 signatures verify (v1 exercised with apksigner's explicit API 23 verification range).

## Checks performed for this release

| Check | Observed result |
|---|---|
| Upgrade from the actual delivered 6.1 APK | Seeded 35 XP, custom quest, exercise goal, voice preference and data preserved |
| Core database/reward/guard/backup | 40 Android regression assertions passed |
| Daily plan and backup | 34 assertions passed: stable order IDs, protected committed goals, atomic rollback, restored answers/check-ins/targets, stale draft removal, legacy backups, no self-report exercise rewards |
| Form guides | 45 assertions passed: all twelve local files decoded by Android, expected dimensions/duration, actual pre-Start VideoView playback/time advance, no camera or inference, no XP/evidence, playback stops on leaving |
| First-run setup | 24 assertions passed: real first-run launcher entry, exact question count and branch conditions, max-three selection, recreation/draft retention, student-only study, visible footer, save and draft cleanup |
| Small screen / larger text | A further 24 setup and 15 Home visibility assertions passed at 360×640dp and 1.3× system font scale |
| Single installed-app collection | 21 assertions passed with 56 installed entries: whole sphere, no pages or categories, drag projection, full grid/search beyond the old page boundary and app focus |
| Native navigation | 66 assertions passed across Home, complete-app search, Quests, Profile, saved XP and Settings |
| Actual back camera and bundled inference | 9 assertions passed, including visible guide before Start, guide stopped/hidden on Start, real Camera2 frames/inference, latency status, camera/overlay cleanup on leaving, no fake scene XP |
| Actual front camera and bundled inference | The same 9 assertions passed on retry; initial driver failure is described below |
| Offline universal packaging | All 45 previous native-runtime/model/audio ZIP members match delivered 6.1; four ABI runtimes, four models and 33 Ogg files retained. Twelve MP4 guides are stored uncompressed; license/credits and reference questionnaire are in the APK. No internet, network-state or microphone permission |

Four touch-driven external launches passed (two dock, two full-drawer searches); hardware Home returned to Awaken each time. A fifth external launch with motion enabled also passed. All fifteen final native captures were inspected: quote Home, Today, complete-app sphere/grid, app focus, Quests, Profile, Settings, daily plan, three setup steps, two exercise guides and the actual camera. The initial black captures were replaced after waiting for native drawing. Evidence files are under `validation/routine/`. Older release reports and screenshots are retained as clearly named history.

## Camera evidence and limits

The new trainer UI was tested with real Android Camera2 input and the bundled neural model on both emulated camera directions. Start stops the exercise demonstration before camera use; no demonstration is fed to inference. Backgrounding closes the camera and clears the overlay. The old emulated scene did not perform a valid exercise and received no XP.

The first front-camera attempt failed in the Android emulator HAL: `EmulatedCamera_FakeCamera3` timed out waiting for its in-flight queue, then `process_capture_request` failed. The app paused with error 4 and awarded no progress. After the back-camera pass, a fresh front attempt passed. This initial failure is retained in camera-transition-lifecycle.txt rather than hidden. The final back/front evidence is camera-transition-back.txt and camera-transition-front-retry.txt.

**This is not a physical-device speed or exercise-accuracy pass.** Software-only CPU emulation took 32,492 ms for a back-camera inference and 32,391 ms for a front-camera inference. Both delayed results were marked stale and credited no time. Physical ARM/ColorOS latency, orientation, thermals, frame pacing, battery and accuracy across people remain unmeasured. The retained rules cover selected observable 2D errors; they cannot prove identity, honesty, video-replay resistance, clinical safety or all technique. There are twelve exercise measurement modes and two object/presence modes; 876 reference entries are not 876 trained recognizers.

The six measurement/runtime source files recorded in packaging.json were compared byte-for-byte to delivered 6.1 and are unchanged: LocalVision, LocalMotion, CoachPolicy, LocalTask, TrainerRules and OfflineRuntime. AiTrainerActivity changed to manage guide playback, and Store changed to add the recurring plan. Historical native model/rule/audio and recorded-motion checks for the unchanged engine remain under validation/citadel; they are not claimed as fresh population or phone benchmarks.

## Test conditions and corrections

Disposable Android 9/API 28 x86_64 AOSP emulator, 432×960px at density 180, two software-translated CPU cores, no KVM, SwiftShader graphics. Compact checks override display size/density/font scale temporarily and restore them. Public installed app aliases and explicit local profile/plan fixtures are used for testing; no user's physical phone or private app data was accessed.

The first setup footer assertion ran before Android performed the new layout. Waiting for the layout left the full-visibility assertion unchanged and it passed. Early screenshot captures ran before the first frame and showed black content. Capture now waits for a laid-out focused window and idle draw; the repeated daily-plan and exercise-guide captures show their actual content. No production change was required for that capture-timing issue. No functional assertion was weakened.

Ordinary routine check-ins are explicitly self reported. They cannot create camera receipts, exercise XP or camera-linked app completion. Saved answers can be deleted separately from the plan. Android still owns the lock screen, notification shade, permissions and other apps. Quest Guard retains voluntary enablement, essential-app exclusions and emergency release.

## Reproduce

Build with `bash build.sh` and `bash tests/android/build-tests.sh`. The SDK requirement is Android 35/build-tools 35.0.0 with Java 17. The twelve videos are prebuilt; optional regeneration uses tools/rebuild_exercise_guides.py with Pillow/ffmpeg and no network.

For disposable emulator QA use tests/device_runner.py with AWAKEN_QA_DIR and AWAKEN_QA_AVD, and unused three-digit AWAKEN_QA_SEQUENCE ranges. tests/routine_device_checks.py begins by installing the previous APK and is intended only for a fresh emulator. Individual instrumentation suites are registered in tests/android/AndroidManifest.xml. tests/launcher_device_flow.py verifies real external launches and hardware Home returns using the public test APK built by tests/launchprobe/build.sh. The capture tools are native Android tests, not web previews.
