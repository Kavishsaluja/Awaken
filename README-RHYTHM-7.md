# Awaken 7.0 — Daily Rhythm

Native Android Home launcher, package `app.awaken.rpg`, **7.0.0 / code 12**, Android 8+. Install over the previous APK to keep local progress. Models, form guides, voices and runtime libraries are installed with the APK. No account, API key or additional download is required.

## What changed

- **See the movement before Start.** Every supported exercise has a bundled, muted, looping key-pose or hold-position guide, with camera-angle instructions, Pause and source credits. These are licensed illustrated demonstrations. They never supply inference frames or award progress. Start stops the guide before requesting the real camera; leaving the trainer closes the camera.
- **One installed-app collection.** All current-profile launchable apps share one sphere or one continuous searchable grid. The old All/Favourites/Recent app sections and pagination are removed. Drag rotates the complete sphere and pinch changes its scale. App focus, real app launches, dock pins and voluntary app rules remain available.
- **Profile, then your everyday plan.** First-run setup includes the relevant English questions and choices recovered from the supplied Ascension APK, followed by editable exercise, sleep, wake, water, bath, work and student-study blocks. Optional answers and a partially completed setup stay on the phone. The Android default-Home selector is available during setup.
- **A quote wallpaper.** Native typography displays “ARISE.”, attributed to Sung Jinwoo / Solo Leveling, on a quiet navy/violet background. The previous generated city is no longer the Home or live wallpaper. The animated glass orb and dock remain.

The Sanctuary Home and swipeable Today dashboard still use real local time, quests, XP and streaks. Settings → Daily plan & profile opens the recurring timeline or edits your answers and schedule. Profile answers can be deleted without removing your plan or exercise progress.

## Start using it

1. Open Awaken System. Complete the optional profile or choose Plan only, then review and save your daily plan.
2. Use Set Awaken as default Home during setup, or Settings → Default Home, and choose Awaken in Android's selector.
3. Open an exercise from Your daily plan or Quests. Watch the form guide, position the phone at the stated angle, then press Start offline session.
4. Watch the actual live measurements and feedback. Both tracked-time and rep goals must be met. Uncertain or stale observations pause credit.
5. Use check-ins for water and ordinary routines. They are self reported; they do not award exercise XP or satisfy a camera-linked app restriction.

Your selected exercises become recurring daily camera orders. Existing progress and custom orders are preserved during updates. Committed exercise goals remain protected. Saving a plan checks target ranges and warns about overlapping work/study/sleep blocks; sample defaults are editable examples, not prescribed health targets. Awaken does not infer private bath activity or measure actual sleep, productivity or water volume.

## Offline trainer

The measured exercise engine is retained. Android 9+ uses bundled BlazePose Lite/Fast or Full/Detailed; Android 8 uses bundled MoveNet compatibility. SSD handles the two explicitly named object/presence modes. One foreground camera frame is processed at a time. Local rules track joint angles, stable endpoints, cycles, observed time, result age and selected visible form faults. Voice follows persistent measured faults and recovery, with a short accepted-rep tone. Repeating a phrase is not a measurement.

## Camera modes

| Mode | Visible evidence measured |
|---|---|
| Squats | Knee bend and return on the visible side |
| Push-ups | Side-view elbow cycle and elevated body alignment |
| Knee push-ups | Elbow cycle with shoulder–hip–supporting-knee alignment |
| Jumping jacks | Coordinated open/closed arm and foot endpoints |
| Arm curls | Bilateral elbow bend, upper-arm height and symmetry |
| Overhead raises | Both hands overhead and returned below shoulders; arm symmetry |
| Lateral arm raises | Arm lift angles, mostly extended elbows and bilateral symmetry |
| Split-stance lunges | Visible split stance, bent-knee endpoint and return to extended legs |
| Glute bridges | Side-view hip extension cycle and bent-knee position |
| Plank position | Elevated shoulder–hip–ankle line held in view |
| Side plank position | Stacked shoulders and elevated body line held in view |
| Bent-knee hold | Measured knee bend within a defined hold window; wall contact unverified |
| Book + person | Their detected camera presence; not reading or comprehension |
| Drinking gestures | Detected cup/bottle + hand approaching the face and returning; not swallowing or volume |

**876 installed exercise reference entries are separate from the 12 exercise camera modes.** The reference archive was not used to train an all-exercise recognition model. Unsupported entries are labelled Reference only and cannot masquerade as camera-verified quests. No additional media or model packs are fetched.

The correction rules cover selected observable 2D errors, not all exercise technique. Their angle windows are algorithm settings, not universal medical or mobility targets. A single camera cannot reliably determine loads, foot pressure, spinal position, all occluded joints, identity, honesty or resistance to video replay. Do not force a painful range to satisfy a counting threshold. Population accuracy, physical-phone latency and thermal behaviour have not been established by the included development tests.

## Build and validation

Java 17 and Android SDK 35/build-tools 35.0.0 are required. Run `bash build.sh`; dependencies, models, native libraries, artwork, catalogue and clips are included. No Gradle/Maven/model resolution occurs during that build. See `VALIDATION.md`, `ONBOARDING-7.md`, `EXERCISE-GUIDES-7.md`, `AI-TRAINER.md` and `OFFLINE-ASSETS.md`.

All four ABIs ship together. ARM64 native LOAD segments use 16 KB alignment. Production code has no internet, network-state or microphone permission, no camera recording, and no telemetry transport. Local data and receipts stay on the phone. Existing launcher, app drawer, progression, voluntary app rules, emergency release, backup and original assets remain.
