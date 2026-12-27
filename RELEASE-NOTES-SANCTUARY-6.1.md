# Awaken 6.1 Sanctuary

Native Android Home launcher. Same application ID and signing certificate as the previous Awaken delivery. All required artwork, effects, audio, model weights, labels and CPU runtimes are inside the APK.

## Appearance and navigation

- A quieter Sanctuary home with stacked or wide clock, original citadel artwork, a compact next order, app search and glass dock.
- Swipeable Today dashboard with actual scheduled quest totals, saved XP, streak, next orders, Training chamber, Journal and Quest Guard. Page buttons provide the same navigation without gestures.
- Genuine two-axis constellation drawer: Fibonacci sphere placement, perspective, depth sorting, drag inertia, fine orbital lines and subtle idle motion. Each page has 14 or 18 installed apps according to available width.
- App focus unfolds the glass orb and exposes real Open, dock, quest and App info actions. App launches carry source bounds and native animation options; Android may override the transition.
- Searchable grid fallback for searching, filters, touch exploration and windows below 600dp in height. Drawer preference and clock layout are included in local backups.
- Reduced motion, power saver, screen insets, compact screens, enlarged text and Activity/window lifecycle are respected.
- Keeps the original generated assets and their full prompts in ART-ASSETS-6.md. INSPIRATION-6.1.md records the three user-supplied video references and the original implementation choices.

## Camera trainer

- Actual on-device landmark inference and measured angles/ratios from foreground camera frames. One frame in flight; no cloud API or model downloader.
- Stable full-cycle rep counting, rejection reasons, persistent last-attempt result, tracked-time goals, fresh-frame checks and amber correction joints.
- Voice follows persistent measured faults and recovery. Accepted reps play a short tone. The old repeating generic instruction loop is removed.
- Bundled BlazePose Lite/Fast and Full/Detailed on Android 9+, with a bundled MoveNet compatibility path for Android 8. SSD handles the specifically named object modes.
- Twelve exercise measurement modes, two object/presence modes and an installed searchable archive of 876 exercise descriptions. Archive entries are reference material, not 876 trained recognition modes.

## Practical limits

Android/ColorOS continues to own its lock screen, notification shade, permissions and other app interfaces. Quest Guard is voluntary, keeps essential apps available and retains an emergency release. A monocular pose model and fixed 2D measurement rules cannot verify every exercise, all form faults, honesty, liveness or clinical safety. Book presence is not proof of reading, and drinking gestures are not water-volume measurements. Floor tracking may require initial acquisition on hands and knees, a clear side view and reframing. Physical-device accuracy, camera orientation, heat, battery and frame pacing still need device testing.

See VALIDATION.md for the actual checks and their limits. MERGE-REPORT.md and the earlier art/research notes are retained as project history; README.md and these release notes describe the current build.
