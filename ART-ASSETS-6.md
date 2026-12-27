# Citadel generated assets and live glass

23 October 2026. Created with the built-in image-generation tool using the user's 195506.png and 195507.png as mood/material references. The references themselves are not shipped as UI screenshots. The two generated PNG outputs are copied intact into the project and installed with the APK.

| Asset | Production path |
|---|---|
| Original portrait citadel wallpaper | `app/src/main/res/drawable-nodpi/citadel_wallpaper.png` |
| Original alpha-transparent crystal orb | `app/src/main/res/drawable-nodpi/crystal_orb.png` |

GlassSurface blurs the bundled wallpaper in memory and samples it at each panel's screen position, then adds tint, bevel and sheen. This does not capture another app's screen. OrbArtView combines the generated material with live caustic ribbons, orbital sparks and a breathing halo. OrbDrawerView supplies real installed app views, 3D projection, depth order, drag and momentum. All labels, buttons and launch actions are native controls. No runtime asset request or key is needed.

## Final prompts — built-in generation

### Wallpaper, opaque background

Use case: stylized-concept. Asset type: production portrait wallpaper for a native Android fantasy home launcher, not a UI mockup. The attached images are STYLE AND ATMOSPHERE REFERENCES ONLY; create one original full-bleed artwork, no phones, no UI, no text, no logos, no panels. A magnificent nocturnal floating citadel inside a vast midnight ravine, suspended slender obsidian monoliths, a distant circular celestial gate with a narrow violet-white beam, layered indigo mist, crystalline purple and electric periwinkle highlights. One tiny original cloaked wanderer seen from behind on a lower rock ledge, face unseen, not any existing anime character. Sophisticated atmospheric painted 3D concept art, cinematic depth, luminous but restrained, deep blue-black shadows. Portrait composition approximately 9:20, top third mostly quiet almost-black navy sky with faint stars for a large clock; visual architecture and portal in middle and lower two thirds; subject small at lower left, bottom edge dark. Bright focal gate around 60% image height, avoid bright clutter in top third. Rich violet, amethyst, glacial blue and a little pearly white; no green or gold. Polished original artwork suitable for a premium launcher wallpaper, beautiful subtle textures, no borders or watermark.

### Orb, transparent background

Use case: stylized-concept. Asset type: isolated production sprite for the heart of an interactive native app drawer. Create ONE extraordinary luminous magical glass sphere, centered, front view, occupying 78% of a square canvas. Transparent background outside the sphere. No platform, no room, no text, no app icons, no UI. A transparent midnight-violet crystal-glass orb with convincing physical refraction, subtle inner smoky amethyst nebula, thin bright white-blue caustic rim, tasteful pearlescent reflection at top left, electric ultraviolet filaments curling inside. A small elegant four-point celestial glint at the center. Obsidian, indigo, lilac and pearly ice-blue. Its center is dark enough for a symbol to be drawn over later. An elliptical razor-thin luminous orbital ribbon wraps obliquely around its equator. Realistic premium 3D glass rendering, clear translucent edges, delicate internal geometry, rich light on dark, not a flat painted circle. Outer glow restrained and alpha transparent. Clean silhouette, no logos, no watermark. The supplied reference is mood/material reference only; generate this single isolated orb as an original asset, never reproduce the phones or screenshot.
