# Awaken 10.1 — Manga

Native Android Home launcher · app.awaken.rpg · 10.1.0 / code 20 · Android 8+

The approved 10.0 launcher gains anime elements while preserving its monochrome palette, app drawer, exercise goals and local operation.

## Added

- Original monochrome hunter illustration on Home, with finite entrance movement, screentone detail and an angular manga frame.
- Matching decorative profile portrait and manga-style quest panels.
- Rajdhani display typography for the clock and system labels; forms retain normal readable text.
- A finite slash/focus-line reward burst, using MetaShinryu's CC0 desaturated slash artwork.
- Two bundled Kenney CC0 sci-fi cues for quest and awakening/rank moments. Existing sound, volume, silent-mode and screen-reader policies remain active.
- Settings → Experience → Anime elements. Turn it off for the quieter previous clock, panels and profile identity. The preference survives appearance backups. Animation and effects controls remain independent.

`Anime-Asset-Sources.md` documents the broad asset search, exact sources, original artwork prompt and provenance. The supplied videos are design references; their footage and audio are not embedded in the app.

The exercise catalogue, twelve supported camera modes, rep/timer sets, local models, app restrictions and emergency release are retained. No AI assistant, API key, model download or new permission is added.

## Build and checks

Use Java 17 and Android SDK platform 35 / build tools 35.0.0. Set `ANDROID_SDK_ROOT`, then run `bash build.sh`. Output: `out/Awaken.apk`. The existing signing key is retained for in-place updates.

See `validation/anime101/` for this release's actual test results and native screenshots. Historical validation directories describe earlier releases. No physical ColorOS phone or physical-camera exercise test was available for this update.
