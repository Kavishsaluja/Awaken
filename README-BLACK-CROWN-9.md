# Awaken 9.0 — Black Crown

Native Android Home launcher • `app.awaken.rpg` • **9.0.0 / code 14** • Android 8+

Install over Awaken 8.0 to retain progress. The same development signing certificate is used. Models, exercise guides, voice clips, effects, fonts and artwork are bundled. No API key, account or post-install model/media download is required.

## Black and white, with a new identity

The active interface is monochrome: black panels, white edges, a new native Fractured Seal, monochrome app icons and player art, and an original illustrated Threshold wallpaper. The old orb is no longer used in the launcher. The player's chosen Power, Focus or Balance path appears in the System's identity copy.

The access gate from the supplied screenshot is replaced by a custom black/white native gate with direct entry into the linked trainer, Back and emergency release. Ordinary in-app dialogs also use the black theme.

## One readable app vault

The old sphere tried to show every installed entry at once, producing overlap on a phone with 142 apps. The new vault uses one continuous, searchable native grid. Only visible rows are materialized. Every current-profile launchable entry remains in the same collection; there are no app categories or app pages. Tap opens an app directly. Hold opens its native focus surface with pinning, app information and eligible quest linking.

The Fractured Seal is drawn as native geometry, with levitating facets and white edges. It reflects daily progression and guarded focus without a sphere or a bitmap orb. Motion and sound preferences remain available. Effects stop when hidden/backgrounded and respect reduced motion and battery saver.

## Three-screen first use

1. **Begin your ascent:** optional name and a Power / Focus / Balance identity.
2. **Own your day:** wake, sleep and water, with optional bath/work/study blocks.
3. **Claim your orders:** choose exercises and targets, watch guides and save.

The existing detailed questions remain optional under Settings → Daily plan & profile → profile answers. New users are no longer taken through 30-plus screens. Drafts, names, goals and chosen schedules remain local. Existing saved answers are not discarded by the update.

## Recognizable reps count; form is feedback

The counting and scoring rules are separate. A stable, recognizable movement cycle can count with imperfect alignment or a reduced range. Selected visible alignment faults lower the estimated form score and produce coaching without automatically invalidating the observation. The screen shows the last rep's score and the session average. The estimate is saved with the local session receipt.

A form score is a **heuristic comparison with selected guide geometry**, not the model's confidence, clinical accuracy, injury risk, a diagnosis or a guarantee of correct technique. One hundred percent is not required to earn progress. Improve control within a comfortable range; do not force painful movement to raise a score.

Missing or malformed required joints, stale/replayed timestamps, camera interruptions, very small ambiguous motion and static poses still cannot create reps. A full cycle and the configured observed-time goal are required. Form scoring cannot award XP; the existing transactional completion and duplicate prevention still govern rewards.

The scope remains 12 named exercise modes and 2 object/presence/gesture modes. The 876 reference entries are an offline catalogue, not 876 recognition models. Presence modes have no fabricated exercise form score. Book detection does not prove reading, and a drinking gesture does not measure liquid volume.

## Camera and local inference

Watch the bundled looping guide before Start. Its full-view control remains available. Camera permission and capture start only after the explicit Begin action. The guide is stopped before real camera processing. Leaving closes the camera and invalidates pending results.

Android 9+ uses bundled BlazePose Lite/Fast or Full/Detailed; Android 8 uses MoveNet compatibility. The existing VIDEO tracking mode is retained. Camera capture and the pose path now reuse equal-size bitmap buffers instead of allocating a fresh working copy for every frame. Synchronous inference stays on the worker, with one frame in flight. Input freshness, caller ownership and lifecycle are tested separately from counting rules. The changing-input model/ownership check passed. The new live Camera2 walkthrough was interrupted by emulator System UI failures; see `VALIDATION.md`. These changes do not establish a physical-phone frame rate or clinical form accuracy.

## Data and Android integration

Database schema 6 adds an estimated form score and scored-rep count to local session receipts. Existing receipt rows are migrated as **unscored**, without invented historical percentages. XP, goals, profile answers, plan, preferences and unfinished drafts are preserved during update. Export/restore retains its existing boundary: local camera/session receipts are excluded and cleared by restore.

Awaken is a Home launcher over Android/ColorOS. Android owns system settings, the lock screen, notification shade and permission selectors. Quest Guard remains voluntary. It can be paused or disabled; essential apps and emergency release remain accessible. Without optional accessibility it gates launches from Awaken. No screen text, passwords, microphone recording or telemetry transport is collected.

## Build and review

Use Java 17 and Android SDK 35/build-tools 35.0.0. Run `bash build.sh`. Dependencies, models, four ABI runtimes and media are included; the build does not resolve Maven, Gradle or model downloads. The included key is a development key used for local update continuity, not a private production signing key.

See `VALIDATION.md`, `ACCESSIBLE-TRAINING-9.md`, `ART-ASSETS-9.md`, `UI-MATCH.md` and `OFFLINE-ASSETS.md`. Current evidence is under `validation/monochrome9`; older folders and versioned documents are history. Physical ColorOS/Android 16 behavior, exercise-form accuracy, frame pacing, battery and thermal performance require device testing.
