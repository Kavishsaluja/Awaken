# Contributing

Thanks for checking out Awaken.

## Development Rules

- **Pure native Android / Java 8:** Keep code compatible with `javac --release 8`, `minSdkVersion 26`, and `targetSdkVersion 35`. Do not add Gradle/Maven downloads or network dependencies.
- **Offline first:** Never add `INTERNET` permission, cloud API keys, telemetry, or runtime asset downloads.
- **Monochrome & accessible:** Preserve the pure black/white theme, honor `SystemUi.motion(context)`, `effects`, sound/silent-mode rules, and provide `contentDescription` labels on interactive views.
- **No secrets or third-party proprietary material:** Never commit `.jks`/`.keystore` files, built `.apk` files, private logs, decompiled code, or unlicensed assets. Document provenance for any new bundled assets in `app/src/main/assets/notices/`.

## Building Locally

1. Install **Java 17**, **Android SDK platform 35**, and **build-tools 35.0.0**.
2. Set `ANDROID_SDK_ROOT` and run `bash build.sh`.
3. Verify `out/Awaken.apk` builds, aligns, and passes `apksigner verify`.

## Pull Requests

Keep PRs focused and small, describe what changed and how you tested it (compile check, unit tests, emulator, or device model), and attach screenshots for UI changes.
