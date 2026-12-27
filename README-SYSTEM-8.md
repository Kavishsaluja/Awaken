# Awaken 8.0 — System

Native Android Home launcher • `app.awaken.rpg` • **8.0.0 / code 13** • Android 8+

Install this APK over Awaken 7.0 to retain local progress and settings. The same development signing certificate is used. The camera models, native runtimes, twelve exercise guides, voice feedback and sound cues are bundled. No account, API key or post-install download is required.

## The System interface

A sparse cyan and white interface on deep ink replaces the purple app-card treatment. Angular System panels, a native ARISE quotation field, an original hunter credential, a glass orb with actual daily progress, and committed-XP reward receipts form one visual language. The quote is attributed to Sung Jinwoo / Solo Leveling; no proprietary app artwork, character portrait, sound or executable code was transplanted from either reference APK.

Home shows your real clock, next order, searchable app access and pinned dock. Swipe sideways to Today for your plan, current XP, streak and pending orders. The single installed-app collection has an interactive constellation and a continuous searchable grid. No app categories or app pages separate the collection.

Quests show configured reps, tracked seconds, the reward and accepted-step progress. Profile shows your actual name, rank, level, XP and stats. Settings groups Home, app access, daily protocol, sound and motion without large repeated decorative cards.

The animated orb reflects pending orders, daily completion and guarded app focus. Reward animation reads the XP delta after the database commit. It cannot award XP. A genuine level or rank change triggers its corresponding stage. Reduced motion shows the final values immediately; leaving the host stops and dismisses the receipt. Sound respects mute and the Android music volume.

## First use

1. Open Awaken System. Complete the optional profile, or choose Plan only. Set your exercise, sleep, wake, water, bath, work and student-study schedule.
2. Choose **Set Awaken as default Home** and select Awaken in Android's selector. You can also do this through Settings → Default Home.
3. Open a pending exercise. Watch the muted, looping form guide; use ↗ for the full guide. Read its camera-angle instructions.
4. Position the phone so the required joints are visible, then press **ACCEPT QUEST & BEGIN**. Camera permission is requested at this step.
5. Follow the live joint measurements, rep count, observation time and fault feedback. The monitor reports calibration, tracking, uncertain position, stale observations or pause from actual state. Reps and tracked-time goals must both be met.
6. Optionally link selected favourite apps to camera orders and enable Quest Guard. Essential apps and emergency release remain accessible.

The relevant English questions and choices recovered from Ascension remain in the optional onboarding. Branching answers and unfinished drafts stay on the phone. You can edit the plan or delete personal answers later.

## What the local trainer can measure

Twelve exercise modes: squat, push-up, knee push-up, jumping jack, arm curl, overhead raise, lateral raise, split-stance lunge, glute bridge, plank, side plank and bent-knee hold. Two object modes: book + person presence, and cup/bottle drinking gestures. Book presence does not establish reading; a gesture does not establish swallowing or liquid volume.

Android 9+ uses bundled BlazePose Lite/Fast or Full/Detailed. Android 8 uses MoveNet compatibility. One foreground camera frame is processed at a time. The existing angle, endpoint, cycle, stability, result-age and coaching rules are preserved. Uncertain, occluded or stale observations pause credit. Guides never supply inference frames or award progress.

The **876 exercise reference entries** are an offline catalogue, not 876 recognition models. Unsupported exercises remain Reference only. Routine check-ins are self reported, award no exercise XP and cannot satisfy camera-linked app restrictions. Awaken does not infer private bath activity or measure actual sleep, work, study, hydration volume, identity or honesty.

A single 2D camera can miss form errors, occlusions and replayed video. The development checks do not establish clinical form accuracy, population accuracy, physical-phone latency or thermal performance. Use a comfortable range and stop if movement is painful.

## Android integration

This is a Home launcher over Android/ColorOS. Android continues to own the lock screen, notification shade, permissions, system settings and other applications. Quest Guard is voluntary. Without its optional accessibility service it gates launches from Awaken; with consent it observes foreground package names to show the selected quest gate. It does not retrieve screen text, passwords or typed input. It can be paused or disabled, and Android can stop it.

## Build

Java 17 and Android SDK 35 / build-tools 35.0.0 are required. Run `bash build.sh`. Models, jars, native libraries, catalogue, fonts and clips are included; the build does not resolve Gradle, Maven or model downloads. All four ABIs are packaged. The included signing key is for local development and update continuity, not a private production key.

See `VALIDATION.md`, `SYSTEM-DESIGN-8.md`, `ART-ASSETS-8.md`, `analysis/Awaken-APK-Reverse-Engineering-Report.md`, `ONBOARDING-7.md`, `EXERCISE-GUIDES-7.md` and `OFFLINE-ASSETS.md`. Historical validation folders are explicitly older releases. Current evidence is under `validation/system8`.
