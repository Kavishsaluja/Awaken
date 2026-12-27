#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
classes="$(mktemp -d)"
trap 'rm -r -- "$classes"' EXIT
java com.sun.tools.javac.Main --release 8 -d "$classes" app/src/main/java/app/awaken/rpg/{LocalTask,LocalMotion,ExerciseGoal,ForegroundTimer,Rules,TrainerPolicy,GuardRules,DenialTiming,CoachPolicy,EvidencePolicy,FeedbackPolicy}.java tests/{ExerciseGoalTest,LocalMotionTest,AccessibleMotionTest,MotionFeedbackTest,RulesTest,TrainerPolicyTest,GuardRulesTest,DenialTimingTest,EvidencePolicyTest,FeedbackPolicyTest}.java
for test in app.awaken.rpg.ExerciseGoalTest LocalMotionTest AccessibleMotionTest MotionFeedbackTest RulesTest app.awaken.rpg.TrainerPolicyTest GuardRulesTest DenialTimingTest EvidencePolicyTest app.awaken.rpg.FeedbackPolicyTest; do
 java -cp "$classes" "$test"
done
