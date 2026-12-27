# Bundled exercise guides — Awaken 7

The user requested the demonstration-before-Start mechanism used by exercise apps such as Lose Weight in 30 Days. Public Google Play descriptions confirmed that general animation/video guidance mechanism; no proprietary videos or application code from those apps are included.

## Source and license

All twelve guides use Workout Guide by Bryl Lim, with original pose artwork credited to Everkinetic. Source: https://github.com/bryllim/workout-guide at pinned commit `aac599224bb9780305239607ef98540b7e0ce389`. The project's pose artwork license is **CC BY-SA 4.0**, separate from its MIT code license. The original PNG/SVG poses, all source license/attribution files and SHA-256 provenance are preserved in `third_party/exercise-demos/`.

Converted guides remain under CC BY-SA 4.0. Visible attribution and license links are available from the guide's info button. Full license, attribution and per-guide hashes/URLs also ship inside the APK under assets/demos. The source archive includes original pose files for editing/reuse. Awaken's own build does not fetch media.

Each guide is a silent, 512×512, 24 fps, four-second H.264 Baseline video. Repetition guides sequence the supplied key poses 3 → 2 → 1 → 2 → 3, 0.8 seconds each, on a navy background. Holds retain the supplied middle hold pose. Pose shapes are unchanged. These are illustrated key-pose/hold guides, not recorded human footage, continuous motion capture, or a full all-exercise video library.

| Camera mode | Source pose set | Guide type |
|---|---|---|
| squat | bodyweight-squat | key-pose animated guide |
| pushup | push-up | key-pose animated guide |
| jack | jumping-jack | key-pose animated guide |
| curl | bicep-curl | key-pose animated guide |
| raise | standing-dumbbell-press | key-pose animated guide |
| plank | plank | hold-position guide |
| kneepushup | knee-push-up | key-pose animated guide |
| lateral | lateral-raise | key-pose animated guide |
| lunge | split-squat | key-pose animated guide |
| bridge | glute-bridge | key-pose animated guide |
| wallsit | wall-sit | hold-position guide |
| sideplank | side-plank | hold-position guide |

The overhead illustration uses a dumbbell press; the rule measures both hands rising overhead and returning below the shoulders. Curls/lateral raises also illustrate optional weights. UI cues explicitly state that weights are optional and unmeasured. Use the stated camera angle for counting, which may differ from the illustration's viewpoint.

## Playback and measurement separation

ExerciseDemoView owns no camera or inference path. It plays only local Android resources, muted and looping, with pause/resume. The trainer displays it before Start and while paused; Start stops/hides it before camera permission/open. Backgrounding stops the media. All twelve files were decoded on Android; a real VideoView advanced before Start while camera/request/inference/XP remained untouched. Book/person and drinking-gesture modes display setup text instead of an unrelated exercise movie.

Actual camera measurement remains the existing on-device pose/object engine. Watching the demo is not evidence of doing the task. Guides do not prove complete form, and the camera cannot measure weight, wall contact, water volume or clinical safety.

To regenerate the shipped video resources from the included original poses, run `python3 tools/rebuild_exercise_guides.py` with Pillow and ffmpeg installed. Normal APK builds use the already bundled files.
