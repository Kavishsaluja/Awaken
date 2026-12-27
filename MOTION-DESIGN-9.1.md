# Native motion and one-shot denial

- Page swap: 110 ms exit, then 250 ms fade/translation entrance. A navigation epoch invalidates callbacks from an older root; pause/destroy cancel the pending transition.
- Owned activity/dialog windows: short native XML transitions. Dialogs are created through SystemMotion.dialog, selecting a quiet theme when player/system motion is off.
- Grid: native layout animation over visible cells, with a 230 ms base and a small stagger. Reduced motion keeps a zero-duration identity controller so an in-flight Android traversal cannot dereference a removed controller. Installed apps remain one searchable collection.
- Denial: DeniedAccessView owns its ValueAnimator, quiet completion callback and SoundPool stream. DenialTiming defines a finite 2400 ms envelope with exactly three smooth maxima. The red wash peaks at 68/255 alpha over a black veil; there is no full-white screen strobe or endless loop.
- The cross asset is decoded once with sampling, then reused. The rest of the effect is native drawing and View properties.
- Back/tap can end the notice. Background/detach cancel without navigation or audio continuing elsewhere. The full drawer already exists beneath the effect, so completion reveals it without launching the locked package.
- Incoming guard intents are consumed once and rechecked against the real current pending rule. Their supplied package name cannot invent a quest, grant XP or bypass completion.
- The accessibility service requests a drawer handoff with a temporary shield, preserves an emergency-access fallback and never retrieves screen text.

The animation only presents existing eligibility. It never changes quest values, awards XP, modifies a goal, starts the camera or records evidence.
