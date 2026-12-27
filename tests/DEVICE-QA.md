# Current QA — Awaken 9.1 System Motion

The final 9.1 APK passed all 25 `MotionGuardChecks` assertions on a disposable Android 30 x86_64 software emulator at 432×960/180 dpi. These cover a real unfinished quest, no external launch on denial, bounded sound and visual playback, repeat-attempt deduplication, full-drawer return, cancellation on Back/background, mute and reduced motion, dialog themes, and actual external-app launch after quest completion. Six host timing assertions also passed. `MotionPreview` passed 41 native View timeline renders; its preview does not measure hardware frame pacing. The test fixtures use public Probe Alpha data and are not included in the production APK.

The native grid cancellation regression is covered by checking that reduced motion retains a non-null zero-duration layout controller during traversal. Initial failure transcripts remain under `validation/motion91` beside the passing results. Camera, storage and exercise-counting engines are unchanged from 9.0. See `VALIDATION.md` for exact scope and remaining hardware limits.

## Previous QA — Awaken 9.0 Black Crown

Use a disposable emulator only. `monochrome_device_checks.py` installs the delivered 8.0 baseline, seeds local data, updates to 9.0 and checks XP, goals, plan, profile, unfinished draft, mute and reduced motion. `MonochromeUpgrade` also checks schema 5 → 6: historical receipts survive with no invented form score. The earlier versioned drivers remain historical.

`QuickSetupChecks` verifies the three-screen path, actual name/path/water controls, recreation, fixed save action, persisted plan and cleared draft. `SetupUiChecks` verifies the optional detailed profile and branching. `MonochromeChecks` loads 166 current-profile launchable entries, checks real grid target rectangles for overlap, reaches the last fixture through search, prevents the old sphere preference from re-enabling it, and exercises the custom black access gate, linked trainer and emergency release. The gate never starts the camera by itself.

`FormStorageChecks` runs a recognizable lower-score cycle through the real database transaction and checks one reward, persisted form estimate and duplicate prevention. The host LocalMotionTest, MotionFeedbackTest and AccessibleMotionTest check temporal rules, measured feedback and imperfect-cycle handling. These are deterministic geometric fixtures, not a population form-accuracy study.

`ModelBufferChecks` passes changing blank/person/blank images to the actual bundled model to check fresh input, caller ownership and pooled allocations. `LocalUiChecks` uses real Camera2 frames and bundled inference, then checks camera shutdown, skeleton clearing and no fake XP after leaving. `PreviewChecks` decodes every bundled clip and checks actual advancing playback, camera-off boundaries and full-guide navigation. Software CPU emulation requires bounded polling for asynchronous playback, rather than assuming it has advanced after a fixed short sleep.

`SanctuaryUiChecks` injects Android touchscreen pointer events from its worker and re-reads the current native pager. It does not dispatch a fake event sequence directly to an old child View. `SystemExperienceChecks` verifies actual credential/progression data, bounded card layout, Fractured Seal states, hidden/reduced-motion behavior, committed-XP receipts, rank thresholds, lifecycle cancellation and local cue decoding. `LauncherTouchChecks` injects real touchscreen events, checks the resumed external components and returns through Android’s global Home action. It follows the Activity Android actually resumes, including separate HOME task instances. It covers two dock, two vault and one motion-enabled launch. The older ADB drivers remain available; an ADB input startup timeout in this emulator is recorded separately.

`monochrome_capture.py` and `MonochromeCapture` capture native screens using public disposable fixtures. No generated UI mockup, probe APK, test imagery or instrumentation hook is included in the production APK. Screenshot values are not user progress. Current evidence is under `validation/monochrome9`; `VALIDATION.md` records which checks actually passed and the remaining physical-device limits.

The device runner uses Android 28 x86_64 software emulation at 432×960/180 dpi. Compact checks use 360×640/160 dpi and font scale 1.3. New emulator releases may require `ANDROID_I_WANT_MY_TCG=yes`. Do not weaken frame-age or counting rules to accommodate slow emulation. If an observed Android System UI ANR obscures a test, record it and locate its actual controls in a fresh hierarchy. `FrameworkResume` selects Close app only on an observed, named System UI ANR to restart that disposable framework process; the earlier Wait attempt is retained in the evidence. It never dismisses an Awaken error. Do not suppress error dialogs globally.

The earlier notes below describe historical releases and do not establish current model accuracy or physical ColorOS compatibility.

---

# Device QA — Awaken System 3.0

Use disposable Android emulators. Regression fixtures delete the test database and alter test preferences. Never run these fixtures against a phone with progress to retain. No test APK, synthetic image fixture or instrumentation hook is embedded in the production APK.

## Automated checks

Build production with ./build.sh, then compile tests with tests/android/build-tests.sh. The latter uses the freshly generated build/app-classes.jar. The native test manifest targets app.awaken.rpg and the test APK is signed with the same development certificate.

- UpgradeSeed runs against the delivered 2.0.1 APK to create known XP. Update to the 3.0 APK, then run UpgradeCheck to verify schema 1 → 2 and preserved XP.
- Regression runs 40 native database, reward, backup and guard-policy integration checks.
- CameraRegression uses synthetic JPEG fixtures to exercise evidence persistence, target progression, stale-session rejection, duplicate prevention, restore/privacy and retention. These are database tests, not camera-hardware claims.
- AssetsRegression loads both actual embedded typefaces, all license notices, all four sprites and decodes all five audio clips.
- CameraUiFlow opens the actual private camera activity through signed instrumentation, exercises real Camera2 preview/capture, waits a real observation interval, saves a fresh JPEG and checks exactly one reward. A separate earlier partial run checked foreground exit/reset. Grant CAMERA on the disposable test emulator before running it; this fixture does not test Android's permission dialog. It uses bounded activity monitors, without camera-window readbacks, production test hooks or timer shortcuts.

Run each with adb shell am instrument -w app.awaken.tests/.<ClassName>. Native instrumentation emits PASS/FAILED output; adb process exit status alone is insufficient. Review validation/ for what actually completed.

## Emulator limitations

The software-only Android 26 image repeatedly froze/crashed in com.android.systemui, including a NavigationBarFragment/keyguard null pointer. Initial permission-dialog automation was blocked and an initial camera driver timed out. This is recorded as an unsuccessful test, not a passing camera walkthrough. The disposable emulator's lock screen was disabled/dismissed before the final driver. A temporary global hide_error_dialogs setting and density configuration change were also tried to clear framework dialogs; these changes are emulator setup only. The delivered APK never changes those settings.

Android 16/CPH2731 hardware was not available. OEM camera behavior, privacy toggles and background/accessibility restrictions require real-device checks. Verify both front/back cameras, denial/revocation, the foreground indicator, orientation, an interrupted session, a complete JPEG save, numeric targets, linked-app release, undo/re-lock and local evidence deletion on the phone. Camera evidence is not semantic AI task recognition or reliable cheat detection.

The earlier 2.0 HOME/drawer/gate walkthrough and its limits remain in validation/history-2.0/ and validation/2.0-validation-history.md.


## 3.2 five-screen reference checks

ReferenceUiChecks uses actual native activities, view visibility/measurement and dispatched clicks. It loads installed apps and establishes four available dock fixtures; verifies Home level/action, drawer search/filters, quest filters, profile actual XP/stats and settings navigation. Passed 81 checks at 384×853 dp/font 1.0 and 320×568 dp/font 1.3. It mutes motion/sound only in the disposable emulator. Screenshots are captured with normal activity starts after instrumentation exits.
