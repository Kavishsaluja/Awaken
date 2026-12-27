# Black Crown assets — 24 October 2026

## Original wallpaper

`app/src/main/res/drawable-nodpi/monarch_threshold.png` is an original image-generated portrait wallpaper produced for this build with the built-in image-generation tool. The selected output is copied into the app and rendered achromatically. The upper area is deliberately quiet for the clock; the illustrated rift, hunter silhouette and floating architecture provide the atmosphere below it.

Prompt:

> Use case: stylized-concept. Asset type: premium original portrait wallpaper for a native Android launcher named AWAKEN. Primary request: an extraordinarily composed, strictly BLACK AND WHITE manhwa ink illustration with formidable quiet supernatural presence, maximum cinematic aura through restraint. Portrait 9:20 wallpaper composition. A lone original anonymous adult hunter, seen from behind, stands completely still in the lower middle distance on the edge of a monolithic black stair above an infinite void. Long sharp black coat hangs heavily with a few precise wind-swept edges; small human silhouette, no recognizable franchise character or costume. An immense thin WHITE VERTICAL RIFT far behind the figure, a blade of impossible light that disappears upward into ink black, with two enormous black stone slabs silently levitating beside it. Deep layered scale, brutal architectural silhouettes, sharp controlled ink edges, sparing white rim light, a few detached angular fragments, vast negative space. The upper 40 percent is almost solid true black, deliberately empty for a white clock and status text. At center around 55 percent height the white rift is narrow and elegant, not a broad glowing portal. The figure sits around 72 percent height; the bottom 20 percent is nearly black for launcher controls. Rich contrast with deep absolute blacks and paper white highlights, fine graphic hatching only on a few rim-lit stone edges, subtle depth without misty grey wash. High-end monochrome manga cover, cinematic, minimal, disciplined and iconic. Entirely achromatic: no blue, no purple, no gold, no colored tint, no rainbow, no plastic 3D render. No orb, no sphere, no circles, no city skyline, no giant moon, no giant face, no HUD, no interface, no lettering, no quote, no logo, no watermark, no border. One single original finished wallpaper, not a collage or phone mockup.

## Native Fractured Seal and icon

`SovereignSealView.java` draws original black facets, a thin white edge, floating shards, progression marks and guarded state. It is deterministic native geometry, not a generated orb image. `res/drawable/icon.xml` is the corresponding original monochrome vector app icon. Native panels, focus, gate and effects honor motion and mute settings.

The retained original hunter credential portrait is displayed through a shared monochrome filter. Installed app icons retain their real shapes and names and are displayed achromatically. These display filters do not replace the original app icons on disk or alter other apps.

## Researched and shipped effects

The existing Kenney CC0 smoke/spark masks are used in the new white aura and fracture effects. These official pages were checked during the asset research:

- Particle Pack: https://kenney.nl/assets/particle-pack
- Smoke Particles: https://kenney.nl/assets/smoke-particles
- License FAQ: https://kenney.nl/support

Original synthesized entry, clear and rank cues remain bundled; `tools/synthesize_system_audio.py` reproduces them. Existing Kenney UI sound notices remain included. No private-use-only fan wallpaper was transplanted into the APK.

## Exercise guide adaptation

The 12 licensed Workout Guide / Everkinetic demonstrations retain their pose sequence and credits. They are re-encoded with monochrome presentation and a black background. The original source attribution and CC BY-SA 4.0 license remain in `EXERCISE-GUIDES-7.md` and `third_party`. This palette adaptation is distributed under the same CC BY-SA 4.0 terms. Guide videos do not provide camera inference frames or proof of exercise completion.
