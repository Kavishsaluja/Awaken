# Accessible counting and estimated form

`motion-rules-v3-accessible` separates measurement validity from selected technique feedback. This is a deterministic rules layer over local model landmarks, not an all-exercise classifier or a clinically validated scoring model.

## Counting boundary

Freshness, valid finite landmark geometry, visibility of required joints, recognizable exercise position, stable endpoints and complete cycles still matter. The existing 1,500 ms result-age limit, 1,000 ms gap handling, 500–15,000 ms cycle window, dwell checks and minimum observed-frame/time requirements remain. Static positions do not create reps; holds are explicitly time-based modes. A lost feed discards an unfinished cycle.

Counting endpoints for squats, lunges, curls, push-ups, raises and bridges are more forgiving. Selected hip-line, elbow-extension and bilateral-symmetry faults now produce measured deductions and coaching while a recognizable cycle can continue. Grossly ambiguous positions and missing observations still pause credit. Range settings are algorithm boundaries, not a prescribed safe or universal range for a person's body.

## What a percentage means

A per-frame alignment estimate starts from selected visible geometric checks and subtracts bounded deductions. A counted cycle combines its observed alignment estimate with a guide-range estimate. The displayed last-rep score and arithmetic session average summarize counted cycles. Holds average accepted frame estimates. Object/presence modes do not receive an exercise form score.

The percentage is not model probability, identity verification, clinical exercise accuracy or injury prediction. It is an explanatory estimate with a 20–100 display range for recognized cycles. Missing observations have no score. Movement completion never requires 100%. The goal is encouraging practice and consistency within a comfortable range.

`FormStorageChecks` verifies that a lower-score recognizable cycle can complete the actual time/rep goal, earn its normal reward once, and persist its estimate in the same transaction. The score does not enter the XP formula. Schema 6 adds `form_score` (default -1 = unscored) and `scored_reps` (default 0) to old local receipt rows.

## Allocation and lifecycle changes

One frame remains in flight. The camera reuses its working bitmap for equal-size captures. The pose adapter owns a separate pooled bitmap/MPImage, closes it when resized or disposed, and does not recycle caller images. `ModelBufferChecks` uses changing blank/person/blank inputs to check fresh model responses, buffer reuse and ownership. The existing VIDEO mode already provides tracking; this release does not claim to have newly introduced it.

Model confidence and landmark visibility thresholds are not lowered to fabricate compliance. The guides are never inference inputs. Foreground departure closes capture, clears the overlay and rejects late results. Physical-phone performance and population form accuracy are not established by these development fixtures.

## Primary implementation references

- Google MediaPipe Android pose guide: https://developers.google.com/edge/mediapipe/solutions/vision/pose_landmarker/android
- Google MediaPipe pose concepts: https://developers.google.com/edge/mediapipe/solutions/vision/pose_landmarker
- The bundled `tasks-core.jar` was inspected to confirm that closing a BitmapImageContainer recycles its owned bitmap; caller-owned input is therefore kept separate.
