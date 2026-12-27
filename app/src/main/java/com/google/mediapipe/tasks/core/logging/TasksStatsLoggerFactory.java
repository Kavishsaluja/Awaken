package com.google.mediapipe.tasks.core.logging;
import android.content.Context;
/** Awaken local-only adaptation: replace the upstream telemetry factory with a no-op. */
public final class TasksStatsLoggerFactory {
 private static final TasksStatsLogger NONE=new TasksStatsLogger(){
 public void logSessionStart(){}public void logSessionClone(){}public void recordCpuInputArrival(long t){}public void recordGpuInputArrival(long t){}public void recordInvocationEnd(long t){}public void logInvocationReport(TasksStatsLogger.StatsSnapshot s){}public void logSessionEnd(){}public void logInitError(){}
 };
 public static TasksStatsLogger create(Context c,String task,String mode){return NONE;}
}
