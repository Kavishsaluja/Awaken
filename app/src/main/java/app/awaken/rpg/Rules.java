package app.awaken.rpg;
import java.time.*;
import java.util.*;

/** Original progression and workout rules. Never inferred as an exact formula from either reference. */
public final class Rules {
 public static final String[] STATS={"Strength","Intelligence","Vitality","Agility","Fortune"};
 public static int threshold(int level){return 100+Math.max(0,level-1)*35;}
 public static int[] level(int xp){int l=1,r=Math.max(0,xp);while(r>=threshold(l)){r-=threshold(l++);}return new int[]{l,r,threshold(l)};}
 public static String rank(int level){return level>=50?"S":level>=35?"A":level>=22?"B":level>=12?"C":level>=5?"D":"E";}
 public static boolean scheduled(String schedule,LocalDate day){int d=day.getDayOfWeek().getValue();return schedule.equals("Daily") || schedule.equals("Weekdays")&&d<6 || schedule.equals("Weekends")&&d>=6;}
 public static int questXp(String difficulty){return difficulty.equals("Easy")?20:difficulty.equals("Hard")?60:35;}
 public static String division(int xp){return xp>=6000?"Legend":xp>=3500?"Diamond":xp>=2000?"Platinum":xp>=1000?"Gold":xp>=400?"Silver":"Bronze";}
 public static final class Exercise {
  public final String name,detail; public final int sets,reps,rest;
  public Exercise(String n,String d,int s,int r,int t){name=n;detail=d;sets=s;reps=r;rest=t;}
 }
 public static List<Exercise> plan(String equipment,String experience,String goal,int minutes){
  boolean gym=equipment.equals("Gym"),newbie=experience.equals("Beginner");int sets=newbie?2:3;
  List<Exercise> all=new ArrayList<>();
  all.add(new Exercise(gym?"Goblet squat":"Chair squat","Sit back with control; use a comfortable depth. Keep knees aligned with feet.",sets,newbie?8:12,75));
  all.add(new Exercise(gym?"Dumbbell bench press":"Incline push-up","Use a stable surface. Keep your body aligned; move slowly and stop before form breaks.",sets,newbie?6:10,75));
  all.add(new Exercise(gym?"Seated cable row":"Standing reverse fly","Gym: pull elbows back with a neutral spine. Home: hinge slightly, open arms; use no weight or light bottles.",sets,newbie?8:12,60));
  if(minutes>=25) all.add(new Exercise(gym?"Dumbbell Romanian deadlift":"Glute bridge","Hinge at the hips with a neutral back; for bridges squeeze glutes without arching.",sets,10,75));
  if(minutes>=40) all.add(new Exercise("Dead bug","Lie on your back. Slowly lower opposite arm and leg; keep lower back comfortable.",sets,8,45));
  if(goal.equals("General fitness"))all.add(new Exercise("Easy marching","March at a comfortable pace. One repetition is one step; keep breathing relaxed.",1,60,30));
  return all;
 }
 public static int workoutXp(int completedSets){return completedSets<=0?0:Math.min(150,30+completedSets*5);}
 public static int timerXp(String kind,int minutes){return Math.min(100,Math.max(1,minutes)*(kind.equals("Focus")?2:3));}
 public static int streak(Set<String> dates,LocalDate now){LocalDate d=dates.contains(now.toString())?now:now.minusDays(1);int s=0;while(dates.contains(d.toString())){s++;d=d.minusDays(1);}return s;}
}
