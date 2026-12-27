import app.awaken.rpg.Rules;
import java.time.*;
import java.util.*;
public class RulesTest {
 static int n=0;
 static void check(boolean b,String s){if(!b)throw new AssertionError(s);n++;}
 public static void main(String[] a){
  check(Arrays.equals(Rules.level(0),new int[]{1,0,100}),"new user");
  check(Arrays.equals(Rules.level(-1),new int[]{1,0,100}),"negative clamped");
  check(Arrays.equals(Rules.level(100),new int[]{2,0,135}),"level boundary");
  check(Arrays.equals(Rules.level(235),new int[]{3,0,170}),"multiple levels");
  int xp=0;for(int level=1;level<=100;level++){check(Rules.level(xp)[0]==level,"level "+level);xp+=Rules.threshold(level);}
  LocalDate monday=LocalDate.of(2026,10,19),sunday=monday.minusDays(1);
  check(Rules.scheduled("Weekdays",monday),"weekday yes");check(!Rules.scheduled("Weekdays",sunday),"weekday no");check(Rules.scheduled("Weekends",sunday),"weekend yes");
  check(Rules.streak(new HashSet<>(Arrays.asList(monday.toString(),monday.minusDays(1).toString())),monday)==2,"streak includes today");
  check(Rules.streak(new HashSet<>(Arrays.asList(monday.minusDays(1).toString())),monday)==1,"yesterday grace");check(Rules.streak(new HashSet<>(),monday)==0,"empty streak");
  check(Rules.workoutXp(0)==0,"no phantom workout");check(Rules.workoutXp(1000)==150,"capped reward");
  check(Rules.timerXp("Focus",120)==100,"focus cap");check(Rules.timerXp("Meditation",5)==15,"meditation reward");
  for(String e:new String[]{"Home","Gym"})for(String ex:new String[]{"Beginner","Regular"})for(String g:new String[]{"General fitness","Build strength"})for(int m:new int[]{15,25,40}){List<Rules.Exercise>p=Rules.plan(e,ex,g,m);check(p.size()>=3,"valid plan");for(Rules.Exercise x:p){check(x.sets>0&&x.reps>0&&x.rest>0,"valid exercise");if(e.equals("Home"))check(!x.name.contains("cable")&&!x.name.contains("Dumbbell"),"equipment respected");}}
  check(Rules.division(399).equals("Bronze"),"season lower");check(Rules.division(400).equals("Silver"),"season boundary");
  System.out.println("PASS: "+n+" meaningful progression, scheduling, streak, reward and planner checks");
 }
}
