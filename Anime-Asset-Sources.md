# Awaken 10.1 — anime elements and asset sources

Researched and built 27 October 2026. This update layers anime elements onto the approved 10.0 interface and keeps its black-and-white direction, native app drawer and exercise quests.

## Reference interpretation

Both supplied videos were inspected locally through sampled frames and their media metadata. One reference uses anime character panels, a technical large clock and angular information layouts; the other uses a restrained monochrome composition and compact, discoverable controls. Their footage, audio, subscription overlay and existing character designs are not shipped in the app. The resulting interface uses an original character and the assets specifically listed below.

## Search and selection

The search covered creator asset sites, OpenGameArt, Kenney, itch.io effect packs and motion examples. It was a broad targeted search, not a claim to inspect the entire internet. Assets were checked at their creator/source pages before use.

| Source | Decision |
| --- | --- |
| [MetaShinryu — Slash effect](https://opengameart.org/content/slash-effect) | Selected `Slash desaturated.png`, explicitly CC0 on the creator's submission. It is bundled as `anime_slash.png` and used by the finite native reward effect. |
| [Kenney — Sci-fi Sounds](https://kenney.nl/assets/sci-fi-sounds) | Selected `doorOpen_001.ogg` for the mission reveal and `forceField_001.ogg` for awakening/rank moments. The creator lists the pack as CC0; its original License.txt is retained. |
| [Kenney — Particle Pack](https://kenney.nl/assets/particle-pack) | Reviewed. Existing particle notices remain; new focus lines are drawn natively rather than adding a large animation player or another particle download. |
| [MetaShinryu — High resolution slash effects](https://opengameart.org/content/high-resolution-slash-effects) | Reviewed as an alternative. Its character mockups were not reused. |
| [OpenGameArt — Slash Effect Collection](https://opengameart.org/content/slash-effect-collection) | Reviewed as an alternative; the smaller single desaturated slash was chosen for a launcher. |
| [SPEEDLINE on itch.io](https://godboyhappy.itch.io/speedline-anime-impact-speed-lines) | Reviewed as a visual reference; no paid download or asset purchase was made. Its image redistribution restrictions make it a poor fit for a source-code deliverable. |
| [ParticleFX Studio — Anime One Cut Slash](https://particlefx.studio/effects/anime-one-cut-slash) | Reviewed for timing vocabulary. The shipped effect uses the credited OpenGameArt slash and original native code. |

## What is implemented

- Original monochrome hunter panel on Home, with finite entrance movement, screentone dots, technical labels and a cut-corner manga frame. The small-screen fallback keeps the main actions readable.
- Matching decorative hunter portrait on Profile, using the same illustration for visual consistency.
- Rajdhani display typography for the clock and system metadata; normal forms retain readable native sans-serif text. The existing SIL OFL notice is preserved.
- Manga-style mission frames, plus a slash/focus-line reward burst that stops after 880 ms. No full-screen white inversion or new rapid strobe was introduced.
- Two bundled CC0 sci-fi cues for mission/rank moments, using the existing sound, volume, silent-mode and screen-reader policy.
- A separate Anime elements preference. Disabling it restores the quieter clock, panel and profile identity treatment. The preference is included in appearance backup/restore. Animation and effects controls still work independently.

The twelve supported camera exercise modes, the 888-choice catalogue, timers, self logs and app restrictions are retained. These visual changes do not claim to add new exercise-recognition capabilities.

## Original illustration provenance

Created with the built-in image-generation tool, not the CLI/API fallback. No API key is required by the app. The project asset is saved at `app/src/main/res/drawable-nodpi/anime_hunter.png`. The generated RGBA file is copied unchanged and composited in the native UI; runtime monochrome filtering keeps the theme consistent.

Prompt:

> Use case: stylized-concept. Asset type: transparent foreground character cutout for a premium black-and-white anime Android launcher called Awaken. Create ONE original adult male shadow hunter, not any existing franchise character. Extremely polished hand-inked manga/manhwa linework with deliberate shapes, crisp edges, restrained screentone shading and bold black shapes, strictly monochrome. Character: handsome lean adult, slightly tousled short dark hair, calm focused eyes, high-collared black long coat and simple layered black outfit, understated geometric seams, no ornaments or logos. Composition: portrait 2:3, waist-up three-quarter stance looking slightly to the left, centered, enough top and side margin for entire head and shoulders; coat fabric has a subtle sweeping shape that adds motion. Hands can be out of the crop. White highlights along face and coat silhouette must read clearly when placed on pure black. Facial anatomy clean and intentionally drawn; authentic ink illustration rather than glossy 3D or painterly concept art. Background genuinely TRANSPARENT with clean alpha edges. NO background scene, NO panel frame, NO text, NO letters, NO logos, NO watermarks, NO UI mockup, NO colored glow. This is a production character asset that will be composited at the right side of a clean dark interface, not a poster.

## Bundled provenance

The in-app notice is `app/src/main/assets/notices/Anime-Elements.txt`.

- Slash download: https://opengameart.org/sites/default/files/Slash%20desaturated.png
- Slash SHA-256: `c087fd043198d1d61c6fc2f508970614d2427f58503ec2b043921f035d8a6ec6`
- Kenney pack license: `third_party/anime/Kenney-Sci-Fi-License.txt`.
- New code creates speed lines, framing and timing. It does not use a WebView, online animation service or background video decoder.
