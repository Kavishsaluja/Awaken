# Black Crown native UI

The user supplied two problem screenshots: an overlapping 142-entry sphere and a grey access alert. The launcher now always uses one continuous searchable grid, and the access alert is a custom black/white native gate. The obsolete sphere preference cannot re-enable that layout.

The active palette is monochrome. A native Fractured Seal replaces the bitmap orb in the dock and app focus. Original Threshold artwork provides the Home atmosphere. Name, chosen path, rank, XP, pending orders and form summaries come from actual local state. The longer profile remains optional; first use is three screens.

Current screenshots under `validation/monochrome9/screens` are native captures of the APK with public disposable QA fixtures. They are not generated UI mockups or the user's private installed-app screenshots. The density test uses over 150 launch aliases to exceed the reported app count and checks real target rectangles for overlap.

The release preview uses the successfully captured native Home, app vault and quick setup. The gate passed behavior assertions; an early stale app-vault frame was not used as proof of its appearance. The remaining native capture sequence was aborted by an emulator system-process crash. See `VALIDATION.md` for the live-camera and compact Home limits.
