# Bundled offline assets — 6.1

Everything required for the installed release is inside the APK. No first-run model/voice/media fetch occurs. The source includes the same model and runtime binaries; build.sh does not resolve dependencies from Maven or download model packs.

| Component | Provenance/licence | Installed form |
|---|---|---|
| BlazePose Lite + Full float16 v1 bundles | Google MediaPipe, Apache 2.0 (official model card included) | `pose_landmarker_lite.task` + `pose_landmarker_full.task`, detectors + 33-landmark models |
| MediaPipe Tasks Vision/Core 0.10.32 | Google, Apache 2.0 and bundled notices | Local Java classes and ARM64, ARMv7, x86, x86_64 native libraries; Android 9+ |
| MoveNet Lightning INT8 v4 | Google/TensorFlow, Apache 2.0 | 2,894,840-byte .tflite for Android 8 compatibility |
| SSD MobileNet v1 + labels | Google/TensorFlow, Apache 2.0 | 4,185,175-byte .tflite and COCO label map |
| LiteRT 1.4.2 | Google AI Edge, Apache 2.0/upstream notices | Local Java/native CPU runtime for all four ABIs |
| Guava/failureaccess, Flogger, AndroidX Annotation | Apache 2.0 | Local Java dependencies |
| Protocol Buffers Java Lite 4.26.1 | BSD 3-Clause | Local Java dependency |
| Free Exercise DB reference text | Unlicense/public-domain dedication | 876 records, instructions/equipment/muscles; no remote images |
| English correction voice | Piper en_US-ljspeech-medium, public-domain LJ Speech dataset per included model card | 26 pre-rendered correction/event Ogg clips; no installed TTS runtime/voice weights |
| Original portal artwork, crest, Kenney effects/sounds, Rajdhani font | Original assets, CC0 and SIL OFL as documented previously | Installed resource files; see ART-ASSETS.md/ASSET-SOURCES.md |

Fast/Lite is the default on Android 9+; Detailed/Full is selectable in Engine. Both weights are installed.

The two old unused `steady`/`rep` voice files are retained for older asset tests; production code never loops them. Accepted reps play a short local ToneGenerator acknowledgement. Corrections follow CoachPolicy events.

Native ARM64 LOAD segments in both runtimes are aligned to 16 KB. APK native libraries are compressed and extracted at installation. Model files are uncompressed for local mapping/loading and verified against `assets/models/manifest.json` and the code's expected hashes. MediaPipe's Android 9 native symbol requirement is handled by the explicit Android 8 MoveNet path, not a crash or a model download.

MediaPipe statistics/telemetry classes were adapted: the upstream factory/protobuf logger class files are removed, and a source replacement returns a no-op logger. DataTransport dependencies, receivers, services and network permissions are excluded. See third_party/mediapipe/README.md, dependencies.json, bundled-sha256.json, the factory source and assets/notices/Awaken-MediaPipe-Adaptation.txt. Detector/landmark inference binaries and graphs are unchanged.

Build-time upstream sources (the installed app never contacts them):

- https://developers.google.com/edge/mediapipe/solutions/vision/pose_landmarker
- https://storage.googleapis.com/mediapipe-models/pose_landmarker/pose_landmarker_full/float16/1/pose_landmarker_full.task
- https://dl.google.com/dl/android/maven2/com/google/mediapipe/tasks-vision/0.10.32/tasks-vision-0.10.32.aar
- https://dl.google.com/dl/android/maven2/com/google/mediapipe/tasks-core/0.10.32/tasks-core-0.10.32.aar
- https://tfhub.dev/google/lite-model/movenet/singlepose/lightning/tflite/int8/4?lite-format=tflite
- https://storage.googleapis.com/download.tensorflow.org/models/tflite/task_library/object_detection/android/lite-model_ssd_mobilenet_v1_1_metadata_2.tflite
- https://github.com/yuhonas/free-exercise-db
- https://huggingface.co/rhasspy/piper-voices/tree/main/en/en_US/ljspeech/medium

Test-only endpoint images are cropped from the public MediaPipe exercise demonstration and attributed in EXERCISE-RESEARCH.md. The older positive human model fixture is from TensorFlow's Apache-licensed public pose-detection example. These are packaged only in the instrumentation APK/source tests, not the production app.

The Citadel release adds original generated `citadel_wallpaper.png` and alpha `crystal_orb.png`, both installed in drawable-nodpi. Native Java renders wallpaper-backed frost, orbital ribbons, depth-projected app plates and momentum. Exact prompts and asset paths are in ART-ASSETS-6.md. No web views, hosted UI or streamed VFX are required.
