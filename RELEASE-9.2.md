# Awaken 9.2 — Training

Native Android Home launcher · app.awaken.rpg · version 9.2.0 / code 18 · Android 8+

Built from the selected 9.1 source. No Myraa, Arise assistant, voice wake service, API keys, or language-model bundle is included.

## Exercise quests

Open Quest line → Add exercise. Browse or search 888 installed choices: the existing 876 reference exercises and twelve explicit camera exercise modes. Search by movement name, muscle or equipment, or filter Camera, Bodyweight and Equipment.

Choose reps (1–200) or a timer (10–7200 seconds) per set, 1–20 sets, and a Daily, Weekdays or Weekends schedule. The builder shows the actual completion method before saving. Exercises with camera support show the existing local animated form guide; other catalogue exercises include their installed instructions.

Camera tracking supports rep goals for dynamic modes and timed goals for supported holds. New camera rep goals finish at the chosen count, without the older additional ten-second minimum. Existing plan goals preserve their established measurements. Recognizable accessible reps and estimated form feedback are unchanged.

Catalogue entries without a supported camera rule use an explicit self log: a rep counter or a foreground timer. These never claim automatic movement or form verification. Leaving or rotating a timer pauses it; background time earns no time credit. A completed set advances the quest by one. XP is awarded once after all sets finish. The next-set action opens another actual set.

Goals and self-log set history are stored transactionally with the quest. Edits reset that quest's current-day progress only when the target actually changes. Committed goals remain protected while the pact is enabled. Backup/restore preserves the new goal fields and set history. Older backups remain supported. Database schema 6 upgrades to 7 without deleting existing quests, rewards or routines.

## Visual changes

A simpler black-and-white interface with native sans-serif typography, quieter black surfaces, consistent rounded corners, clearer target labels and less decorative chrome. The quest line has a visible Add exercise action, daily progress, readable exercise cards and an explicit options control. Browsing, goal building and self logging use full-screen layouts rather than stacks of settings dialogs.

The original home art, seal, continuous app drawer, denied-app animation and sound/motion preferences remain. Android still owns the lock screen, notification shade and other apps.

## Build

Use Java 17, Android SDK platform 35 and build tools 35.0.0. Set ANDROID_SDK_ROOT to the SDK directory, then run:

```sh
bash build.sh
```

Output: `out/Awaken.apk`. Original bundled model files, runtime JARs, native libraries, assets and signing identity are retained. No new runtime downloads or network permission were added.

See `validation/exercise92/` for the checks completed for this release. Historical validation folders describe their own older releases and are not evidence of new testing.
