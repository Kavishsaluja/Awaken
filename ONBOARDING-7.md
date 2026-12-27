# Profile and daily plan — Awaken 7

## What was recovered

Reference: user-supplied `ASCENSION +Level Up Your Life 2.0.12` XAPK, package `com.ascension.sistema`, versionCode 77. Base APK SHA-256: `1397ceaec2e334db46f3aecf51be0ea2c861e47cbc706899b8635fa0ca893e7a` (220,568,579 bytes).

The APK's Hermes v98 JavaScript bundle was inspected statically. Function 4638 contains literal question/option objects and conditional arrays. The recovered list has 45 flow screens, including marketing, generation and payment-related screens. Awaken implements the 24 relevant interactive intake prompts below; it does not claim to reproduce 45 questions or an entire signed-in service. `research/onboarding-7/ascension-flow-full.json` and the bytecode evidence retain the recovered object data. Original APK binaries are not redistributed in this source archive.

Question titles, subtitles, option wording and IDs come from those literal English objects. Welcome/name branding changes from Ascension to Awaken. The confidence slider uses 0–10; the original literal prompt was recovered, but its widget range was not established from the data object. Nine conditional career/habit/study prompts use the original area branches. Areas and Values permit up to three ordered selections. Personal questions can be skipped.

| ID | Prompt | Area condition |
|---|---|---|
| NAME | Welcome to Awaken. | Always |
| GENDER | What is your gender? | Always |
| SOURCE | Where did you find us? | Always |
| MOMENT | How would you describe your life right now? | Always |
| AREAS | Which areas of your life need the most attention now? | Always |
| CAREER_STAGE | Where are you at? | ar_career |
| CAREER_PAIN | What is your biggest problem at work? | ar_career |
| CAREER_WIN | Which outcome matters most to you? | ar_career |
| BAD_HABIT | Which habit is costing you the most? | ar_habits, ar_crisis |
| TRIES | How many times have you tried to change it? | ar_habits, ar_crisis |
| RELAPSE | What makes you slip back? | ar_habits, ar_crisis |
| STUDY_STAGE | What are you studying right now? | ar_learn |
| STUDY_PAIN | What do you find hardest? | ar_learn |
| STUDY_BLOCK | And what gets in the way most? | ar_learn |
| PROUD | When did you last feel proud of yourself? | Always |
| SLEEP | How do you sleep? | Always |
| SLEEP_HELP | Do you want help with sleep? | Always |
| FOOD | And how do you eat most days? | Always |
| PREDICT | What are your days like? | Always |
| SELF | Which describes you best today? | Always |
| TRUTH | Which of the two feels most yours? | Always |
| VALUES | What matters most to you right now? | Always |
| CONFIDENCE | How confident are you about keeping a routine? | Always |
| CHALLENGE | How hard do you want us to push? | Always |

`app/src/main/assets/onboarding/ascension_questions.json` contains the full exact choices. Additional optional age/height/weight, training experience, location and goal follow the reference's older setup areas; they are not presented as newly recovered questions in the modern 45-screen flow. No account, subscription, testimonial, invented progress projection or medical/psychological diagnosis is implemented.

## Daily rhythm

After the profile, users choose local-clock sleep and wake times, a water target/serving, bath/shower time, a training block and supported exercises/targets, optional working hours, and optional student study hours/subject. Overnight blocks are supported. Defaults are editable examples, not health prescriptions. Work/study/sleep overlaps are surfaced at review and may be adjusted or deliberately saved.

The fixed Continue/Save footer stays outside the scroll body. Drafts preserve the current step, mode and answers across recreation and leaving the screen. Plan-only entry and Explore first avoid forcing personal disclosure. Android's native Home selector is available at welcome/review and later in Settings. Existing installations are offered the new setup once without replacing custom quests or progress.

Schema 5 stores profile/plan and day-keyed check-ins in separate tables. JSON backups include the plan and check-ins; invalid plan restores leave the database unchanged. Legacy backups remain supported. Restore clears stale private drafts so they cannot overwrite restored profile data.

Selected exercises generate stable recurring Daily quest IDs. Saved targets cannot silently alter a committed order, and failed saves roll back all quest/config changes. Self-reported water, bedtime, wake, bath, work and study check-ins never write camera receipts, grant exercise XP or satisfy camera-linked app completion. Bath is private and never requests a camera. Bedtime is a routine check-in, not a measurement of actual sleep.

Users can edit the plan/profile from Settings, Profile or Your daily plan. Delete questionnaire answers clears personal profile answers and the draft while retaining the schedule, check-ins and exercise progress.
