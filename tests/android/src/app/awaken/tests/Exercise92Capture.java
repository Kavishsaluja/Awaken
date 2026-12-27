package app.awaken.rpg;
import android.app.*;import android.content.*;import android.os.*;import android.graphics.*;import java.io.*;import java.util.*;
/** Screenshots of the real native release with disposable training fixtures. */
public final class Exercise92Capture extends Instrumentation {
 final List<Activity> opened=new ArrayList<>();Throwable error;File folder;
 public void onCreate(Bundle b){super.onCreate(b);start();}void ui(Runnable r){error=null;runOnMainSync(()->{try{r.run();}catch(Throwable e){error=e;}});if(error!=null)throw new RuntimeException(error);}
 Activity open(Class<?> type,Intent intent){ActivityMonitor monitor=addMonitor(type.getName(),null,false);getTargetContext().startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));Activity activity=monitor.waitForActivityWithTimeout(60000);removeMonitor(monitor);if(activity==null)throw new AssertionError("Could not open "+type);opened.add(activity);waitForIdleSync();SystemClock.sleep(1800);return activity;}
 void shot(String name)throws Exception{FrameworkResume.clear(this);waitForIdleSync();SystemClock.sleep(1000);Bitmap bitmap=getUiAutomation().takeScreenshot();if(bitmap==null)throw new AssertionError("Screenshot unavailable");try(FileOutputStream out=new FileOutputStream(new File(folder,name+".png"))){bitmap.compress(Bitmap.CompressFormat.PNG,100,out);}bitmap.recycle();}
 public void onStart(){Bundle result=new Bundle();Context c=getTargetContext();try{
  folder=new File(c.getExternalFilesDir(null),"exercise92-screens");folder.mkdirs();QuestGuard.prefs(c).edit().putBoolean("enabled",false).commit();c.getSharedPreferences("awaken",0).edit().putBoolean("motion",false).putBoolean("launcher_intro",true).putBoolean("routine_setup_v1_seen",true).putBoolean("system_sound",false).putString("name","Hunter").commit();
  try(Store db=new Store(c)){for(Store.Quest q:db.quests(false))db.archive(q.id);ExerciseStore.save(c,db,-1,new ExerciseGoal("camera:squat","Squats","squat","reps",12,"camera"),3,"Daily",35);ExerciseStore.save(c,db,-1,new ExerciseGoal("camera:plank","Plank position","plank","seconds",45,"camera"),2,"Daily",35);ExerciseStore.save(c,db,-1,new ExerciseGoal("reference:3_4_Sit-Up","3/4 Sit-Up","","reps",15,"manual"),3,"Daily",35);}
  LauncherActivity launcher=(LauncherActivity)open(LauncherActivity.class,new Intent(c,LauncherActivity.class).putExtra("page","quests"));shot("quest-line");ui(()->launcher.openPage("home"));SystemClock.sleep(500);shot("home");ui(()->launcher.openPage("apps"));SystemClock.sleep(500);shot("apps");
  ExerciseLibraryActivity library=(ExerciseLibraryActivity)open(ExerciseLibraryActivity.class,new Intent(c,ExerciseLibraryActivity.class));SystemClock.sleep(2000);shot("library");ui(()->{library.selectedFilter=1;library.filter();});shot("camera-library");
  ExerciseQuestActivity editor=(ExerciseQuestActivity)open(ExerciseQuestActivity.class,new Intent(c,ExerciseQuestActivity.class).putExtra("exercise","camera:squat"));shot("camera-builder");ui(editor::finish);
  editor=(ExerciseQuestActivity)open(ExerciseQuestActivity.class,new Intent(c,ExerciseQuestActivity.class).putExtra("exercise","reference:3_4_Sit-Up"));shot("catalogue-builder");ui(editor::finish);
  long id;try(Store db=new Store(c)){id=db.quests(false).get(2).id;}ExerciseSessionActivity session=(ExerciseSessionActivity)open(ExerciseSessionActivity.class,new Intent(c,ExerciseSessionActivity.class).putExtra("quest",id));shot("self-log");
  result.putString("stream","PASS eight real Android UI screenshots\n");finish(Activity.RESULT_OK,result);
 }catch(Throwable e){result.putString("stream","FAILED "+android.util.Log.getStackTraceString(e));finish(Activity.RESULT_CANCELED,result);}finally{for(Activity activity:opened)runOnMainSync(activity::finish);}}
}
