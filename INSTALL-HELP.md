# Installing Awaken System 9.1.0 System Motion

Download the newly supplied Awaken.apk completely, then open that fresh download in Android's Files or Downloads app. If prompted, grant that particular source permission to install unknown apps. Do not uninstall an existing Awaken installation just to retry: uninstalling removes its local data. If an older Awaken opens, export a JSON backup from Profile → Backup & Restore before troubleshooting updates.

This package uses the same app ID and certificate as the earlier Awaken deliveries, with versionCode 15. The database upgrades existing saved progress from schemas 1–5 to schema 6 in place. It is a standalone universal Java APK, minimum Android 8/API 26, target API 35, with bundled native libraries for four ABIs and no split-APK dependencies. It includes JAR/v1 plus APK v2/v3 signatures. The old APK already passed v2/v3 signature and resource-alignment checks; a missing v1 signature is not established as the cause of the user's installation failure. The compatibility rebuild does not establish a specific fault in the downloaded copy on the phone.

An “App not installed” screenshot is insufficient to identify the exact cause. If this fresh package still fails, retain the existing app and provide the phone model, Android version and any expanded installer details. If a computer with Android platform-tools is available, an authorized USB-debugging install exposes the concrete package-manager error:

```bash
adb install --no-incremental -r Awaken.apk
```

Copy the resulting Failure message. A certificate conflict, downgrade, corrupted download, storage shortage and device-policy rejection require different remedies. Do not uninstall, disable Android security protections or reset the phone based on the generic message alone.

After a successful installation, open Awaken System. The first-run setup offers Set Awaken as default Home, optional profile questions and an editable daily plan. Choose Awaken in Android's Home-app prompt; Settings → Default Home also opens that selector. Wallpaper and Quest Guard access remain optional, separate steps in Settings.
