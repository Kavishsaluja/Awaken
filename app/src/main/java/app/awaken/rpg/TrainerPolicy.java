package app.awaken.rpg;
/** Deterministic local acceptance. The model cannot grant XP or extend a deadline. */
public final class TrainerPolicy {
 public static final long MAX_LATENCY_MS=20000,MAX_WINDOW_MS=6500;
 public final long requiredMs;public final int requiredReps;public final boolean oneAction;
 public boolean actionObserved;public long creditedMs;public int repetitions,acceptedWindows,reviewedWindows,streak;long lastWindow=-1,lastEnd=-1;
 public TrainerPolicy(long requiredMs,int requiredReps,boolean oneAction){if(requiredMs<10000||requiredMs>7200000||requiredReps<0||requiredReps>200)throw new IllegalArgumentException("Invalid objective");this.requiredMs=requiredMs;this.requiredReps=requiredReps;this.oneAction=oneAction;}
 public boolean apply(long window,long start,long end,int frames,long received,boolean foreground,boolean visible,boolean supported,boolean active,boolean completion,double confidence,int reps){
  if(window<=lastWindow||start<=lastEnd||start<0||end<start||frames<4||frames>8||end-start<3000||end-start>MAX_WINDOW_MS||received<end||received-end>MAX_LATENCY_MS||!foreground){streak=0;return false;}lastWindow=window;lastEnd=end;reviewedWindows++;
  boolean good=visible&&supported&&active&&Double.isFinite(confidence)&&confidence>=.85&&confidence<=1&&reps>=0&&reps<=3;
  if(!good){streak=0;return false;}streak++;if(streak<2)return false;creditedMs=Math.min(7200000,creditedMs+Math.min(5000,end-start));acceptedWindows++;actionObserved|=completion;repetitions=Math.min(200,repetitions+reps);return true;
 }
 public boolean complete(){return acceptedWindows>=2&&creditedMs>=requiredMs&&repetitions>=requiredReps&&(!oneAction||actionObserved);}
 public void interrupt(){streak=0;}
 static boolean due(boolean enabled,boolean essential,boolean scheduled,boolean incomplete,long release,long now,boolean always,boolean focused,int minute,int deadline){return enabled&&!essential&&scheduled&&incomplete&&now>=release&&(always||focused||minute>=deadline);}
}
