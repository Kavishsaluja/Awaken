# Awaken 10 — research and product decisions

Researched 26 October 2026. Starting point: the approved Awaken 9.2 native Android launcher, its offline exercise catalogue, quests and app rules. The brief is a professional, clean, easy interface with coherent branding, motion, visual effects and sound. The black-and-white direction and local operation remain requirements.

## What the system needs

Awaken is used many times a day. Its main job is opening the right app quickly; its distinguishing job is connecting real habits to visible progress. The design therefore gives app access and quests clear places in the navigation, keeps their state when the user returns, and reserves stronger visual and sound cues for meaningful outcomes. This is the design synthesis of the sources below, rather than a claim that one source prescribes Awaken's exact layout.

| Need | Evidence and implication | Implemented response |
| --- | --- | --- |
| Discoverable navigation | Material's navigation guidance makes main destinations accessible at the same hierarchy level. Hidden controls add recall and discovery work. [1][2] | Four labelled destinations: Home, Apps, Quests and Profile. Settings and utilities have clear parent/back actions. |
| A legible hierarchy | Android specifies contrast and descriptions; its touch guidance uses a minimum 48 dp target. [3] | Clear heading/body/metadata roles, white primary text, readable secondary text, labelled navigation, larger controls and a visible Add exercise action. |
| State continuity | Material recommends returning users to their prior screen position and state. [1] | Page scroll positions and the app grid position are retained during navigation and saved state. Search focus is requested after the new drawer is ready. |
| One useful home screen | Aesthetic minimalism removes information that competes with the primary task. [2] | Clock, date, next quest, app search, chosen dock apps and daily progress. No fabricated weather, music playback or system-health statistics. |
| A distinct, scalable identity | Adaptive icons use separate layers so device masks and themes can adapt them. [4] | Original Aperture A mark, vector wordmark, native adaptive launcher icon, monochrome icon layer and an Android 12+ themed splash. SVG and PNG exports are provided. |
| Consistent motion | Material describes motion schemes and coherent physical behavior; Android supports native reveal, fade and spatial transitions. [5][6] | Shared easing and brief page, sheet, button and list transitions. Actions remain usable if animations are disabled. |
| Effects that settle | Rendering has a finite per-frame budget; an endlessly invalidated decorative view creates avoidable rendering work. [7] | The ambient particle loop was replaced by an event-only reward halo and a finite signature reveal. There is no permanent particle engine. No physical-device frame-rate claim is made. |
| A quiet sonic identity | Google's sound designers emphasize learnability, consistency and deliberate silence; frequent cues should be less intrusive. [8] | Eight original synthesized cues with short envelopes, quieter taps, bounded volume, explicit mute and a volume control. Existing denied-app audio remains bounded and stoppable. |
| Appropriate haptics | Android favors action-oriented haptic constants, consistency and restrained use. [9] | Standard touch confirmation, respecting system behavior and a separate player preference. |
| Control over stimulation | W3C describes limits for flashing content and extra sensitivity to saturated red flashing. This is a web guideline used as a conservative design input, not a claim of audited native WCAG conformance. [10] | No new full-screen strobes. The existing finite denied-app warning is retained; reduced motion or disabling effects uses its quiet alternative. |
| Trustworthy progress | A pose-landmark model provides body landmarks; exercise-specific counting and correctness require additional logic. A generic landmark model is not proof that every exercise is verified. [11] | The twelve existing supported camera exercise modes remain explicit. Other catalogue entries retain clearly labelled rep logs or foreground timers. Form scores remain estimates. |
| Permissions in context | Android advises asking when a feature needs a permission and allowing graceful degradation if it is denied. [12] | Camera use remains tied to a deliberately started camera session. The redesign adds no microphone, assistant, network or broad system-access permission. |
| A real Android Home app | Android's Home role identifies the default launcher; it is not permission to replace the rest of the OS. [13] | Existing Home-role flow, native app launching, quest rules and emergency release are preserved. Android still owns the notification shade, lock screen, recents and other apps. |
| Evidence before release | Android's performance guidance distinguishes implementation choices from measured performance. [7] | Build, signature, upgrade, state, navigation, goal, timer, app-gate and native screenshot checks are recorded separately in the validation folder. |

