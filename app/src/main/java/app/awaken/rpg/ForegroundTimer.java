package app.awaken.rpg;

/** Foreground exercise time uses a monotonic clock. Leaving never grants unseen time. */
final class ForegroundTimer {
 private long elapsed,started=-1;
 ForegroundTimer(long retained){elapsed=Math.max(0,retained);}
 void start(long now){if(started<0)started=now;}
 void pause(long now){if(started>=0){elapsed+=Math.max(0,now-started);started=-1;}}
 long elapsed(long now){return elapsed+(started<0?0:Math.max(0,now-started));}
 boolean running(){return started>=0;}
}
