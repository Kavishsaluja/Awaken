# System Motion assets

`res/drawable-nodpi/denial_cross.png` is an original transparent asset generated with the built-in image-generation tool for this update. It is displayed through the same monochrome filter as other launcher imagery. Its runtime bitmap is sampled and cached.

Prompt:
> Use case: stylized-concept. Asset type: transparent denial emblem for a native Android launcher named Awaken. One unmistakable large X-shaped cross made of two intersecting shattered obsidian blades with sharp luminous white etched edges, a spare supernatural manhwa dungeon-system aesthetic. Symmetrical diagonal X, four pointed ends, faceted black glass, thin white engraving, a few detached angular shards. Centered isolated square emblem with transparent margin, readable on mobile. Strictly black, white and neutral silver; no colored light. Transparent background; no rectangle, circle, orb, letters, words, logos, numbers, watermark, character, blood, gore, blur or smoke. Exactly one X, not a plus or religious cross. The app supplies the animated red pulse separately.

`res/raw/system_denied.ogg` is an original 2.4-second synthesized two-tone/whoop cue. `tools/synthesize_denial_siren.py` reproduces it using a bounded sine carrier, a small harmonic and soft amplitude edges. It is not a downloaded emergency-service recording. Playback follows the player Sound setting and media volume and is explicitly stopped with the overlay lifecycle.

All earlier asset notices and licenses remain in the project. Existing Kenney CC0 masks/sounds, licensed guides, fonts, wallpaper and model weights are unchanged.