## Design system

**Identity:** Aperture A, an ascending cut in a compact geometric A. Its geometry is shared between the launcher icon and native UI mark. The new signature backdrop is drawn locally as faint geometric folds. The previously selected Threshold art remains an optional backdrop.

**Colour and type:** Black backgrounds; white controls and primary text; neutral secondary text; thin dividers; no coloured decorative gradients. Native sans-serif typography keeps forms, settings and launcher text consistent. The existing bounded red denial warning remains an intentional exception requested earlier.

**Layout:** Consistent spacing and rounded controls; a compact app-action sheet instead of the former full-screen decorative app focus; a profile with level, XP, actual seven-day XP activity and attributes. Experience settings expose animation, effects, sound, volume and haptics directly. The exercise library, target builder, camera guide, timers and training hub share the same type and controls.

**Motion:** Short native transitions connect states. Press feedback is subtle. Sheets move from their edge, lists enter in a restrained sequence, and rewards count committed XP. The signature reveal and reward halo stop after their event. System animator scale and battery saver remain part of the motion policy.

**Sound:** Original synthesized samples avoid third-party sound licensing and runtime downloads. Tap, navigation, capture, set/reward and rank cues belong to one tonal family. App mute, app volume, silent/vibrate mode and zero media volume gate playback. Screen-reader touch exploration suppresses extra tap sounds. OS audio policy can impose further restrictions.

## Validation and remaining limits

The implementation is tested as an Android launcher, not represented as a replacement Android operating system. Source and validation logs accompany the APK. Emulator checks do not substitute for a ColorOS phone test, hardware frame-time measurements or exercise recordings across body types, lighting, clothing and camera angles.

Useful next work after real-device feedback: measured startup/frame traces on the target ColorOS phone; more exercise-specific camera fixtures before enabling any additional automatic verifier; optional native Android widget hosting if the user needs third-party home widgets. These are follow-up opportunities, not features claimed in this release.

## Sources

1. Material Design — [Understanding navigation](https://m2.material.io/design/navigation/).
2. Nielsen Norman Group — [10 usability heuristics](https://www.nngroup.com/articles/ten-usability-heuristics/). Used for general usability, not Android API behavior.
3. Android Developers — [Make apps more accessible](https://developer.android.com/guide/topics/ui/accessibility/apps).
4. Android Developers — [Adaptive icons](https://developer.android.com/develop/ui/compose/system/icon_design_adaptive).
5. Material Design 3 — [Motion](https://m3.material.io/styles/motion). The search-visible specification describes standard and expressive schemes; the full site requires JavaScript.
6. Android Developers — [Reveal or hide a view using animation](https://developer.android.com/develop/ui/views/animations/reveal-or-hide-view).
7. Android Developers — [Slow rendering](https://developer.android.com/topic/performance/issues/render) and [app startup time](https://developer.android.com/topic/performance/issues/launch-time).
8. Google Design — [Good Vibrations: sound and haptics](https://design.google/library/ux-sound-haptic-material-design).
9. Android Developers — [Haptics design principles](https://developer.android.com/develop/ui/views/haptics/haptics-principles).
10. W3C — [Three flashes or below threshold](https://www.w3.org/WAI/WCAG22/Understanding/three-flashes-or-below-threshold.html).
11. Google AI Edge — [Pose landmark detection guide](https://developers.google.com/edge/mediapipe/solutions/vision/pose_landmarker).
12. Android Developers — [Request runtime permissions](https://developer.android.com/training/permissions/requesting).
13. Android Developers — [RoleManager and ROLE_HOME](https://developer.android.com/reference/android/app/role/RoleManager).
14. Android Developers — [Edge-to-edge layouts and window insets](https://developer.android.com/develop/ui/views/layout/edge-to-edge). Used to preserve status, gesture and cutout padding for target SDK 35.
