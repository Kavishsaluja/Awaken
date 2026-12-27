package app.awaken.rpg;
/** Pure policy, separate from SoundPool and device state, so silent-mode behavior is testable. */
final class FeedbackPolicy {
 static boolean sound(boolean enabled,int ringerMode,int mediaVolume,boolean touchExploration,boolean tap){return enabled&&ringerMode==2&&mediaVolume>0&&!(touchExploration&&tap);}
 static float level(int preference,boolean tap,float requested){float value=Math.max(0,Math.min(100,preference))/100f;return Math.max(0,Math.min(.55f,requested))*value*(tap?.65f:1f);}
}
