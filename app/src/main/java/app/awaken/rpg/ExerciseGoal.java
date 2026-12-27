package app.awaken.rpg;

/** Explicit exercise targets. A set is one quest step; the goal describes each set. */
public final class ExerciseGoal {
 public final String exerciseId,name,kind,unit,tracking;
 public final int amount;
 public ExerciseGoal(String exerciseId,String name,String kind,String unit,int amount,String tracking){
  if(exerciseId==null||exerciseId.isEmpty()||exerciseId.length()>160||name==null||name.trim().isEmpty()||name.length()>100||kind==null||(!kind.isEmpty()&&LocalTask.get(kind)==null)||(!"reps".equals(unit)&&!"seconds".equals(unit))||(!"camera".equals(tracking)&&!"manual".equals(tracking)))throw new IllegalArgumentException("Invalid exercise goal");
  if(amount<(unit.equals("seconds")?10:1)||amount>(unit.equals("seconds")?7200:200))throw new IllegalArgumentException(unit.equals("seconds")?"Choose 10–7200 seconds":"Choose 1–200 reps");
  this.exerciseId=exerciseId;this.name=name.trim();this.kind=kind;this.unit=unit;this.amount=amount;this.tracking=tracking;
  if(camera()&&!supportsCamera(kind,unit))throw new IllegalArgumentException("Camera tracking does not support this exercise and target type");
 }
 public boolean timed(){return unit.equals("seconds");}
 public boolean camera(){return tracking.equals("camera");}
 public static boolean supportsCamera(String kind,String unit){LocalTask t=LocalTask.get(kind);return t!=null&&!t.objects&&(t.repetitions?unit.equals("reps"):unit.equals("seconds"));}
 public String target(){return timed()?time(amount):amount+" reps";}
 public String summary(int sets){return sets+" × "+target()+"  ·  "+(camera()?"Camera":"Self log");}
 public static String time(int seconds){return seconds<60?seconds+" sec":seconds%60==0?seconds/60+" min":seconds/60+"m "+seconds%60+"s";}
 public boolean same(ExerciseGoal other){return other!=null&&exerciseId.equals(other.exerciseId)&&name.equals(other.name)&&kind.equals(other.kind)&&unit.equals(other.unit)&&amount==other.amount&&tracking.equals(other.tracking);}
}
