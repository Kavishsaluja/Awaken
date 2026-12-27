# Awaken 8.0 System — release validation

Built and exercised on 24 October 2026. Package `app.awaken.rpg`, 8.0.0/code 13, min API 26, target API 35. Native checks use a disposable Android 28 x86_64 software emulator at 432×960/180 dpi. Compact checks use 360×640/160 dpi with 1.3× system text. The current transcripts and native screens are under `validation/system8`; older folders are historical evidence.

| Check | Result / evidence |
|---|---|
| Update from delivered 7.0/code 12 | XP/schema, configured objective, profile, plan, unfinished draft, mute and reduced motion preserved; three upgrade transcripts |
| Database / reward / backup / guard integration | 40 passed, `database.txt` |
| Daily plan / transaction / backup / honest check-in boundaries | 34 passed, `daily-plan.txt` |
| Twelve bundled guide resources, Android video decoding/playback, camera off, full guide navigation | 48 passed, `previews.txt` |
| Questionnaire branching, draft recreation, save and visible fixed footer | 24 passed at normal and compact settings, `setup-ui.txt`, `compact-setup.txt` |
| One complete installed-app collection, search beyond old boundaries, sphere and grid | 21 passed with 56 installed entries including public probe aliases, `single-drawer.txt` |
| Actual orb/credential data, bounded player card, exact committed-XP receipt, genuine rank transition, no reward side effects, reduced motion, lifecycle stop, original audio decode | 34 passed, `system-experience.txt` |
| Native Home, search, quest filters, Profile/Settings navigation and visibility | 66 passed, `navigation.txt` |
| Sanctuary/Today gestures, local XP/order counts and scrolling | 25 passed, `home-gestures.txt` |
| Small-screen Home with 1.3× text | 15 passed, `compact-home.txt`; next quest action fully visible after the compact layout correction |
| Actual external app opening as default Home | Four dock/grid activity resumes and Home returns, plus one motion-enabled dock launch, `default-home-launches.txt`, `motion-launch.txt` |

These are integration and lifecycle checks, not a measurement of population exercise-form accuracy or a claim of zero bugs. Camera and package details are recorded below.

## Package continuity and offline boundary

`tools/verify_system_release.py` compares the APK with the delivered 7.0 package. Fifty-nine runtime, model, voice/UI audio and exercise-guide members are byte-identical. Store, DailyPlan, Rules, TrainerRules, LocalVision, LocalMotion, CoachPolicy and OfflineRuntime sources are unchanged. Four vision models and twelve MP4 guides are stored uncompressed inside the APK. Four ABIs ship together; both ARM64 runtime libraries use 16 KB LOAD-segment alignment.

The APK verifies with JAR/v1, v2 and v3 signatures and the existing certificate `5815db4f835041e6970333bf991005d77ef422756fb776479ed5a706e1d4d93a`. Package, permission, alignment, hash and byte-comparison evidence is in `packaging.json`, `signature.txt`, `manifest.txt`, `permissions.txt`, `native-alignment.json`, `unchanged-engine.json` and `APK-SHA256.txt`.

There is no INTERNET, ACCESS_NETWORK_STATE or RECORD_AUDIO permission. No models or exercise media need to download after installation. Android SDK/Java are build prerequisites, separate from the self-contained installed app. No test APK, launch probe or synthetic camera fixture is included in the production APK.

## Scope and limits

The engine supports 12 named exercise modes and 2 named object/gesture modes. The 876 reference entries are a catalogue, not all-exercise recognition. The camera assesses selected observable 2D positions/cycles and frame age. It cannot prove identity, honesty, swallowing, reading comprehension, actual sleep, private routine completion, all technique faults or resistance to replay.

This environment does not establish physical ColorOS/Android 16 behavior, hardware-camera form accuracy, frame pacing, battery consumption, thermal stability or physical-phone latency. Android owns the lock screen, notification shade, settings and permission controls. Optional Quest Guard can be paused/disabled and Android may stop it.

## Live camera result

`camera-live-front.txt` records **9 passed** real Camera2 / bundled-inference / lifecycle assertions. Two front-camera frames reached BlazePose Lite. The software CPU emulator took about 31 seconds per result; the app correctly rejected those stale results and awarded no XP. Leaving the trainer closed the camera/session, stopped inference requests and cleared the skeleton overlay. This validates integration and stale-result handling, not physical exercise correctness or a physical-phone speed claim.

The initial run was interrupted by an observed Android System UI ANR dialog that removed window focus. It is retained in `camera-live-front-interrupted.txt`. The dialog was identified through a fresh native hierarchy and its actual Wait control was tapped before retrying. No assertion or result-age threshold was weakened. `emulator-dialog-note.txt` records the interruption.

## Visual review and fixtures

Screenshots are native Android captures of the APK and public QA fixtures, not generated UI mockups. The receipt screenshot uses an explicitly committed disposable QA event to cross a real rank threshold. Screenshot values are not the user's progress. Guide captures verify that the camera remained off while viewing the demonstrations. Temporary probe apps are removed before final native captures.

A larger-text Home initially clipped its next-quest control; the compact clock and quote field were reduced, then all 15 compact Home checks and all 66 normal navigation / 25 Home gesture checks passed again. Compact setup passed all 24 checks. A transient desktop/OS-dialog screenshot was discarded; the passing compact layout evidence is the native visibility transcript.

Final visual review checked Home, Today, grid, constellation, app focus, quest ledger, bounded player credential, grouped Settings, registration, daily plan, pre-Start guide, full guide and reward receipt. All guide captures kept the camera off (`native-guide-captures.txt`). `final-home-launch.txt` checks a real Android Calculator launch and hardware Home return with the final APK after removal of probe fixtures.
