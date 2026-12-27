# Awaken 6.1 — Sanctuary

Native Android Home launcher, package `app.awaken.rpg`, **6.1.0 / code 11**, Android 8+. Install over the previous APK to retain local data and default-Home selection. No API key, account, network permission, model download or downloadable voice pack.

## What changed

The three supplied launcher videos inform a new two-page Home. **Sanctuary** pairs a quiet stacked clock with original floating-citadel artwork, a compact next order, real app search and the glass dock. Swipe left or use **Today** for current quest progress, saved XP, your streak, the next three orders, camera training, Journal and Quest Guard. Each widget uses local data and has an action; there are no simulated weather, music or fitness readings. Swipe right or press Back to return. The Home action always returns to Sanctuary. Long-press the background or use Settings → Home personalisation to choose a stacked or wide clock, wallpaper or dock settings. Small windows and enlarged text automatically use the wide clock.

The center orb opens a **constellation app drawer**. Installed app icons are distributed across a real 3D sphere and rotate on both axes with drag, inertia and slow idle motion. Native child views remain clickable and accessible. Tap an app to focus it, then Open, pin/unpin, link a quest or open Android App info. A native scale transition starts from the tapped control where Android supports it. Paging reaches every current-profile app. Search, Favourites, Recent, touch exploration and short windows use a searchable native grid; the toolbar toggle saves your preference. The original generated transparent orb has live light ribbons and a breathing halo. ART-ASSETS-6.md contains the exact asset prompts; INSPIRATION-6.1.md explains how the supplied clips informed this release.

Home page transitions, focus unfolding and the sphere respect the app motion preference, Android animator setting and power saver. Continuous animations stop when their window is hidden or the launcher pauses. Home and drawer controls use wallpaper-backed frosted glass and original violet/cyan effects. App rules, backup, camera quests and emergency release remain available. Android/ColorOS owns its lock screen, notification shade and permissions; Awaken is a native Home launcher, not replacement firmware.

The old trainer requested the same `steady` clip for any valid pose. This release removes that playback loop. Coaching follows measured faults, recovery and counted cycles. The screen shows joint angles or spatial measurements, current endpoint/hold state, repetitions, tracked time, actual inference latency and frame age. Relevant joints turn amber on a correction. An uncertain detection pauses credit.

Android 9+ uses bundled **MediaPipe BlazePose Lite (Fast) or Full (Detailed)**, each a detector plus temporally tracked 33-landmark model; 17 mapped landmarks feed the measured rules and overlay. Fast is the default; Detailed is available in Engine, with both models preinstalled. Android 8 uses the bundled MoveNet compatibility detector because the newer MediaPipe native library imports an Android 9 symbol. The active detector is displayed in Engine diagnostics and recorded in receipts. SSD MobileNet remains bundled for the explicitly named object modes.

## Use

1. Settings → AI Trainer → Exercise Library opens the installed archive. Search names, equipment or muscles; filter camera modes.
2. Open a quest → Objective. Choose the measurement and its tracked seconds/repetitions.
3. Start a session, grant Camera, and use the camera view specified in the objective. Models load from installed assets. For push-ups, acquire your whole body on hands and knees before extending into the starting position; isolated compressed floor-pose images can fail initial tracking.
4. Follow the live measurement and correction text. Enable bundled voice in Engine or AI Trainer if wanted. Speech follows persistent detected faults; a local tone marks accepted reps.

Only measured intervals advance time. Rep modes require start → working endpoint → return, stable endpoint observations and a bounded cycle duration. Both tracked-time and rep goals must be met. Timers and repeated speech do not create progress. Leaving the trainer closes the camera, clears the overlay and discards any late result.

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

Java 17 and Android SDK 35/build-tools 35.0.0 are required. Run `bash build.sh`; dependencies, models, native libraries, artwork, catalogue and clips are included. No Gradle/Maven/model resolution occurs during that build. See `VALIDATION.md`, `AI-TRAINER.md`, `EXERCISE-RESEARCH.md` and `OFFLINE-ASSETS.md`.

All four ABIs ship together. ARM64 native LOAD segments use 16 KB alignment. Production code has no internet, network-state or microphone permission, no camera recording, and no telemetry transport. Local data and receipts stay on the phone. Existing launcher, app drawer, progression, voluntary app rules, emergency release, backup and original assets remain.
