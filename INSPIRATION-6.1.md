# Awaken 6.1 — launcher inspiration

The user supplied three local video references. They were inspected with time-sampled frames, followed by native Android implementation and emulator inspection. Their artwork, character illustrations, logos, audio and app implementations were not extracted into Awaken.

| Supplied clip | Observed idea | Original Awaken implementation |
|---|---|---|
| 195511.mp4 — 11.33 seconds | Spacious typography, a quiet wallpaper, low controls and compact app navigation | Sanctuary: left-aligned clock/date, clear artwork, compact order and glass dock; useful data is separated onto Today |
| 195512.mp4 — 11.26 seconds | Coordinated anime-themed pages, clock/calendar-style widgets and layered transitions | Original shadow-citadel aesthetic, coordinated Today data cards and restrained page/focus transitions; no copied anime characters or dummy widget values |
| 195513.mp4 — 59.70 seconds | Rotating spherical app arrangement, central character/core and personalisation | Real Fibonacci app sphere with two-axis projection and native app children around the original generated crystal orb, plus real drawer/clock preferences |

Sanctuary and Today are two native scrolling surfaces inside HomePager, with horizontal gesture arbitration, vertical scrolling, accessible page buttons, and an explicit Back/Home return. Offscreen widgets are excluded from accessibility traversal. Foreground app loading, quest data, app gating and app launches remain the existing real Android paths. The grid remains available for accessibility and scanning a large collection.

Artwork remains the original generated assets documented in ART-ASSETS-6.md. Orbital lines, halos, projection, depth and transitions are native drawing/animation code, not a background video. No new model, font, audio, wallpaper or UI download is needed after APK installation. This UI release does not change the camera model or exercise measurement rules and does not increase the supported recognition scope.

See VALIDATION.md for release checks and physical-device limitations.
