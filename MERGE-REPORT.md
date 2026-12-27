> Historical REA and merge report retained. See README.md, RELEASE-NOTES.md and VALIDATION.md for the current Awaken 6.1 Sanctuary implementation.

# Historical delivery: Awaken 5.0 Offline

Gemini has been removed. Camera analysis, models, native CPU inference and coaching clips are bundled locally. No network permission or post-install model/voice download. Read README.md, AI-TRAINER.md, OFFLINE-ASSETS.md and VALIDATION.md for current functionality and exact verification limits. Historical research and earlier release details below are retained for provenance.

# Previous delivery: Awaken 4.0

The REA investigation below is retained from the original build. Version 4.0 adds foreground Gemini camera supervision, the daily pact, objective commitments and launcher fixes. Earlier statements describing an offline-only product apply to those earlier versions. See README.md, AI-TRAINER.md, research/SYSTEM-RESEARCH.md and VALIDATION.md for the current implementation and actual test limits. No original proprietary binary/assets are embedded.

# Awaken — REA investigation and combination report

Inputs supplied by the user:

| App | Package | Version | Base APK SHA-256 |
|---|---|---|---|
| ASCENSION | com.ascension.sistema | 2.0.12 / 77 | 1397ceaec2e334db46f3aecf51be0ea2c861e47cbc706899b8635fa0ca893e7a |
| Arise | llc.sololeveling.Arise | 1.4.10 / 10041002 | 54fc9ce12406f405082b46868e4dc4c003f01d8b8c33c7eb4d2bc7551af7aea7 |

REA 6.7.0 successfully inventoried both base APKs via its artifact inspection workflow. Evidence IDs:

- ASCENSION: ev_646014496b0110f946de68573bd589d5815fabb7f601dc1883244b30c3fa1101
- Arise: ev_4862d087660db24c27cef2c8f6197d3a87a253d8af8966ea69f611af4c44d0e0

Android aapt independently decoded version and manifest facts. Supplementary Hermes bytecode parsing recovered Arise v96 strings/function instructions and ASCENSION v98 strings/function headers. ASCENSION v98 parser support was incomplete; no full decompilation is claimed. Native JADX analysis could not start because the host's process-ownership check failed. The original applications were never executed, logged into, modified or queried against their backend services.

REA inventory proves archive members and digests; it does not establish runtime behavior. Hermes observations provide the feature-level evidence described in research/*.md. Arise's XP threshold and rank routines were recovered statically, but Awaken intentionally uses its own progression rules.

## Combined implementation

| Observed reference idea | Awaken implementation |
|---|---|
| Habit missions and five stats | Editable recurring quests, target counters, difficulty, five attribute axes |
| XP, level and rank progression | One SQLite reward ledger, original curve and rank thresholds |
| Workout onboarding/generation | Local routine templates selected by equipment, experience, goal and time |
| Exercise tracking | Actual sets/reps/kg, history, previous marks, best saved weight, persistent rest deadline |
| Focus and meditation | Configurable timers, persisted end timestamps, idempotent completion rewards |
| Journal | Daily mood and editable private reflection, one daily XP award |
| Monthly competition | Personal monthly division ladder; no fabricated opponents |
| Achievements and progress | Ten activity milestones, seven-day XP bars, five-stat radar |
| Local continuity | SQLite, active-session persistence, validated atomic backup restoration |

The product is a new native Android app. No original binary is embedded and no proprietary art, music, code, keys, accounts or paid-service access is included. It has no internet permission. APK download size is intentionally small because its views, animations and graphics are drawn natively and no original assets or third-party runtime is bundled.

The scope is an offline core implementation. Online friends, shared rankings, account sync, cloud AI, full exercise libraries, widgets, hard-mode pacts and all other original features are not complete. Fitness planning uses local rules and is described that way in the app. Timers keep elapsed deadlines when the process closes, but do not emit background completion alarms. Completed training and timers do not auto-complete separate custom habit quests.

See VALIDATION.md for build, logic and runtime checks actually completed.

## Version2.0: System launcher extension

The merged app now registers a real Android MAIN/HOME/DEFAULT activity, with a separate MAIN/LAUNCHER entry. Android's Home role/default-app screen lets the user select it. It enumerates launchable activities through scoped package-visibility intent queries, launches explicit app components, supports app search and a four-entry pinned dock, and retains the original local RPG data without changing the SQLite schema.

New original artwork is embedded: a portrait shadow-gate scene and transparent monarch crest. A native animation layer draws particles, scan lines and rune rings; activity panels animate into place, the crest floats, and XP awards produce System banners. Optional tone-generated chimes default off. A live wallpaper service uses the same scene and effects, with Android preview/confirmation. A Quick Settings tile opens the launcher.

Penalty mode is opt-in. Selected packages are bound to existing quest IDs in local private preferences. Pending scheduled quests seal those apps; completed goals release them. The launcher checks this before launching. A separately enabled accessibility service observes TYPE_WINDOW_STATE_CHANGED package names and uses TYPE_ACCESSIBILITY_OVERLAY for foreground gating outside the launcher. It declares canRetrieveWindowContent=false, no gesture capability, and no network permission. Its service binding requires Android's BIND_ACCESSIBILITY_SERVICE permission.

The user can release all gates for15 minutes or turn penalty mode off from every gate and Control. Protected packages include Android settings, phone/SMS handlers, system UI, permission installers, keyboards and all home launchers. Missing/archived quests fail open. Restoring a backup cannot silently re-enable penalties. No app text, screenshots, typed input or credentials are collected. No attempt is made to stop uninstalling, deny access to Settings or install as device owner.

This extension changes the home experience and optional wallpaper/gate surfaces. It does not replace Android firmware, the lock-screen UI, notification shade, other apps' themes or system security dialogs. The gate is voluntary foreground restriction, with limits documented in README.md. No claim of unbreakable OS package suspension is made.


## Version 3.0: visual assets and camera evidence

The launcher and RPG modules now use original angular vector panels, a new native player card, embedded Rajdhani typography (SIL OFL 1.1), CC0 Kenney particle sprites and five CC0 Kenney interface sounds. Original transitions, sprite compositing and reward effects run through Android's native animation/canvas APIs. ASSET-SOURCES.md lists exact files and licenses; license notices are embedded and available in Settings.

All incomplete quest START buttons open a private Camera2 activity. A live foreground observation interval, fresh JPEG, basic photo-quality check and explicit Save step are required in the normal quest UI. Receipts, progress and rewards commit atomically. SQLite schema 2 adds the evidence table and migrates schema 1 without resetting progress. Backup format 1 remains readable; photographs and receipts are device-bound and excluded from backup export/restore.

This is camera-assisted self-reporting, not semantic AI verification or reliable cheat detection. Other RPG logs remain self-reported. CAMERA-QUESTS.md records these limits and the local retention/deletion behavior.
