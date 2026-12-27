# Camera measurement contract — 6.0–6.1

The 6.1 launcher UI release keeps this camera engine and its model/runtime binaries unchanged. See validation/sanctuary/packaging.json for the source and binary comparison to 6.0.

The trainer analyses actual foreground camera frames on one worker. It has no network client, cloud key or downloader. BlazePose Lite + Full and MediaPipe 0.10.32 ship inside the APK for API 28+; MoveNet Lightning/LiteRT 1.4.2 provides the API 26–27 compatibility path. The latter remains less robust on occluded side views. Both paths return normalised image-space coordinates; joint-angle math compensates for the preview aspect ratio. MediaPipe internally tracks the subject and smooths landmarks across video timestamps. Fast/Lite is the default; Detailed/Full can be selected in Engine, with no downloads. Pose acquisition uses detection confidence 0.35, presence/tracking confidence 0.5, and per-joint visibility/presence gating >=0.4. Its 33-landmark output is mapped to the 17 joints currently used by Awaken. It does not train or infer a general language model.

The model bundle is hash-checked. At most one inference is in flight, with no frame backlog. Pose inference runs as fresh frames/device speed permit; the optional SSD object detector is sampled less often. Model processing is off the main thread. MediaPipe's statistics logger is replaced with a documented no-op factory; DataTransport libraries/services are excluded. All camera data stays local. MPImage owns a separate bitmap copy, so closing it cannot recycle the caller's bitmap before SSD analysis.

## Acceptance and corrections

Relevant joints must have finite, in-frame coordinates and confidence >= 0.4. Side-view modes use the complete, confidently visible side rather than requiring hidden far-side joints. Body/arm degeneracy is rejected. Joint-angle measurements, spatial ratios, current endpoint/hold state and correction reasons are displayed from each new result. Amber joints identify the measurements implicated in a correction.

A rep requires initial A, stable B, then stable A, with a minimum 80 ms endpoint dwell across distinct timestamped results (drinking B: 800 ms), and 500–15,000 ms from leaving the starting endpoint to verified return. The 500 ms lower bound is an anti-flicker counting setting, not a prescribed training tempo. A visible intermediate attempt that returns before reaching B is reported as uncounted. Bad body geometry or missing relevant joints resets the incomplete cycle. Confirmed reps remain in that screen instance. Static endpoints and timers cannot invent reps. Holds require the measured pose throughout credited intervals. At least eight accepted frames, required tracked time and required reps are all required.

An initial 500 ms of valid tracking precedes time credit. Gaps >1,000 ms reset tracking/phase without adding missing wall-clock time. Results older than 1,500 ms earn no progress, clear the skeleton and show a stale-frame pause. Duplicate timestamps and nonfinite input are rejected. Device latency is displayed honestly; slow hardware is not awarded artificial time.

Corrections currently include framing, arm symmetry/height, elbow position, body-line sag/pike, elevated support, camera view, split stance, stacked shoulders, hold-window position, incomplete range and excessively brief/unclosed cycles. These are coarse 2D rules. They do not guarantee medically correct technique or assess joint loads/spinal anatomy.

## Voice events

CoachPolicy requires at least three fresh observations spanning 450 ms before speaking a persistent fault. A fault sounds once per unresolved episode, including when similar faults alternate. Recovery requires 1,200 ms of valid measurements before a single recovery cue and re-arming. Rep rejections are distinct measured events; accepted reps use a short local tone. No elapsed-time encouragement loop remains. Pre-rendered English Ogg files are bundled, not system TTS voices. Voice can be disabled.

## Storage and lifecycle

A completed snapshot is stored atomically with one quest step after date, goal, progress, freshness and receipt-ID rechecks. Receipts retain actual detector ID, rules version, kind, tracked milliseconds, reps, frame count and mean inference time. Restored backups cannot restore verification receipts/commitments as accepted evidence. Existing local objectives and voice settings survive a 5.0 → 5.1 APK update.

Pause, camera switch or foreground exit resets an incomplete cycle and stops new submissions. The camera closes and overlay clears; an in-flight native call may finish, but its epoch-mismatched result is ignored. Production code does not record frames. Camera screenshots in tests are instrumentation only.

The archive's 876 reference entries are not trained classifiers. Only the explicitly listed camera modes accept measurable evidence. Book presence is not reading, gestures are not water volume, and a camera model can be fooled by recorded video. See the validation report for the small set of actual recorded-video/native execution checks and their limits.
