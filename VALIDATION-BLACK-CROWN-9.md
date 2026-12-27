# Awaken 9.0 Black Crown — release validation

Package `app.awaken.rpg`, 9.0.0/code 14, min API 26, target API 35. Native checks use a disposable Android 28 x86_64 software emulator at 432×960/180 dpi. Current transcripts and native screenshots are under `validation/monochrome9`; older versioned evidence is historical.

| Check | Result / evidence |
|---|---|
| Update from delivered 8.0/code 13 | XP, goals, profile, plan, unfinished draft, mute and reduced motion retained; existing session receipts migrate to schema 6 with form score -1 (unscored), not an invented percentage; three upgrade transcripts |
| Database / reward / backup / guard integration | 40 passed, `database.txt` |
| Daily plan / transaction / backup / honest check-in boundaries | 34 passed, `daily-plan.txt` |
| Lower-score recognizable cycle, real completion transaction, persisted estimate, duplicate rejection | 8 passed, `form-transactions.txt` |
| Temporal counting, feedback, new modes, accessible cycles, stale/missing observations | 60 + 43 + 13 host assertions passed, `host-motion.txt` |
| Three-screen setup, actual controls, recreation, save and draft handling | 18 passed, `quick-setup.txt` |
| Optional detailed profile, branches, draft recreation and save | 24 passed, `optional-profile.txt` |
| 166 launchable entries, visible-only cells, pairwise target nonoverlap, last-fixture search, custom gate, linked trainer and emergency release | 207 passed, `vault-and-gate.txt` |
| Twelve bundled guides, Android decode, actual advancing playback, full guide, camera off and no reward | 48 passed, `previews.txt` |
| Actual bundled pose model with changing blank/person/blank input, caller ownership, fresh responses and one pooled allocation | 5 passed; 17 confident human joints, `model-buffer.txt` |
| Native Home, search, quest filters, Profile/Settings navigation | 66 passed, `navigation.txt` |
| Real touchscreen Home/Today gestures, local data and accessibility traversal | 26 passed, `home-gestures.txt`; out-of-process swipe also confirmed |
| Actual progression/credential, Fractured Seal states, rewards, lifecycle and audio decode | 34 passed, `system-experience.txt` |
| Actual external app opening as default Home | 24 checks passed: two dock, two vault and one motion-enabled launch; each external component resumed and Android global Home returned to Awaken; `default-home-launches.txt` |
| Three-screen setup at 360×640/160 dpi with 1.3× system text | 18 passed, `compact-quick-setup.txt` |

## Package and offline boundary

`tools/verify_system_release.py` compares the package with delivered 8.0. Forty-seven runtime, model and voice/UI sound members are byte-identical. Twelve licensed guide videos intentionally have a monochrome palette. All four vision models and twelve MP4 guides are stored uncompressed. Four ABI runtimes ship together; ARM64 LOAD segments retain 16 KB alignment. DailyPlan, Rules, TrainerRules and OfflineRuntime sources retain their previous implementation; counting, feedback, vision buffer handling and receipt storage changed for this request.

The APK verifies with JAR/v1, v2 and v3 signatures and the existing certificate `5815db4f835041e6970333bf991005d77ef422756fb776479ed5a706e1d4d93a`. Final size, SHA-256, model hashes, permissions, signature, alignment and source comparison are recorded in `packaging.json`, `APK-SHA256.txt`, `manifest.txt`, `permissions.txt`, `signature.txt`, `native-alignment.json` and `engine-source-comparison.json`.

There is no INTERNET, ACCESS_NETWORK_STATE or RECORD_AUDIO permission. No model, voice or exercise-media download is required after installation. SDK/Java are build prerequisites. No probe APK, synthetic inference photograph or instrumentation hook is included in production. The build publishes its signed APK atomically so a reader cannot receive a partially replaced file.


## Live camera and compact-screen verification limits

The actual pose-model blank/person/blank check passed, including 17 confident human joints, changing input, caller ownership and one pooled allocation. The host geometric tests and the real database form/reward transaction also passed. These do not substitute for a physical exercise-form accuracy trial.

The live Camera2 walkthrough did **not** complete its inference/lifecycle assertions. Camera2 opened, SurfaceTexture frames arrived and bundled BlazePose Lite initialized, but an observed Android System UI ANR obscured the resized emulator. The first run paused awaiting a focused fresh preview; during recovery the next run received an Activity interruption and correctly closed observation. Both transcripts are retained. This release does not claim a passing new live-camera walkthrough or a measured physical-phone frame rate.

The compact three-screen setup passed 18 checks at 360×640/160 dpi and 1.3× text. Compact Home verification was interrupted by the same System UI failure. Its diagnostic showed the brand fully within measured bounds (204×21 with a 21-pixel visible rectangle), while the Activity lacked window focus. The accompanying native screenshot shows the System UI error dialog. This is an incomplete compact Home test, not a passing visibility result.

Recovery used actual controls from a fresh native accessibility hierarchy on the **named System UI** dialog: first Wait, then Close app to restart the disposable emulator's System UI process. The system process then crashed during native capture (`native-captures-system-crash.txt`); only partial new captures were produced. Further emulator retries were stopped. No Awaken error was dismissed and no global error-suppression setting or production threshold was changed. The recovery helper exists only in the separate test APK.

## Counting and form estimates

A stable recognizable cycle can count with imperfect alignment or reduced range. The form estimate is separate from eligibility and never gates XP by percentage. Missing/malformed required joints, stale timestamps, gaps, ambiguous positions and incomplete cycles still pause or reject progress. Form scores are bounded geometric heuristics, not model confidence, clinical accuracy, a diagnosis or proof of safe technique. Presence modes remain unscored. Old receipts preserve their values and become unscored on migration.

The scope remains 12 named exercise modes and 2 object/gesture modes. The 876 reference entries are a catalogue, not an all-exercise classifier. The camera cannot prove identity, honesty, swallowing, reading comprehension, actual sleep, private routine completion, every technique fault or resistance to replay.

## Emulator observations and physical limits

Ordinary first launch routed to the new quick setup; the slow software emulator exceeded Android's initial launch wait and was then checked for the actual resumed activity. An old `com.android.systemui` FinalizerWatchdog crash is retained in the diagnostic. No Awaken AndroidRuntime fatal was present in that diagnostic.

The initial guide test decoded all twelve clips and reported active playback, but a fixed 700 ms sample did not show a changed position. The retry polls for actual changed playback time for up to 20 seconds and passed all 48 original checks. The failed short-wait transcript is retained. No production frame-age, confidence or movement threshold was weakened for emulation.

This environment does not establish physical ColorOS/Android 16 compatibility, population exercise-form accuracy, physical-phone latency, frame pacing, battery consumption or thermal stability. Android owns system settings, the lock screen, notification shade and permission selectors. Quest Guard remains voluntary, can be disabled, and may be stopped by Android.

## Visual fixtures

Native screenshots use public disposable fixtures and actual Android Views. They are not generated UI mockups or the user's private app screenshots. The density and gate shots use public launch aliases to exceed the reported 142 entries. A reward shot, when present, uses a committed QA event to cross a real rank threshold; it is not user progress. Exercise demonstrations never supply inference frames or exercise evidence. Original generated Threshold artwork is an app asset; the interface itself is native code.
