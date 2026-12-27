package app.awaken.rpg;
public final class ExerciseGoalTest {
 static int checks;static void ok(boolean b,String s){if(!b)throw new AssertionError(s);checks++;}
 static void rejects(Runnable r){try{r.run();throw new AssertionError("Invalid goal accepted");}catch(IllegalArgumentException expected){checks++;}}
 public static void main(String[] args){
  ExerciseGoal reps=new ExerciseGoal("camera:squat","Squats","squat","reps",7,"camera");ok(reps.camera()&&!reps.timed()&&reps.target().equals("7 reps"),"rep target is explicit");
  ExerciseGoal hold=new ExerciseGoal("camera:plank","Plank","plank","seconds",45,"camera");ok(hold.camera()&&hold.timed(),"hold timer");
  ExerciseGoal free=new ExerciseGoal("reference:cycling","Cycling","","seconds",120,"manual");ok(!free.camera()&&free.target().equals("2 min"),"catalogue timer is a self log");
  rejects(()->new ExerciseGoal("x","Invalid","","reps",5,"camera"));rejects(()->new ExerciseGoal("x","Invalid","plank","reps",5,"camera"));rejects(()->new ExerciseGoal("x","Invalid","squat","seconds",30,"camera"));rejects(()->new ExerciseGoal("x","Invalid","squat","reps",0,"manual"));rejects(()->new ExerciseGoal("x","Invalid","","seconds",9,"manual"));rejects(()->new ExerciseGoal("x","Invalid","","seconds",7201,"manual"));
  ForegroundTimer timer=new ForegroundTimer(0);timer.start(1000);ok(timer.elapsed(5000)==4000,"running uses monotonic difference");timer.start(6000);ok(timer.elapsed(7000)==6000,"double start cannot change origin");timer.pause(7000);ok(timer.elapsed(200000)==6000,"away time never counts");timer.start(300000);ok(timer.elapsed(302000)==8000,"resume adds only foreground time");timer.pause(302000);ForegroundTimer restored=new ForegroundTimer(timer.elapsed(302000));ok(restored.elapsed(900000)==8000&&!restored.running(),"recreation retains time but pauses");
  LocalMotion motion=new LocalMotion("squat",0,1);ok(!motion.complete(),"rep-only goal still requires observations");rejects(()->new LocalMotion("plank",0,0));rejects(()->new LocalMotion("squat",0,0));
  System.out.println("PASS "+checks+" exercise goal / foreground timer assertions");
 }
}
