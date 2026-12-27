# System design and reference findings

The supplied APKs were inspected as references. Their recovered manifests, Hermes functions, styles and asset metadata are documented in `analysis/Awaken-APK-Reverse-Engineering-Report.md`. They are Expo/React Native applications, not Android HOME launchers. This build is an original native Android implementation and does not merge their proprietary code or copy their assets.

| Evidence from reference analysis | Awaken implementation |
|---|---|
| Ascension uses stateful mission cards, portal presentation and separate sound events | Angular quest states, pre-Start muted guides, and distinct original entry/completion/rank cues |
| Arise presents a cyan/white player card and animated experience progress | A real local player credential and exact committed-XP count-up |
| Completion visuals follow a progression event | The database commits first; the UI receives before/after values and renders a receipt |
| Rank and level are computed from progression | Awaken keeps its existing tested thresholds for upgrade continuity and shows a rank stage only when its own rank actually changes |
| Neither reference registers an Android Home activity | Awaken keeps its real HOME/DEFAULT intent filters, launchable-app inventory and explicit external app launch intents |

The palette is deep ink, icy cyan, white and subdued violet in the glass orb. Cut corners, small code labels and thin rules establish a System hierarchy. Screen content uses its actual state rather than decorative statistics. No generated landscape is used as a wallpaper. The original hunter portrait is confined to player credentials.

`SystemPanel`, `SystemIdentity`, `HunterCredentialView`, `SystemBeaconView` and `SystemReward` separate presentation from the data and vision engines. `SystemReward` never references Store. Motion stops when hidden or backgrounded; reduced motion and battery saver suppress animation. The one-collection drawer retains accessible native app children and a searchable grid fallback.

The AI monitor does not infer compliance from phrases or the guide video. Its header is updated from camera, model and measurement state. Existing stale-result rejection and counting rules remain unchanged. The software emulator is useful for native integration checks but cannot establish how accurately a physical camera evaluates a person's technique.
