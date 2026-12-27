package app.awaken.rpg;

/** Bounded, three-pulse envelope. It never repeats after its single playback. */
public final class DenialTiming {
 public static final long DURATION_MS=2400,QUIET_DURATION_MS=850;
 public static final int PULSES=3;
 private DenialTiming(){}
 public static float clamp(float x){return Math.max(0,Math.min(1,x));}
 public static float pulse(float progress){if(progress<=0||progress>=1)return 0;double s=Math.sin(Math.PI*PULSES*progress);return(float)(s*s);}
 public static float opacity(float progress){return Math.min(clamp(progress/.06f),clamp((1-progress)/.10f));}
}
