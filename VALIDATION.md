# Awaken 9.1 System Motion — validation

Package `app.awaken.rpg`, 9.1.0/code 15, min API 26, target API 35. This update adds motion and access-denied presentation; it does not change exercise detection or data engines.

## Package continuity

`tools/verify_system_release.py` compares against delivered 9.0. All 59 selected runtime, model, coach/UI-audio and guide members are byte-identical. Store, DailyPlan, Rules, TrainerRules, LocalVision, LocalMotion, CoachPolicy and OfflineRuntime sources are also byte-identical. Four models, twelve uncompressed guides and four ABI runtimes remain bundled. There is no INTERNET, ACCESS_NETWORK_STATE or RECORD_AUDIO permission. ARM64 libraries retain 16 KB LOAD alignment.

The APK is verified with v1/v2/v3 signatures and the existing certificate `5815db4f835041e6970333bf991005d77ef422756fb776479ed5a706e1d4d93a`. Version, size, APK/model hashes, signatures, permissions and alignment are recorded under `validation/motion91`. The production build uses fresh temporary outputs and atomically publishes its signed APK.

## Targeted checks

- Six host assertions cover a finite 2400 ms envelope, exactly three smooth pulse maxima, bounded opacity/intensity, soft endpoints and the reduced-motion duration.
- Twenty-five native MotionGuardChecks passed on the final APK. They cover actual pending-rule eligibility, no launch request on denial, one effect/stream, no stacking, preservation across a catalogue render request, automatic full-drawer return, no quest/XP changes, mute, static reduced motion, Back cancellation, background cancellation, dialog motion themes and a real external app launch after real quest completion.
- The original bundled siren decodes as 2.4 seconds of mono Vorbis, 22050 Hz. Its SoundPool sample is awaited separately from its owned playback stream.
- Native tests run on a disposable Android 30 x86_64 software emulator at 432×960/180 dpi, with one emulated CPU. A startup Android System UI ANR was observed in a native screenshot; only its actual named Close app control was selected in the QA process. No Awaken error was dismissed or production assertion weakened. The early cold-audio run is retained; after bounded asynchronous decoding, all samples became ready and the native motion/guard checks passed.

## Preview and limits

MotionPreview passed 41 actual Android View hierarchy renders at controlled animation play times using public Probe Alpha data. The accompanying preview is a native render timeline, not a measurement of physical-device frame pacing or recorded device audio. Its audio is the bundled original siren at the app's nominal gain. A renderer cancellation regression initially removed a GridView layout controller while Android still referenced it. The quiet controller now remains non-null; the native regression check passed. The failed preview transcript is retained separately.

Physical ColorOS frame pacing, OEM accessibility handoff restrictions and audio output require hardware testing. An emergency-access fallback is retained if Android refuses the service handoff. The previous camera, form-estimate and physical-device limits remain documented in `VALIDATION-BLACK-CROWN-9.md`; this update makes no new camera-accuracy or speed claim.
