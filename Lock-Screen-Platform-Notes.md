# Lock screen implementation sources

Primary Android documentation checked on 27 October 2026.

1. [Activity.setShowWhenLocked](https://developer.android.com/reference/android/app/Activity#setShowWhenLocked(boolean)) — allows an activity to remain visible over the existing lock screen. The API does not replace Android’s authentication mechanism. Awaken uses the API on Android 8.1+ and the equivalent window flag on Android 8.0.
2. [KeyguardManager.requestDismissKeyguard](https://developer.android.com/reference/android/app/KeyguardManager#requestDismissKeyguard(android.app.Activity,%20android.app.KeyguardManager.KeyguardDismissCallback)) — requests Android’s credential UI when the device is securely locked; reports success, cancellation or error. Awaken only enters Home after Android reports dismissal and the keyguard is no longer showing.
3. [WallpaperManager.setBitmap](https://developer.android.com/reference/android/app/WallpaperManager#setBitmap(android.graphics.Bitmap,%20android.graphics.Rect,%20boolean,%20int)) and [FLAG_LOCK](https://developer.android.com/reference/android/app/WallpaperManager#FLAG_LOCK) — set the lock-specific wallpaper with `SET_WALLPAPER`. This is the system-wide visual option; rendering of clocks, security controls and cropping remains with the phone.
4. [Activity security and background starts](https://developer.android.com/guide/components/activities/secure-bal) — modern Android restricts background activity launches. Awaken does not promise automatic lock-scene takeover from every app. Its optional Home screen-off behavior is scoped to Home being visible when the screen turns off, with no privileged background service.
5. [TileService](https://developer.android.com/reference/android/service/quicksettings/TileService) — a user-selected Quick Settings tile provides an explicit entry point. Android 14+ uses the PendingIntent form of `startActivityAndCollapse`.

## Implementation choices

- Android owns the device credentials and lock policy. There is no custom password form, device-admin enrollment or Keyguard disabling.
- The scene contains no direct app-launch, camera, journal or evidence shortcut that could disclose private content while locked.
- Optional progress is a count only and is hidden by default. The static system wallpaper contains no user data.
- Activity lifecycle and screen visibility stop animation work. The illustration reveal and drawer impulses are bounded instead of running continuously behind other apps.
- “An operating-system feel” describes the visual experience. An installed launcher APK cannot replace ColorOS, its kernel, secure keyguard or its privileged system services.
