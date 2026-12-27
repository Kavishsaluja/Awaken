# Exercise and movement-analysis research — 2026-10-23

## What was researched and implemented

- Google ML Kit/MediaPipe pose-classification guidance: classification requires labelled samples covering bodies, views and environments; descriptions alone do not train a model. Threshold hysteresis and temporal evidence are central to repetition counting. https://developers.google.com/ml-kit/vision/pose-detection/classifying-poses and https://github.com/google-ai-edge/mediapipe/blob/master/docs/solutions/pose_classification.md
- MediaPipe Pose Landmarker: bundled detector + landmark model, video tracking, 33 landmarks, image/world outputs. Awaken uses the image landmarks for explicit 2D measurement rules, not unvalidated metric 3D form decisions. https://developers.google.com/edge/mediapipe/solutions/vision/pose_landmarker/android
- Official BlazePose model card: intended fitness/counting use; camera/visibility limitations; Apache 2.0. Included in notices. https://storage.googleapis.com/mediapipe-assets/Model%20Card%20BlazePose%20GHUM%203D.pdf
- TensorFlow MoveNet guidance: Lightning prioritises latency; Thunder prioritises accuracy; subject cropping matters. Compared both on a small compressed demo, then selected tracked BlazePose Lite/Fast and Full/Detailed for Android 9+. https://www.tensorflow.org/hub/tutorials/movenet
- ACE exercise library and squat, push-up, knee-push-up and plank technique pages informed original, brief movement setup/alignment descriptions. No ACE photographs or full articles are redistributed. Body alignment and controlled complete movement matter; fixed pixel-angle windows are our counting heuristics, not ACE prescriptions. https://www.acefitness.org/resources/everyone/exercise-library/ ; /135/bodyweight-squat/ ; /41/push-up/ ; /13/bent-knee-push-up/ ; /32/front-plank/
- Free Exercise DB: 876 text records retrieved, including equipment, muscles, difficulty and instructions, bundled as an offline searchable reference. Published under Unlicense/public-domain dedication. Images excluded. https://github.com/yuhonas/free-exercise-db ; https://github.com/yuhonas/free-exercise-db/blob/main/LICENSE.md
- Fitness-AQA studies exercise form quality, with expert annotations for a small number of exercise families; access is requested and non-commercial restrictions apply. No dataset/training claim or redistribution here. https://github.com/ParitoshParmar/Fitness-AQA ; https://arxiv.org/abs/2202.14019
- Qualcomm QEVD covers 148 exercise types/variations and coach feedback under its dataset research terms. This is promising research data, not a freely redistributable all-exercise phone model. No QEVD video/model is bundled or used to claim training. https://www.qualcomm.com/developer/software/qevd-dataset

## Scope

This release integrates an existing pretrained human-pose model and implements 12 exercise measurement profiles, plus two object/presence modes. It does not claim to have searched every movement ever invented, trained a universal coach, established clinical safety or validated every error for every body. The offline reference library is deliberately labelled separately from camera modes.

## Recorded regression fixture

MediaPipe's public push-up/squat demo contains five cycles of each movement. Video source: https://mediapipe.dev/images/mobile/pose_classification_pushups_and_squats.gif . Documentation/illustration attribution: Google MediaPipe, https://github.com/google-ai-edge/mediapipe/blob/master/docs/solutions/pose_classification.md (Google documentation CC BY 4.0; code Apache 2.0). Two halves were cropped for inference; the visible demo counters provide the reference count. No production asset uses these athlete images.

Frozen numeric outputs from actual CPU inference on the 57 frames of each half are in tests/fixtures. The Java temporal rules counted five push-ups and five squats from both the BlazePose Full and Lite outputs. A compressed demo with skeleton overlays is a narrow regression check, not an independent population benchmark or a phone-speed test. Synthetic geometry tests cover additional modes/faults. More real recordings across body proportions, lighting, occlusion, clothing and device types are required before making accuracy guarantees.
