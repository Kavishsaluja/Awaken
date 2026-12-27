# Security & Privacy Policy

## Design Posture

Awaken is designed to run completely offline on Android 8.0+ (API 26–35):

- No `INTERNET` permission is declared in `AndroidManifest.xml`.
- No cloud APIs, telemetry, analytics, or external account sign-in are used.
- Camera frames for exercise tracking are processed locally in memory and are not recorded or transmitted.
- Optional **Quest Guard** Accessibility access checks only the foreground package name to gate user-selected apps; it does not read screen text, screenshots, passwords, or typed input.
- The **Lock Scene** is purely decorative; Android retains device authentication (PIN, pattern, biometrics).

## Signing Keys

Private release signing keys (`*.jks`, `*.keystore`, `signing/`) are excluded from this repository. Local builds generate a development keystore automatically under `build/local-signing.jks`, or accept custom signing credentials via `AWAKEN_KEYSTORE`, `AWAKEN_KEY_ALIAS`, `AWAKEN_STORE_PASS`, and `AWAKEN_KEY_PASS`.

## Reporting a Vulnerability

Please report security issues privately using GitHub **Security Advisories** (or contact the repository maintainer directly) rather than posting exploits in a public issue. Include:

- Affected version / commit
- Android version and device model
- Minimal reproduction steps and impact
