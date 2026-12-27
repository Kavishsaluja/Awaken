import app.awaken.rpg.*;import java.nio.file.*;import java.util.*;
/** Frozen outputs from actual bundled MoveNet inference on the public MediaPipe exercise demo. */
public class RecordedMotionReplay {
 public static void main(String[] args)throws Exception{Map<String,LocalMotion> modes=new LinkedHashMap<>();modes.put("pushup",new LocalMotion("pushup",10,5));modes.put("squat",new LocalMotion("squat",10,5));Map<String,Map<String,Integer>> reasons=new HashMap<>();for(String line:Files.readAllLines(Paths.get(args[0]))){String[] row=line.split(",");LocalMotion m=modes.get(row[0]);long t=Long.parseLong(row[1]);float a=Float.parseFloat(row[2]);float[][] p=new float[17][3];for(int i=0;i<51;i++)p[i/3][i%3]=Float.parseFloat(row[3+i]);m.observe(t,t+10,new LocalMotion.Frame(p,a,Collections.emptyList()));reasons.computeIfAbsent(row[0],k->new HashMap<>()).merge(m.code,1,Integer::sum);if(args.length>1)System.out.println(row[0]+" "+t+" "+m.status+" "+m.code+" "+m.metrics+" "+m.reps);}
 for(String k:modes.keySet()){LocalMotion m=modes.get(k);if(args.length==1&&args[0].contains("blazepose")&&m.reps!=5)throw new AssertionError(k+" expected 5 real-demo cycles, got "+m.reps);System.out.println(k+" accepted="+m.reps+" rejected="+m.rejectedReps+" observed="+m.observedMs+" reasons="+reasons.get(k));}
 }
}
